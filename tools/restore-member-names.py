#!/usr/bin/env python3
"""Restore source-compiled JVM member names using an explicit descriptor map.

No reference JAR/class input. Explicit name/type/access metadata may change;
Code attributes remain byte-identical. Strings are unchanged except for explicitly
guarded generated enum-constructor names, whose original decoding recipe may be
restored through a String ConstantDynamic. Original field order can be
replayed explicitly, preserving ambiguous name-only reflection. Writes a fresh tree.
"""
import argparse
import gzip
import hashlib
import json
import struct
from pathlib import Path


def u2(data, offset):
    return struct.unpack_from('>H', data, offset)[0]


def bytecode_instructions(code):
    sizes = {16: 2, 17: 3, 18: 2, 19: 3, 20: 3, 132: 3, 169: 2,
             185: 5, 186: 5, 187: 3, 188: 2, 189: 3, 192: 3, 193: 3,
             197: 4, 198: 3, 199: 3, 200: 5, 201: 5}
    sizes.update({op: 2 for op in (*range(21, 26), *range(54, 59))})
    sizes.update({op: 3 for op in (*range(153, 169), *range(178, 185))})
    pc = 0
    while pc < len(code):
        op = code[pc]
        if op > 201:
            raise ValueError('invalid source bytecode opcode')
        size = sizes.get(op, 1)
        if op in (170, 171):
            start = (pc + 4) & ~3
            if op == 170:
                low, high = struct.unpack_from('>ii', code, start + 4)
                if high < low:
                    raise ValueError('invalid tableswitch')
                size = start + 12 + 4 * (high - low + 1) - pc
            else:
                count = struct.unpack_from('>i', code, start + 4)[0]
                if count < 0:
                    raise ValueError('invalid lookupswitch')
                size = start + 8 + 8 * count - pc
        elif op == 196:
            size = 6 if code[pc + 1] == 132 else 4
        if pc + size > len(code):
            raise ValueError('truncated source bytecode')
        yield pc, op, size
        pc += size


def mutf_encode(value):
    units = value.encode('utf-16-be', 'surrogatepass')
    out = bytearray()
    for i in range(0, len(units), 2):
        n = u2(units, i)
        if 0 < n < 128:
            out.append(n)
        elif n < 2048:
            out.extend((0xc0 | (n >> 6), 0x80 | (n & 63)))
        else:
            out.extend((0xe0 | (n >> 12), 0x80 | ((n >> 6) & 63), 0x80 | (n & 63)))
    return bytes(out)


