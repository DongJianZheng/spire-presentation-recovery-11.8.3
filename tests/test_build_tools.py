"""Regression gates for metadata replay; requires JAVA_HOME pointing to JDK 26."""
import gzip
import hashlib
import importlib.util
import json
import os
from pathlib import Path
import subprocess
import sys
import tempfile
import unittest

ROOT = Path(__file__).resolve().parents[1]
spec = importlib.util.spec_from_file_location('restore', ROOT / 'tools/restore-member-names.py')
restore = importlib.util.module_from_spec(spec)
spec.loader.exec_module(restore)


class MetadataReplay(unittest.TestCase):
    def setUp(self):
        self.tmp = tempfile.TemporaryDirectory()
        self.addCleanup(self.tmp.cleanup)
        self.work = Path(self.tmp.name)
        self.jdk = Path(os.environ['JAVA_HOME']) / 'bin'
        self.raw = self.work / 'raw'
        source = self.work / 'Contract.java'
        source.write_text('public class Contract { public static int a(){return 7;} '
                          'public static int b(){return 9;} '
                          'public static <T>T id(T x)throws java.io.IOException{return x;} '
                          'public static void main(String[]a){System.out.println(a());}}')
        subprocess.run([str(self.jdk / 'javac'), '-g', '-d', str(self.raw), str(source)], check=True,
                       capture_output=True)

    def replay(self, config, compressed=False):
        path = self.work / ('map.json.gz' if compressed else 'map.json')
        data = json.dumps(config).encode()
        path.write_bytes(gzip.compress(data, mtime=0) if compressed else data)
        out = self.work / ('gzip' if compressed else 'plain')
        result = subprocess.run([sys.executable, str(ROOT / 'tools/restore-member-names.py'),
                                 '--input', str(self.raw), '--output', str(out), '--map', str(path)],
                                capture_output=True, text=True)
        return out, result

    def test_compressed_map_reference_replay_and_code_identity(self):
        cfg = dict(members=[dict(kind='method', owner='Contract', sourceName='a',
                                 descriptor='()I', jvmName='renamed↑')])
        a, first = self.replay(cfg)
        b, second = self.replay(cfg, True)
        self.assertEqual(first.returncode, 0, first.stderr)
        self.assertEqual(second.returncode, 0, second.stderr)
        self.assertEqual((a / 'Contract.class').read_bytes(), (b / 'Contract.class').read_bytes())
        before = restore.ClassFile((self.raw / 'Contract.class').read_bytes())
        after = restore.ClassFile((a / 'Contract.class').read_bytes())
        old = {(k, 'renamed↑' if n == 'a' else n, d): c for k, _, n, d, c in before.members()}
        new = {(k, n, d): c for k, _, n, d, c in after.members()}
        self.assertEqual(old, new)
        result = subprocess.run([str(self.jdk / 'java'), '-Xverify:all', '-cp', str(a), 'Contract'],
                                capture_output=True, text=True, check=True)
        self.assertEqual(result.stdout.strip(), '7')

    def test_signature_removal_and_exception_replacement(self):
        key = dict(kind='method', owner='Contract', name='id',
                   descriptor='(Ljava/lang/Object;)Ljava/lang/Object;')
        out, result = self.replay(dict(members=[], memberSignatures=[dict(key, signature=None)],
                                      memberExceptions=[dict(key, exceptions=['java/lang/IllegalStateException'])]))
        self.assertEqual(result.returncode, 0, result.stderr)
        probe = self.work / 'Probe.java'
        probe.write_text('public class Probe{public static void main(String[]a)throws Exception{'
                         'var m=Class.forName("Contract").getMethod("id",Object.class);'
                         'System.out.println(m.getTypeParameters().length+":"+m.getExceptionTypes()[0].getName());}}')
        subprocess.run([str(self.jdk / 'javac'), '-d', str(out), str(probe)], check=True,
                       capture_output=True)
        r = subprocess.run([str(self.jdk / 'java'), '-cp', str(out), 'Probe'], check=True,
                           capture_output=True, text=True)
        self.assertEqual(r.stdout.strip(), '0:java.lang.IllegalStateException')

    def test_colliding_member_names_rejected(self):
        _, result = self.replay(dict(members=[dict(kind='method', owner='Contract', sourceName='a',
                                                  descriptor='()I', jvmName='b')]))
        self.assertNotEqual(result.returncode, 0)

    def test_runtime_package_excludes_diagnostics_and_includes_licenses(self):
        import zipfile
        spec = importlib.util.spec_from_file_location('build_source', ROOT / 'tools/build-source.py')
        build = importlib.util.module_from_spec(spec)
        spec.loader.exec_module(build)
        manifest = json.loads((ROOT / 'tools/build-data/source-manifest.json').read_text())
        fixture = dict(resources=[dict(path='resources/example.txt')], licenses=manifest['licenses'])
        (self.raw / 'example.txt').write_text('runtime resource')
        (self.raw / 'member-name-restoration.json').write_text('private build diagnostics')
        artifact = self.work / 'runtime.jar'
        build.package_runtime(self.raw, artifact, fixture)
        with zipfile.ZipFile(artifact) as jar:
            self.assertEqual(set(jar.namelist()), {'Contract.class', 'example.txt',
                             'META-INF/licenses/BC-LICENSE.html',
                             'META-INF/licenses/JNA-5.17.0-LICENSE.txt',
                             'META-INF/licenses/JNA-AL2.0.txt'})
            self.assertEqual(jar.read('Contract.class'), (self.raw / 'Contract.class').read_bytes())
            self.assertEqual(jar.read('example.txt'), b'runtime resource')
            self.assertEqual(jar.read('META-INF/licenses/BC-LICENSE.html'),
                             (ROOT / 'licenses/BC-LICENSE.html').read_bytes())

    def test_staticness_change_rejected(self):
        _, result = self.replay(dict(members=[], memberFlags=[dict(kind='method', owner='Contract',
                                                                  name='a', descriptor='()I', access=1)]))
        self.assertNotEqual(result.returncode, 0)


if __name__ == '__main__':
    unittest.main()
