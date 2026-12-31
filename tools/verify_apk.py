# NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
# AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
"""Fail if an APK is missing a core, notice, data, or has a wrong ELF target."""
import os
import re
import ssl
import subprocess
from hashlib import sha256
import struct
import sys
from pathlib import Path
from zipfile import ZipFile

abi_targets = {'armeabi-v7a': (1, 40), 'arm64-v8a': (2, 183)}
libraries = {'lib' + x + '.so' for x in (
    'alan-oob','fox','free','patt','psiphon-tunnel-core','lyrebird','concord','xray', 'singbox','usque','hev-socks5-tunnel','nightline-awg','tor','aether',
    'nightline-tun2socks','gojni','c++_shared')}
assets = [
    'atlas.txt','regions.txt','bridges.txt',
    'licenses/Alan-AGPL-3.0.txt','licenses/Alan-NOTICE.txt','licenses/arman-vpn-LICENSE.txt','licenses/Bridge-GPL.txt','licenses/Bridge-gvisor.txt','patt/regions.txt','patt/entries.txt',
    'nightline/worker-single-file.js', 'geoip/country.bin',
    'licenses/db-ip-lite-CC-BY-4.0.txt', 'licenses/NightLineNG-GPL-3.0.txt',
    'licenses/THIRD_PARTY_NOTICES.md', 'licenses/psiphon-tunnel-core-LICENSE.txt',
    'licenses/flag-icons-MIT.txt', 'licenses/ndk-NOTICE.txt',
    'rules/geoip.dat','rules/geosite.dat','rules/geoip-ir.srs','rules/geosite-ir.srs'
]

def require(ok, message):
    if not ok:
        raise ValueError(message)

def verify_flags(z):
    # Resource shrinking may rename APK entries. Compare their contents instead.
    source = Path(__file__).resolve().parents[1] / 'app/src/main'
    mapping = source / 'java/com/nightline/ng/ui/screens/FlagImages.kt'
    names = set(re.findall(r'R\.drawable\.(nl_flag_[a-z]+)\b', mapping.read_text(encoding='utf-8')))
    require(names, 'No country flags referenced in FlagImages.kt')
    packaged = {sha256(z.read(info)).digest() for info in z.infolist()
                if info.filename.endswith('.webp') and not info.filename.startswith('assets/')}
    missing = []
    for name in sorted(names):
        path = source / 'res/drawable-nodpi' / (name + '.webp')
        if not path.is_file() or sha256(path.read_bytes()).digest() not in packaged:
            missing.append(name)
    require(not missing, 'Missing or changed flag images: ' + ', '.join(missing))
    print(f'Verified {len(names)} country flag references')

def verify(path):
    apk = Path(path)
    with ZipFile(apk) as z:
        require(z.testzip() is None, 'APK CRC failure')
        names = z.namelist()
        require(len(set(names)) == len(names), 'Duplicate APK entries')
        libs = [n for n in names if n.startswith('lib/') and n.endswith('.so')]
        abis = {p.split('/')[1] for p in libs}
        require(len(abis) == 1, f'Not a split: {abis}')
        abi = abis.pop()
        require(abi in abi_targets and abi in apk.name, f'Incorrect target: {abi}')
        missing = libraries - {Path(f).name for f in libs}
        require(not missing, f'{abi} missing libraries: {sorted(missing)}')
        for name in libs:
            with z.open(name) as f:
                data = f.read(8192)
            require(data[:4] == b'\x7fELF' and data[5] == 1, name)
            require((data[4], struct.unpack_from('<H',data,18)[0]) == abi_targets[abi], name)
            if abi == 'arm64-v8a':
                offset = struct.unpack_from('<Q', data, 32)[0]
                size, count = struct.unpack_from('<HH', data, 54)
                for i in range(count):
                    start = offset + i * size
                    if struct.unpack_from('<I',data,start)[0] == 1:
                        file_offset, addr = struct.unpack_from('<QQ',data,start+8)
                        align = struct.unpack_from('<Q',data,start+48)[0]
                        require(align >= 16384 and (file_offset - addr) % 16384 == 0,
                                f'ARM64 LOAD segment is not aligned for 16 KiB pages in {name}')
        for name in [f'assets/{a}' for a in assets] + ['AndroidManifest.xml', 'classes.dex']:
            require(z.getinfo(name).file_size > 0, name)
        # R8 may shorten resource paths. Check by extension instead of base name.
        require(sum(n.endswith('.ttf') for n in names) >= 8, 'Missing fonts')
        verify_flags(z)
        print(f'{apk.name} / {abi} / {len(libs)} ELF files / {apk.stat().st_size} bytes / verified')

def verify_signatures(files):
    # Use the same stable Android build-tools selection as compact_apk.py.
    root = Path(os.environ['ANDROID_HOME']) / 'build-tools'
    tools = [p for p in root.glob('*/apksigner') if re.fullmatch(r'\d+\.\d+\.\d+', p.parent.name)]
    require(tools, 'No stable Android apksigner found')
    signer = max(tools, key=lambda p: tuple(map(int, p.parent.name.split('.'))))
    print(f'Verifying both APKs with {signer}', flush=True)
    fingerprints = {}
    for apk in files:
        # apksigner versions vary in their human-readable signer labels.
        result = subprocess.run([signer, 'verify', '--print-certs-pem', apk],
                                stdout=subprocess.PIPE, text=True, check=True)
        certs = re.findall(r'-----BEGIN CERTIFICATE-----.*?-----END CERTIFICATE-----',
                           result.stdout, re.S)
        digests = {sha256(ssl.PEM_cert_to_DER_cert(cert)).hexdigest() for cert in certs}
        require(len(digests) == 1, f'{apk}: expected one signing certificate, got {len(digests)}')
        fingerprints[apk] = digests.pop()
        expected = os.environ.get("EXPECTED_CERT", "").lower()
        if expected or Path(apk).parent.name == "release":
            require(fingerprints[apk] == expected, f"{apk}: signed APK does not match the permanent certificate")
        print(f'{apk}: verified certificate SHA-256 {fingerprints[apk]}')
    require(len(fingerprints) == 2 and len(set(fingerprints.values())) == 1,
            'Expected two different APK files with identical signing certificates')

if __name__ == '__main__':
    try:
        if sys.argv[1:2] == ['--signatures']:
            verify_signatures(sys.argv[2:])
        else:
            require(len(sys.argv) > 1, 'Pass one or more APK paths')
            for filename in sys.argv[1:]:
                verify(filename)
    except Exception as exc:
        message = str(exc).replace('%', '%25').replace('\r', '%0D').replace('\n', '%0A')
        print(f'::error title=APK validation::{Path(sys.argv[-1]).name} - {type(exc).__name__}: {message}', flush=True)
        raise
