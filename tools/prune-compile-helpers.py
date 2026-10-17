#!/usr/bin/env python3
"""Remove explicitly inventoried iterator compile wrappers from source classes.

Requires exact class/Code/access guards and retained original-bridge source aliases.
No reference JAR input, no business bytecode substitution, no wildcard exclusions.
Every retained method's Code attribute must stay byte-identical.
"""
import argparse
import hashlib
import importlib.util
import json
import struct
from pathlib import Path

spec = importlib.util.spec_from_file_location('restore', Path(__file__).with_name('restore-member-names.py'))
r = importlib.util.module_from_spec(spec)
spec.loader.exec_module(r)


def prune(data, entries):
    cf = r.ClassFile(data)
    members = list(cf.members())
    by = {(kind, name, desc): (pos, code) for kind, pos, name, desc, code in members}
    requested = {}
    for entry in entries:
        key = ('method', entry['name'], entry['descriptor'])
        if key in requested or entry['name'] != 'iterator' or not entry['descriptor'].startswith('()L'):
            raise ValueError('only explicit unique no-argument iterator wrappers may be pruned')
        if entry.get('purpose') != 'source-iterator-compile-wrapper':
            raise ValueError('unsupported helper purpose')
        if entry['sourceClassSha256'] != cf.input_sha256:
            raise ValueError('compile helper class SHA mismatch: ' + cf.owner)
        if key not in by:
            raise ValueError('compile helper declaration missing: ' + str(key))
        pos, codes = by[key]
        if r.u2(cf.tail, pos) != entry['sourceAccess'] or len(codes) != 1:
            raise ValueError('compile helper flags/Code mismatch')
        raw = codes[0]
        if hashlib.sha256(raw).hexdigest() != entry['codeSha256']:
            raise ValueError('compile helper Code SHA mismatch')
        code = raw[8:8 + struct.unpack_from('>I', raw, 4)[0]]
        instructions = list(r.bytecode_instructions(code))
        if (len(instructions) > 8 or not instructions or instructions[-1][1] != 176
                or any(op not in (42, 182, 183, 192, 176) for _, op, _ in instructions)
                or r.u2(raw, 8 + len(code))):
            raise ValueError('compile helper is not a simple iterator delegation')
        aliases = entry.get('retainedOriginalBridgeAliases', [])
        if not aliases:
            raise ValueError('original bridge replacement aliases are required')
        for alias in aliases:
            if (not alias['name'].startswith('recoveryBridge$')
                    or ('method', alias['name'], alias['descriptor']) not in by):
                raise ValueError('retained original bridge alias missing')
        requested[key] = entry

    def end_member(pos):
        count = r.u2(cf.tail, pos + 6)
        pos += 8
        for _ in range(count):
            pos += 6 + struct.unpack_from('>I', cf.tail, pos + 2)[0]
        return pos

    pos = 8 + 2 * r.u2(cf.tail, 6)
    fields = r.u2(cf.tail, pos)
    pos += 2
    for _ in range(fields):
        pos = end_member(pos)
    count_pos = pos
    count = r.u2(cf.tail, pos)
    pos += 2
    kept = []
    removed = []
    for _ in range(count):
        start = pos
        key = ('method', cf.utf(r.u2(cf.tail, pos + 2)), cf.utf(r.u2(cf.tail, pos + 4)))
        pos = end_member(pos)
        if key in requested:
            removed.append(requested[key])
        else:
            kept.append(bytes(cf.tail[start:pos]))
    if len(removed) != len(requested):
        raise AssertionError('helper removal count mismatch')
    cf.tail = cf.tail[:count_pos] + struct.pack('>H', len(kept)) + b''.join(kept) + cf.tail[pos:]
    result = cf.header + struct.pack('>H', len(cf.cp))
    result += b''.join(bytes([tag]) + raw for item in cf.cp[1:] if item for tag, raw in [item])
    result += cf.tail
    after = r.ClassFile(result)
    before_code = {(kind, name, desc): codes for kind, _, name, desc, codes in members
                   if (kind, name, desc) not in requested}
    after_code = {(kind, name, desc): codes for kind, _, name, desc, codes in after.members()}
    if before_code != after_code:
        raise AssertionError('retained Code or fields changed')
    return result, removed


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--input', type=Path, required=True)
    parser.add_argument('--output', type=Path, required=True)
    parser.add_argument('--whitelist', type=Path, required=True)
    args = parser.parse_args()
    if not args.input.is_dir() or args.output.exists():
        raise SystemExit('requires existing input and fresh output directory')
    config = json.loads(args.whitelist.read_text())
    entries = config['classes']
    if not entries:
        raise ValueError('empty pruning whitelist')
    rows = []
    seen = set()
    args.output.mkdir(parents=True)
    for path in sorted(args.input.rglob('*.class')):
        relative = path.relative_to(args.input)
        owner = relative.with_suffix('').as_posix()
        data = path.read_bytes()
        removed = []
        if owner in entries:
            data, removed = prune(data, entries[owner])
            seen.add(owner)
            rows.append({'owner': owner, 'removed': removed, 'retainedCodeIdentical': True,
                         'afterSha256': hashlib.sha256(data).hexdigest()})
        target = args.output / relative
        target.parent.mkdir(parents=True, exist_ok=True)
        target.write_bytes(data)
    if seen != set(entries):
        raise ValueError('whitelist owners absent from input: ' + str(set(entries) - seen))
    report = {'status': 'PASS_EXPLICIT_COMPILE_WRAPPER_PRUNING', 'rows': rows,
              'classes': len(rows), 'removedMethods': sum(len(row['removed']) for row in rows),
              'retainedCodeIdentical': True}
    (args.output / 'compile-helper-pruning.json').write_text(json.dumps(report, indent=2))
    print(json.dumps({k: v for k, v in report.items() if k != 'rows'}))


if __name__ == '__main__':
    main()
