#!/usr/bin/env python3
"""Compile and package the canonical sources without an original or dependency JAR."""
import argparse
import hashlib
import json
import os
from pathlib import Path
import shutil
import subprocess
import sys
import zipfile

ROOT = Path(__file__).resolve().parents[1]
EXPORTS = ['java.base/sun.security.x509', 'java.desktop/com.sun.imageio.plugins.png',
           'java.desktop/com.sun.imageio.plugins.jpeg', 'java.desktop/com.sun.imageio.plugins.common',
           'java.desktop/sun.awt.image', 'java.base/sun.text', 'java.base/sun.security.util']


def package_runtime(classes, artifact, manifest):
    """Package only runtime classes, inventoried resources and required notices."""
    entries = {p.relative_to(classes).as_posix(): p for p in classes.rglob('*.class')}
    for row in manifest['resources']:
        relative = Path(row['path']).relative_to('resources')
        entries[relative.as_posix()] = classes / relative
    for row in manifest.get('licenses', []):
        source = ROOT / row['path']
        if hashlib.sha256(source.read_bytes()).hexdigest() != row['sha256']:
            raise ValueError('license input hash mismatch: ' + row['path'])
        relative = Path('META-INF/licenses') / source.name
        target = classes / relative
        target.parent.mkdir(parents=True, exist_ok=True)
        shutil.copyfile(source, target)
        entries[relative.as_posix()] = target
    with zipfile.ZipFile(artifact, 'w', zipfile.ZIP_DEFLATED) as jar:
        for name, path in sorted(entries.items()):
            info = zipfile.ZipInfo(name, (1980, 1, 1, 0, 0, 0))
            info.compress_type = zipfile.ZIP_DEFLATED
            info.external_attr = 0o644 << 16
            jar.writestr(info, path.read_bytes())
    return len(entries)


def main():
    p = argparse.ArgumentParser(description=__doc__)
    p.add_argument('--java-home', type=Path, default=os.environ.get('JAVA_HOME'))
    p.add_argument('--api-java-home', type=Path, default=os.environ.get('RECOVERY_API_JAVA_HOME'))
    p.add_argument('--output', type=Path, default=ROOT / 'build/source')
    args = p.parse_args()
    if not args.java_home or not args.api_java_home:
        p.error('set JAVA_HOME to JDK 26 and RECOVERY_API_JAVA_HOME to a JDK 17 system image')
    out = args.output.resolve()
    if out.exists():
        p.error('output must be a fresh directory')
    config = ROOT / 'tools/build-data'
    manifest = json.loads((config / 'source-manifest.json').read_text())
    for row in manifest['sources'] + manifest['resources'] + manifest.get('licenses', []):
        path = ROOT / row['path']
        if hashlib.sha256(path.read_bytes()).hexdigest() != row['sha256']:
            raise SystemExit('canonical input hash mismatch: ' + row['path'])
    out.mkdir(parents=True)
    raw = out / 'raw'
    empty = out / 'empty-classpath'
    empty.mkdir()
    source_args = out / 'sources.args'
    source_args.write_text('\n'.join(json.dumps(str(ROOT / row['path'])) for row in manifest['sources']))
    options = ['-source', '25', '-target', '25', '--system', str(args.api_java_home.resolve()),
               '-encoding', 'UTF-8', '-g', '-proc:none', '-implicit:none',
               '-classpath', str(empty), '-sourcepath', str(empty), '-d', str(raw)]
    for name in EXPORTS:
        options += ['--add-exports', name + '=ALL-UNNAMED']
    cmd = [str(args.java_home / 'bin/javac'), '-J-Xmx4g', *options, '@' + str(source_args)]
    (out / 'compile-command.json').write_text(json.dumps(cmd, indent=2))
    with (out / 'compile.log').open('w') as log:
        subprocess.run(cmd, cwd=ROOT, stdout=log, stderr=log, check=True)
    subprocess.run([sys.executable, str(ROOT / 'tools/prune-compile-helpers.py'),
                    '--input', str(raw), '--output', str(out / 'pruned'),
                    '--whitelist', str(config / 'iterator-whitelist.json')], check=True)
    classes = out / 'classes'
    subprocess.run([sys.executable, str(ROOT / 'tools/restore-member-names.py'),
                    '--input', str(out / 'pruned'), '--output', str(classes),
                    '--map', str(config / 'metadata-restore-map.json.gz')], check=True)
    for row in manifest['resources']:
        source = ROOT / row['path']
        target = classes / source.relative_to(ROOT / 'resources')
        target.parent.mkdir(parents=True, exist_ok=True)
        shutil.copyfile(source, target)
    artifact = out / 'spire.presentation-11.8.3-source.jar'
    package_runtime(classes, artifact, manifest)
    record = dict(status='PASS_SOURCE_ONLY_BUILD', sources=len(manifest['sources']),
                  runtimeClasses=len(list(classes.rglob('*.class'))),
                  resources=len(manifest['resources']), licenses=len(manifest.get('licenses', [])), jar=artifact.name,
                  sha256=hashlib.sha256(artifact.read_bytes()).hexdigest(),
                  originalOrDependencyJarsUsed=False, bytecodeMajor=69,
                  scope='Compilation and packaging gate;behavior, structure and visual gates are separate.')
    (out / 'verification.json').write_text(json.dumps(record, indent=2))
    print(json.dumps(record))


if __name__ == '__main__':
    main()