class ClassFile:
    def __init__(self, data):
        if data[:4] != b'\xca\xfe\xba\xbe':
            raise ValueError('not a class file')
        self.header = data[:8]
        self.input_sha256 = hashlib.sha256(data).hexdigest()
        self.cp = [None]
        pos = 10
        sizes = {3: 4, 4: 4, 5: 8, 6: 8, 7: 2, 8: 2, 9: 4, 10: 4,
                 11: 4, 12: 4, 15: 3, 16: 2, 17: 4, 18: 4, 19: 2, 20: 2}
        while len(self.cp) < u2(data, 8):
            tag = data[pos]
            pos += 1
            size = 2 + u2(data, pos) if tag == 1 else sizes[tag]
            self.cp.append((tag, data[pos:pos + size]))
            pos += size
            if tag in (5, 6):
                self.cp.append(None)
        self.tail = bytearray(data[pos:])
        self.owner = self.utf(u2(self.cp[u2(self.tail, 2)][1], 0))

    def utf(self, index):
        tag, raw = self.cp[index]
        assert tag == 1
        value = raw[2:].replace(b'\xc0\x80', b'\x00').decode('utf-8', 'surrogatepass')
        return value.encode('utf-16-be', 'surrogatepass').decode('utf-16-be', 'surrogatepass')

    def add(self, tag, raw):
        entry = (tag, raw)
        try:
            return self.cp.index(entry)
        except ValueError:
            if len(self.cp) >= 65535:
                raise ValueError('constant pool overflow')
            self.cp.append(entry)
            return len(self.cp) - 1

    def add_utf(self, value):
        raw = mutf_encode(value)
        if len(raw) > 65535:
            raise ValueError('UTF8 constant too long')
        return self.add(1, struct.pack('>H', len(raw)) + raw)

    def members(self):
        pos = 8 + 2 * u2(self.tail, 6)
        for kind in ('field', 'method'):
            count = u2(self.tail, pos)
            pos += 2
            for _ in range(count):
                member_pos = pos
                name = self.utf(u2(self.tail, pos + 2))
                desc = self.utf(u2(self.tail, pos + 4))
                attrs = u2(self.tail, pos + 6)
                pos += 8
                code = []
                for _ in range(attrs):
                    attr_name = self.utf(u2(self.tail, pos))
                    length = struct.unpack_from('>I', self.tail, pos + 2)[0]
                    if attr_name == 'Code':
                        code.append(bytes(self.tail[pos + 6:pos + 6 + length]))
                    pos += 6 + length
                yield kind, member_pos, name, desc, code

    def attribute_records(self):
        """Return attribute offsets without interpreting or rewriting their data."""
        pos = 8 + 2 * u2(self.tail, 6)
        records = []
        for kind in ('field', 'method'):
            count = u2(self.tail, pos)
            pos += 2
            for _ in range(count):
                attrs = u2(self.tail, pos + 6)
                pos += 8
                for _ in range(attrs):
                    length = struct.unpack_from('>I', self.tail, pos + 2)[0]
                    records.append((kind, self.utf(u2(self.tail, pos)), pos,
                                    pos + 6, pos + 6 + length))
                    pos += 6 + length
        class_count_pos = pos
        count = u2(self.tail, pos)
        pos += 2
        for _ in range(count):
            length = struct.unpack_from('>I', self.tail, pos + 2)[0]
            records.append(('class', self.utf(u2(self.tail, pos)), pos,
                            pos + 6, pos + 6 + length))
            pos += 6 + length
        if pos != len(self.tail):
            raise ValueError('invalid class attribute boundary')
        return class_count_pos, records

    def enum_name_plan(self, entries, guards):
        requested = (entries or {}).get(self.owner, {})
        if not requested:
            return {}
        guard = (guards or {}).get(self.owner, {})
        if guard.get('classSha256') != self.input_sha256:
            raise ValueError('enum name source class SHA mismatch: ' + self.owner)
        super_name = self.utf(u2(self.cp[u2(self.tail, 4)][1], 0))
        if not u2(self.tail, 0) & 0x4000 or super_name != 'java/lang/Enum':
            raise ValueError('enum name recipe requires a native source enum')
        constants = {(name, desc): u2(self.tail, pos) for kind, pos, name, desc, _ in self.members() if kind == 'field'}
        clinit = next((codes[0] for kind, _, name, desc, codes in self.members()
                       if kind == 'method' and (name, desc) == ('<clinit>', '()V') and codes), None)
        if clinit is None or hashlib.sha256(clinit).hexdigest() != guard.get('clinitCodeSha256'):
            raise ValueError('enum name initializer Code SHA mismatch: ' + self.owner)

        def reference(index):
            tag, raw = self.cp[index]
            if tag not in (9, 10, 11):
                raise ValueError('invalid enum constructor reference')
            own, nt = struct.unpack('>HH', raw)
            name, desc = struct.unpack('>HH', self.cp[nt][1])
            return self.utf(u2(self.cp[own][1], 0)), self.utf(name), self.utf(desc)

        def integer(code, item):
            pc, op, _ = item
            if 2 <= op <= 8:
                return op - 3
            if op == 16:
                return struct.unpack_from('>b', code, pc + 1)[0]
            if op == 17:
                return struct.unpack_from('>h', code, pc + 1)[0]
            if op in (18, 19):
                index = code[pc + 1] if op == 18 else u2(code, pc + 1)
                tag, raw = self.cp[index]
                if tag == 3:
                    return struct.unpack('>i', raw)[0]
            raise ValueError('enum name ordinal is not a literal integer')

        updates, found = {}, set()
        for kind, _, method, desc, codes in self.members():
            if kind != 'method':
                continue
            for raw in codes:
                code = raw[8:8 + struct.unpack_from('>I', raw, 4)[0]]
                listing = list(bytecode_instructions(code))
                for i, (pc, op, _) in enumerate(listing):
                    if op not in (18, 19):
                        continue
                    index = code[pc + 1] if op == 18 else u2(code, pc + 1)
                    tag, payload = self.cp[index]
                    if tag != 8:
                        continue
                    old = self.utf(u2(payload, 0))
                    if old not in requested:
                        continue
                    if (method, desc) != ('<clinit>', '()V') or i < 2:
                        raise ValueError('generated enum name String has another Code use')
                    newpc, newop, _ = listing[i - 2]
                    if newop != 187 or listing[i - 1][1] != 89:
                        raise ValueError('enum name is not after new/dup')
                    new_owner = self.utf(u2(self.cp[u2(code, newpc + 1)][1], 0))
                    entry = requested[old]
                    if new_owner != self.owner or old in found or integer(code, listing[i + 1]) != entry.get('ordinal'):
                        raise ValueError('enum name constructor/ordinal mismatch')
                    if constants.get((old, 'L' + self.owner + ';'), 0) & 0x4019 != 0x4019:
                        raise ValueError('enum name target is not a generated enum constant')
                    for j in range(i + 2, len(listing)):
                        callpc, callop, _ = listing[j]
                        if callop == 183:
                            own, name, signature = reference(u2(code, callpc + 1))
                            if own == self.owner and name == '<init>':
                                if not signature.startswith('(Ljava/lang/String;I') or j + 1 == len(listing):
                                    raise ValueError('enum constructor descriptor mismatch')
                                fieldpc, fieldop, _ = listing[j + 1]
                                if fieldop != 179 or reference(u2(code, fieldpc + 1)) != (self.owner, old, 'L' + self.owner + ';'):
                                    raise ValueError('enum constructor does not initialize the named constant')
                                break
                    else:
                        raise ValueError('enum name constructor call missing')
                    recipe = entry.get('recipe', {})
                    if not isinstance(entry.get('value'), str):
                        raise ValueError('enum runtime name must be explicit text')
                    if recipe.get('kind') == 'invokeStatic':
                        if (recipe.get('descriptor') != '(Ljava/lang/String;)Ljava/lang/String;'
                                or recipe.get('referenceTag') not in (10, 11)
                                or not isinstance(recipe.get('argument'), str)
                                or not isinstance(recipe.get('owner'), str)
                                or not isinstance(recipe.get('name'), str)
                                or len(recipe.get('originalDecoderCodeSha256', '')) != 64
                                or u2(self.header, 6) < 55):
                            raise ValueError('invalid closed enum decoder recipe')
                    elif recipe.get('kind') != 'literal' or recipe.get('value') != entry['value']:
                        raise ValueError('unsupported enum name recipe')
                    found.add(old)
                    updates[index] = (old, entry, pc)
        if found != set(requested):
            raise ValueError('enum name recipe sites missing')
        _, attributes = self.attribute_records()
        for _, name, _, start, end in attributes:
            if name == 'ConstantValue' and end - start == 2 and u2(self.tail, start) in updates:
                raise ValueError('generated enum name String is also a ConstantValue')
            if name == 'BootstrapMethods':
                pos = start + 2
                for _ in range(u2(self.tail, start)):
                    count = u2(self.tail, pos + 2)
                    pos += 4
                    if any(u2(self.tail, pos + 2 * i) in updates for i in range(count)):
                        raise ValueError('generated enum name String is also a bootstrap argument')
                    pos += 2 * count
                if pos != end:
                    raise ValueError('invalid BootstrapMethods attribute')
        return updates

    def apply_enum_names(self, updates):
        if not updates:
            return []
        class_pos, attributes = self.attribute_records()
        existing = [a for a in attributes if a[0:2] == ('class', 'BootstrapMethods')]
        if len(existing) > 1:
            raise ValueError('duplicate BootstrapMethods attributes')
        count = u2(self.tail, existing[0][3]) if existing else 0
        records, changes = bytearray(), []
        # Reserve every target before interning recipe arguments, so an encoded
        # argument equal to an old generated name cannot become a circular condy.
        for index in updates:
            self.cp[index] = (17, bytes(4))

        def klass(name):
            return self.add(7, struct.pack('>H', self.add_utf(name)))

        def method(owner, name, descriptor, tag=10):
            nt = self.add(12, struct.pack('>HH', self.add_utf(name), self.add_utf(descriptor)))
            return self.add(tag, struct.pack('>HH', klass(owner), nt))

        bootstrap = None
        for index, (old, entry, pc) in updates.items():
            recipe = entry['recipe']
            if recipe['kind'] == 'literal':
                self.cp[index] = (8, struct.pack('>H', self.add_utf(entry['value'])))
            else:
                if bootstrap is None:
                    descriptor = '(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/invoke/MethodHandle;[Ljava/lang/Object;)Ljava/lang/Object;'
                    bootstrap = self.add(15, struct.pack('>BH', 6, method('java/lang/invoke/ConstantBootstraps', 'invoke', descriptor)))
                target = self.add(15, struct.pack('>BH', 6, method(recipe['owner'], recipe['name'], recipe['descriptor'], recipe['referenceTag'])))
                argument = self.add(8, struct.pack('>H', self.add_utf(recipe['argument'])))
                if count >= 65535:
                    raise ValueError('BootstrapMethods overflow')
                nt = self.add(12, struct.pack('>HH', self.add_utf('recoveredEnumName$' + old), self.add_utf('Ljava/lang/String;')))
                self.cp[index] = (17, struct.pack('>HH', count, nt))
                records += struct.pack('>HHHH', bootstrap, 2, target, argument)
                count += 1
            changes.append({'enumConstructorName': self.owner, 'sourceConstant': old,
                            'runtimeName': entry['value'], 'constantPoolIndex': index,
                            'ldcPc': pc, 'recipeKind': recipe['kind']})
        if records:
            if existing:
                _, _, pos, start, end = existing[0]
                payload = struct.pack('>H', count) + bytes(self.tail[start + 2:end]) + records
                self.tail[pos:end] = struct.pack('>HI', u2(self.tail, pos), len(payload)) + payload
            else:
                current = u2(self.tail, class_pos)
                if current == 65535:
                    raise ValueError('class attribute count overflow')
                struct.pack_into('>H', self.tail, class_pos, current + 1)
                payload = struct.pack('>H', count) + records
                self.tail += struct.pack('>HI', self.add_utf('BootstrapMethods'), len(payload)) + payload
        return changes

    def restore_compiler_bridge_references(self, entries):
        """Retarget an isolated javac bridge reference to its original factory.

        Restricted to parameterless reference-returning synthetic bridges with
        exactly aload_0/invokevirtual/areturn. The CP entry must have no other
        executable or MethodHandle uses. All Code bytes remain unchanged.
        """
        changes = []
        for entry in entries or []:
            if entry.get('classSha256') != self.input_sha256:
                raise ValueError('compiler bridge class SHA mismatch')
            key = (entry['name'], entry['descriptor'])
            if not key[1].startswith('()L'):
                raise ValueError('compiler bridge must have no parameters and return a reference')
            matches = [(pos, codes) for kind, pos, name, desc, codes in self.members()
                       if kind == 'method' and (name, desc) == key]
            if len(matches) != 1 or len(matches[0][1]) != 1:
                raise ValueError('compiler bridge declaration missing')
            pos, codes = matches[0]
            raw = codes[0]
            if (u2(self.tail, pos) & 0x1040 != 0x1040
                    or hashlib.sha256(raw).hexdigest() != entry.get('codeSha256')):
                raise ValueError('compiler bridge flags/Code SHA mismatch')
            code = raw[8:8 + struct.unpack_from('>I', raw, 4)[0]]
            if (len(code) != 5 or code[0] != 42 or code[1] != 182 or code[4] != 176
                    or u2(raw, 8 + len(code))):
                raise ValueError('compiler bridge is not a single parameterless virtual delegation')
            index = u2(code, 2)
            tag, payload = self.cp[index]
            if tag != 10:
                raise ValueError('compiler bridge needs a class Methodref')
            owner_index, nt_index = struct.unpack('>HH', payload)
            name_index, desc_index = struct.unpack('>HH', self.cp[nt_index][1])
            source = {'owner': self.utf(u2(self.cp[owner_index][1], 0)),
                      'name': self.utf(name_index), 'descriptor': self.utf(desc_index)}
            target = entry['targetInvoke']
            if (source != entry['sourceInvoke'] or source['owner'] != self.owner
                    or target['owner'] != self.owner
                    or not target['descriptor'].startswith('()L')):
                raise ValueError('compiler bridge invocation contract mismatch')
            if not any(kind == 'method' and (name, desc) == (target['name'], target['descriptor'])
                       and codes and not u2(self.tail, member_pos) & 8
                       for kind, member_pos, name, desc, codes in self.members()):
                raise ValueError('compiler bridge target must be an existing own instance method')
            uses = []
            for kind, _, name, desc, bodies in self.members():
                for body in bodies:
                    bytecode = body[8:8 + struct.unpack_from('>I', body, 4)[0]]
                    for pc, op, _ in bytecode_instructions(bytecode):
                        if 178 <= op <= 185 and u2(bytecode, pc + 1) == index:
                            uses.append((name, desc, pc, op))
            if uses != [(key[0], key[1], 1, 182)]:
                raise ValueError('compiler bridge Methodref is shared by other Code')
            if any(item and item[0] == 15 and u2(item[1], 1) == index for item in self.cp):
                raise ValueError('compiler bridge Methodref is also a MethodHandle target')
            nt = self.add(12, struct.pack('>HH', self.add_utf(target['name']), self.add_utf(target['descriptor'])))
            self.cp[index] = (10, struct.pack('>HH', owner_index, nt))
            changes.append({'compilerBridgeReference': list(key), 'from': source, 'to': target,
                            'constantPoolIndex': index, 'CodeAttributesIdentical': True})
        return changes

    def restore(self, rules, resolve_reference=None, class_rules=None, member_flags=None, class_flags=None, member_signatures=None, field_order=None, class_signatures=None, enum_constructor_names=None, enum_name_guards=None, compiler_bridge_references=None, member_exceptions=None):
        enum_updates = self.enum_name_plan(enum_constructor_names, enum_name_guards)
        before_strings = {i: entry for i, entry in enumerate(self.cp) if entry and entry[0] == 8}
        before = [code for *_, code in self.members()]
        bridge_changes = self.restore_compiler_bridge_references((compiler_bridge_references or {}).get(self.owner, []))
        members = list(self.members())
        identities = set()
        for kind, _, name, desc, _ in members:
            key = (kind, self.owner, name, desc)
            identity = (kind, rules.get(key, name), desc)
            if identity in identities:
                raise ValueError('restored member collision: ' + str(identity))
            identities.add(identity)
        changed = list(bridge_changes)
        for index, entry in enumerate(list(self.cp)):
            if not entry or entry[0] not in (9, 10, 11):
                continue
            tag, raw = entry
            owner_index, nt_index = struct.unpack('>HH', raw)
            owner = self.utf(u2(self.cp[owner_index][1], 0))
            name_index, desc_index = struct.unpack('>HH', self.cp[nt_index][1])
            kind = 'field' if tag == 9 else 'method'
            key = (kind, owner, self.utf(name_index), self.utf(desc_index))
            replacement_name = rules.get(key) if resolve_reference is None else resolve_reference(key)
            if replacement_name is not None:
                replacement = self.add_utf(replacement_name)
                nt = self.add(12, struct.pack('>HH', replacement, desc_index))
                self.cp[index] = (tag, struct.pack('>HH', owner_index, nt))
                changed.append({'reference': list(key), 'to': replacement_name})
        for kind, pos, name, desc, _ in list(self.members()):
            key = (kind, self.owner, name, desc)
            if key in rules:
                struct.pack_into('>H', self.tail, pos + 2, self.add_utf(rules[key]))
                changed.append({'declaration': list(key), 'to': rules[key]})
        class_rules = class_rules or {}

        def descriptor(value):
            for old, new in class_rules.items():
                value = value.replace('L' + old + ';', 'L' + new + ';')
                value = value.replace('L' + old + '<', 'L' + new + '<')
            return value

        for index, entry in enumerate(list(self.cp)):
            if not entry:
                continue
            tag, raw = entry
            if tag == 7:
                old = self.utf(u2(raw, 0))
                new = class_rules.get(old, descriptor(old))
                if new != old:
                    self.cp[index] = (tag, struct.pack('>H', self.add_utf(new)))
                    changed.append({'classReference': old, 'to': new})
            elif tag in (12, 16):
                offset = 2 if tag == 12 else 0
                old = self.utf(u2(raw, offset))
                new = descriptor(old)
                if new != old:
                    payload = bytearray(raw)
                    struct.pack_into('>H', payload, offset, self.add_utf(new))
                    self.cp[index] = (tag, bytes(payload))
                    changed.append({'descriptorReference': old, 'to': new})

        applied_class_signatures = set()
        def attributes(pos, count, class_owner=None):
            for _ in range(count):
                name = self.utf(u2(self.tail, pos))
                length = struct.unpack_from('>I', self.tail, pos + 2)[0]
                if name == 'Signature':
                    old = self.utf(u2(self.tail, pos + 6))
                    new = (class_signatures or {}).get(class_owner, descriptor(old))
                    if class_owner in (class_signatures or {}):
                        if not isinstance(new, str):
                            raise ValueError('class signature must be explicit text')
                        applied_class_signatures.add(class_owner)
                    if new != old:
                        struct.pack_into('>H', self.tail, pos + 6, self.add_utf(new))
                        changed.append({'signature': old, 'to': new, **({'classOwner': class_owner} if class_owner else {})})
                elif name == 'EnclosingMethod':
                    if length != 4:
                        raise ValueError('invalid EnclosingMethod attribute')
                    owner_index, method_index = struct.unpack_from('>HH', self.tail, pos + 6)
                    if method_index:
                        owner = self.utf(u2(self.cp[owner_index][1], 0))
                        name_index, desc_index = struct.unpack('>HH', self.cp[method_index][1])
                        key = ('method', owner, self.utf(name_index), self.utf(desc_index))
                        replacement = rules.get(key) if resolve_reference is None else resolve_reference(key)
                        if replacement is not None and replacement != key[2]:
                            nt = self.add(12, struct.pack('>HH', self.add_utf(replacement), desc_index))
                            struct.pack_into('>H', self.tail, pos + 8, nt)
                            changed.append({'enclosingMethod': list(key), 'to': replacement})
                pos += 6 + length
            return pos

        pos = 8 + 2 * u2(self.tail, 6)
        for kind in ('field', 'method'):
            count = u2(self.tail, pos)
            pos += 2
            for _ in range(count):
                old = self.utf(u2(self.tail, pos + 4))
                new = descriptor(old)
                if new != old:
                    struct.pack_into('>H', self.tail, pos + 4, self.add_utf(new))
                key = (kind, class_rules.get(self.owner, self.owner), self.utf(u2(self.tail, pos + 2)), new)
                if key in (member_flags or {}):
                    flags = member_flags[key]
                    if (u2(self.tail, pos) ^ flags) & 8:
                        raise ValueError('member staticness requires a source repair: ' + str(key))
                    # Metadata must not disguise a concrete source stub as an
                    # abstract/native declaration: that would be an invalid
                    # classfile. Fix the source contract before replaying flags.
                    scan = pos + 8
                    has_code = False
                    for _ in range(u2(self.tail, pos + 6)):
                        has_code |= self.utf(u2(self.tail, scan)) == 'Code'
                        scan += 6 + struct.unpack_from('>I', self.tail, scan + 2)[0]
                    if kind == 'method' and bool(flags & 0x500) == has_code:
                        raise ValueError('member flags conflict with source Code presence: ' + str(key))
                    changed.append({'memberFlags': list(key), 'from': u2(self.tail, pos), 'to': flags})
                    struct.pack_into('>H', self.tail, pos, flags)
                attr_count = u2(self.tail, pos + 6)
                pos = attributes(pos + 8, attr_count)
        class_owner = class_rules.get(self.owner, self.owner)
        attributes(pos + 2, u2(self.tail, pos), class_owner)
        if class_owner in (class_signatures or {}) and class_owner not in applied_class_signatures:
            signature = class_signatures[class_owner]
            if not isinstance(signature, str):
                raise ValueError('class signature must be explicit text')
            count = u2(self.tail, pos)
            if count == 65535:
                raise ValueError('class attribute count overflow: ' + class_owner)
            struct.pack_into('>H', self.tail, pos, count + 1)
            self.tail += struct.pack('>HIH', self.add_utf('Signature'), 2, self.add_utf(signature))
            changed.append({'classOwner': class_owner, 'addedClassSignature': signature})
        if self.owner in (class_flags or {}):
            flags = class_flags[self.owner]
            changed.append({'classFlags': self.owner, 'from': u2(self.tail, 0), 'to': flags})
            struct.pack_into('>H', self.tail, 0, flags)
        if member_signatures or member_exceptions:
            pos = 8 + 2 * u2(self.tail, 6)
            rebuilt = bytearray(self.tail[:pos])
            for kind in ('field', 'method'):
                count = u2(self.tail, pos)
                rebuilt.extend(self.tail[pos:pos + 2])
                pos += 2
                for _ in range(count):
                    header = bytearray(self.tail[pos:pos + 8])
                    key = (kind, class_rules.get(self.owner, self.owner), self.utf(u2(header, 2)), self.utf(u2(header, 4)))
                    has_signature_rule = key in (member_signatures or {})
                    wanted = (member_signatures or {}).get(key)
                    has_exception_rule = key in (member_exceptions or {})
                    wanted_exceptions = (member_exceptions or {}).get(key)
                    exception_payload = None
                    if has_exception_rule:
                        if kind != 'method' or not isinstance(wanted_exceptions, list) or len(wanted_exceptions) > 65535:
                            raise ValueError('invalid Exceptions metadata rule: ' + str(key))
                        indices = []
                        for exception in wanted_exceptions:
                            if not isinstance(exception, str) or not exception or '.' in exception or ';' in exception or '[' in exception:
                                raise ValueError('invalid exception class name')
                            utf = self.add_utf(exception)
                            self.cp.append((7, struct.pack('>H', utf)))
                            indices.append(len(self.cp) - 1)
                        body = struct.pack('>H', len(indices)) + b''.join(struct.pack('>H', i) for i in indices)
                        exception_payload = struct.pack('>HI', self.add_utf('Exceptions'), len(body)) + body
                    attr_count = u2(header, 6)
                    pos += 8
                    attrs = []
                    found = False
                    for _ in range(attr_count):
                        attr_name = self.utf(u2(self.tail, pos))
                        size = 6 + struct.unpack_from('>I', self.tail, pos + 2)[0]
                        payload = bytes(self.tail[pos:pos + size])
                        pos += size
                        if attr_name == 'Signature' and has_signature_rule:
                            found = True
                            if wanted is None:
                                continue
                            payload = struct.pack('>HIH', self.add_utf('Signature'), 2, self.add_utf(wanted))
                        if attr_name == 'Exceptions' and has_exception_rule:
                            continue
                        attrs.append(payload)
                    if wanted is not None and not found:
                        attrs.append(struct.pack('>HIH', self.add_utf('Signature'), 2, self.add_utf(wanted)))
                    if has_signature_rule:
                        changed.append({'memberSignature': list(key), 'to': wanted})
                    if has_exception_rule:
                        if wanted_exceptions:
                            attrs.append(exception_payload)
                        changed.append({'memberExceptions': list(key), 'to': wanted_exceptions})
                    struct.pack_into('>H', header, 6, len(attrs))
                    rebuilt.extend(header)
                    rebuilt.extend(b''.join(attrs))
            rebuilt.extend(self.tail[pos:])
            self.tail = rebuilt
        if self.owner in (field_order or {}):
            pos = 8 + 2 * u2(self.tail, 6)
            count = u2(self.tail, pos)
            begin = pos + 2
            pos = begin
            records = {}
            for _ in range(count):
                start = pos
                key = self.utf(u2(self.tail, pos + 2)), self.utf(u2(self.tail, pos + 4))
                attrs = u2(self.tail, pos + 6)
                pos += 8
                for _ in range(attrs):
                    pos += 6 + struct.unpack_from('>I', self.tail, pos + 2)[0]
                if key in records:
                    raise ValueError('duplicate field descriptor during order replay: ' + str(key))
                records[key] = bytes(self.tail[start:pos])
            wanted = [(f['name'], f['descriptor']) for f in field_order[self.owner]]
            if len(wanted) != count or set(wanted) != set(records):
                raise ValueError('original field order does not match restored declarations: ' + self.owner)
            self.tail = self.tail[:begin] + b''.join(records[key] for key in wanted) + self.tail[pos:]
            changed.append({'fieldOrder': self.owner, 'fields': len(wanted)})
        changed.extend(self.apply_enum_names(enum_updates))
        for index, entry in before_strings.items():
            if index not in enum_updates and self.cp[index] != entry:
                raise AssertionError('non-enum String constant changed')
        restored_keys = [(kind, name, desc) for kind, _, name, desc, _ in self.members()]
        if len(restored_keys) != len(set(restored_keys)):
            raise ValueError('restored member collision after type/name remapping: ' + self.owner)
        after = [code for *_, code in self.members()]
        if before != after:
            raise AssertionError('Code attribute changed')
        data = self.header + struct.pack('>H', len(self.cp))
        data += b''.join(bytes([tag]) + raw for entry in self.cp[1:] if entry for tag, raw in [entry])
        return data + self.tail, changed


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--input', required=True, type=Path)
    parser.add_argument('--output', required=True, type=Path)
    parser.add_argument('--map', required=True, type=Path)
    parser.add_argument('--allow-absent-owners', action='store_true',
                        help='Explicitly allow a subset of a larger member map')
    args = parser.parse_args()
    if not args.input.is_dir():
        raise SystemExit('Input class directory does not exist')
    if args.output.exists():
        raise SystemExit('Refusing to overwrite output')
    opener = gzip.open if args.map.suffix == '.gz' else open
    with opener(args.map, 'rt', encoding='utf-8') as stream:
        config = json.load(stream)
    entries = config['members']
    class_rules = config.get('classes', {})
    excluded = set(config.get('buildOnlyClasses', []))
    if excluded - set(class_rules):
        raise SystemExit('Every excluded build-only class needs an explicit replacement')
    member_flags = {(e['kind'], e['owner'], e['name'], e['descriptor']): e['access']
                    for e in config.get('memberFlags', [])}
    member_signatures = {(e['kind'], e['owner'], e['name'], e['descriptor']): e['signature']
                         for e in config.get('memberSignatures', [])}
    member_exceptions = {(e['kind'], e['owner'], e['name'], e['descriptor']): e['exceptions']
                         for e in config.get('memberExceptions', [])}
    rules = {}
    for entry in entries:
        key = (entry['kind'], entry['owner'], entry['sourceName'], entry['descriptor'])
        if key in rules:
            raise ValueError('duplicate member map: ' + str(key))
        rules[key] = entry['jvmName']
    # A pruned compile wrapper can leave references to a source-only alias.
    # Such rules affect references only; no declaration is renamed or invented.
    reference_rules = {}
    for entry in config.get('referenceMembers', []):
        key = (entry['kind'], entry['owner'], entry['sourceName'], entry['descriptor'])
        if key in reference_rules or key in rules:
            raise ValueError('duplicate reference-only member map: ' + str(key))
        reference_rules[key] = entry['jvmName']
    paths = sorted(args.input.rglob('*.class'))
    if not paths:
        raise SystemExit('Input contains no classes')
    declared = set()
    owners = set()
    hierarchy = {}
    for path in paths:
        cf = ClassFile(path.read_bytes())
        owners.add(cf.owner)
        parents = []
        super_index = u2(cf.tail, 4)
        if super_index:
            parents.append(cf.utf(u2(cf.cp[super_index][1], 0)))
        interfaces = [cf.utf(u2(cf.cp[u2(cf.tail, 8 + 2 * i)][1], 0))
                      for i in range(u2(cf.tail, 6))]
        hierarchy[cf.owner] = (parents, interfaces)
        declared.update((kind, cf.owner, name, desc) for kind, _, name, desc, _ in cf.members())
    missing = [key for key in rules if key[1] in owners and key not in declared]
    if missing:
        raise SystemExit('Descriptor map does not match compiled declarations: ' + str(missing))
    absent = sorted(({key[1] for key in rules.keys() | reference_rules.keys()} - owners)
                    | (set(config.get('classSignatures', {}))
                       - {class_rules.get(owner, owner) for owner in owners}))
    if absent and not args.allow_absent_owners:
        raise SystemExit('Map owners absent from compiled input: ' + str(absent))

    def resolve_reference(key):
        kind, owner, name, desc = key
        seen = set()

        def find(current):
            if current in seen:
                return []
            seen.add(current)
            candidate = (kind, current, name, desc)
            if candidate in declared or candidate in reference_rules:
                return [candidate]
            parents, interfaces = hierarchy.get(current, ([], []))
            # Field resolution searches interfaces before the superclass;
            # class method resolution searches the superclass first.
            groups = (interfaces, parents) if kind == 'field' else (parents, interfaces)
            for group in groups:
                found = [item for parent in group for item in find(parent)]
                if found:
                    return found
            return []

        matches = find(owner)
        names = {reference_rules.get(match, rules.get(match, name)) for match in matches}
        if len(names) > 1:
            raise ValueError('Ambiguous inherited member mapping: ' + str(key))
        replacement = next(iter(names)) if names else None
        return replacement if replacement != name else None
    args.output.mkdir(parents=True)
    reports = []
    for path in paths:
        original = path.read_bytes()
        cf = ClassFile(original)
        if cf.owner in excluded:
            continue
        result, changes = cf.restore(rules, resolve_reference, class_rules, member_flags,
                                     config.get('classFlags', {}), member_signatures, config.get('fieldOrder', {}), config.get('classSignatures', {}),
                                     config.get('enumConstructorNames', {}), config.get('enumNameGuards', {}),
                                     config.get('compilerBridgeReferences', {}), member_exceptions)
        transformed = ClassFile(result)
        residual = [transformed.utf(u2(entry[1], 0)) for entry in transformed.cp if entry and entry[0] == 7
                    and transformed.utf(u2(entry[1], 0)) in excluded]
        if residual:
            raise ValueError('Runtime class retains build-only class reference: ' + str(residual))
        target = args.output / (transformed.owner + '.class')
        if target.exists():
            raise ValueError('Class output collision: ' + str(target))
        target.parent.mkdir(parents=True, exist_ok=True)
        target.write_bytes(result)
        reports.append({'class': str(path.relative_to(args.input)), 'before': hashlib.sha256(original).hexdigest(),
                        'after': hashlib.sha256(result).hexdigest(), 'codeAttributesIdentical': True, 'changes': changes})
    (args.output / 'member-name-restoration.json').write_text(
        json.dumps(reports, indent=2, ensure_ascii=False), encoding='utf-8')
    print(json.dumps({'classes': len(reports), 'changes': sum(len(r['changes']) for r in reports),
                      'codeAttributesIdentical': True}))


if __name__ == '__main__':
    main()
