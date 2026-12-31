# NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
# AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
"""Recompress the same split without replacing any app content or changing its signer."""
import ctypes as C
import glob
from functools import lru_cache
import hashlib
import os
from pathlib import Path
import re
import struct
import subprocess
import sys
import tempfile
import zipfile
import zlib

signature = re.compile(r'META-INF/(?:MANIFEST\.MF|[^/]+\.(?:SF|RSA|DSA|EC))$', re.I)
lib = C.CDLL("libdeflate.so.0")
lib.libdeflate_alloc_compressor.argtypes = [C.c_int]
lib.libdeflate_alloc_compressor.restype = C.c_void_p
lib.libdeflate_deflate_compress.argtypes = [C.c_void_p, C.c_void_p, C.c_size_t, C.c_void_p, C.c_size_t]
lib.libdeflate_deflate_compress.restype = C.c_size_t
compressor = lib.libdeflate_alloc_compressor(12)
if not compressor:
    raise MemoryError("libdeflate")

def packed(data, limit):
    buf = C.create_string_buffer(limit)
    n = lib.libdeflate_deflate_compress(compressor, data, len(data), buf, limit)
    return buf[:n] if n else None

def contents(apk):
    with zipfile.ZipFile(apk) as z:
        rows = [i for i in z.infolist() if not signature.fullmatch(i.filename)]
        if len(set(i.filename for i in rows)) != len(rows):
            raise ValueError('duplicate entries')
        return {i.filename: (i.compress_type, hashlib.sha256(z.read(i)).digest()) for i in rows}

def repack(source, dest):
    # Standard non-ZIP64 APK. Keep the original raw deflate stream whenever smaller.
    directory = bytearray()
    count = 0
    with zipfile.ZipFile(source) as z, open(source, 'rb') as src, open(dest, 'wb') as out:
        for i in z.infolist():
            if signature.fullmatch(i.filename):
                continue
            if i.compress_type not in (0, 8) or i.flag_bits & 1:
                raise ValueError(i.filename)
            src.seek(i.header_offset+26)
            name_len, extra_len = struct.unpack('<HH',src.read(4))
            src.seek(name_len+extra_len,1)
            raw = src.read(i.compress_size)
            if i.compress_type == 8 and i.file_size >= 32768:
                raw = packed(z.read(i),len(raw)) or raw
            pos = out.tell()
            name = i.filename.encode('utf-8')
            fields = struct.pack('<5H3I2H',20,2048,i.compress_type,0,33,i.CRC,len(raw),i.file_size,len(name),0)
            out.write(b'PK\x03\x04'+fields+name)
            out.write(raw)
            directory.extend(b'PK\x01\x02'+struct.pack('<H',788)+fields+struct.pack('<3H2I',0,0,0,i.external_attr,pos)+name)
            count += 1
        pos = out.tell()
        out.write(directory)
        out.write(struct.pack('<4s4H2IH', b'PK\x05\x06',0,0,count,count,len(directory),pos,0))

@lru_cache(maxsize=1)
def debug_signer():
    """Ask the same Android Gradle plugin that signed both split APKs."""
    try:
        report = subprocess.run(
            ['gradle', '--console=plain', '-PcompactArtifact', ':app:signingReport'],
            cwd=Path(__file__).resolve().parents[1], capture_output=True,
            text=True, timeout=120, check=True,
        ).stdout
    except (OSError, subprocess.SubprocessError):
        return None
    fields = {}
    for line in report.splitlines():
        key, sep, value = line.strip().partition(':')
        if not sep:
            continue
        if key == 'Variant':
            if fields.get('Variant') == 'debug':
                break
            fields = {}
        fields[key] = value.strip()
    fingerprint = fields.get('SHA-256', '').replace(':', '').lower()
    store = Path(fields.get('Store', ''))
    alias = fields.get('Alias', '')
    if (fields.get('Variant') == 'debug' and fields.get('Config') == 'debug'
            and alias.lower() == 'androiddebugkey' and store.is_absolute()
            and store.is_file() and re.fullmatch('[a-f0-9]{64}', fingerprint)):
        return str(store), alias, fingerprint
    return None


def optimize(path):
    apk = Path(path)
    tools = max((Path(p).parent for p in glob.glob(os.environ['ANDROID_HOME']+'/build-tools/*/apksigner')
                 if re.fullmatch(r'\d+\.\d+\.\d+',Path(p).parent.name)),
                key=lambda p: tuple(map(int,p.name.split('.'))))
    signer, align = tools/'apksigner', tools/'zipalign'
    def cert(file):
        output = subprocess.check_output([signer,'verify','--print-certs',file],text=True)
        return re.findall(r'certificate SHA-256 digest: ([0-9a-fA-F]+)',output)
    original = cert(apk)
    if not original:
        raise ValueError('Missing verified signer for ' + apk.name)
    subprocess.run([align,'-c','4',apk],check=True)
    env = os.environ.copy()
    ks = env.get('NIGHTLINE_KEYSTORE_PATH')
    if not ks:
        if not apk.name.endswith('-debug.apk') or apk.parent.name != 'debug':
            raise ValueError('Explicit keystore required for non-debug APKs')
        debug = debug_signer()
        if debug is None or original != [debug[2]]:
            print(f'::warning::{apk.name}: matching debug key unavailable. Keeping the verified Gradle APK.')
            return
        ks, alias, _ = debug
        env.update(NIGHTLINE_KEY_ALIAS=alias,NIGHTLINE_KEYSTORE_PASSWORD='android',NIGHTLINE_KEY_PASSWORD='android')
    elif not Path(ks).is_file():
        raise FileNotFoundError('Configured signing keystore is missing')
    with tempfile.TemporaryDirectory(dir=apk.parent) as tmp:
        raw, aligned, final = (Path(tmp)/s for s in ['raw.apk','aligned.apk','final.apk'])
        repack(apk,raw)
        subprocess.run([align,'-f','-p','4',raw,aligned],check=True)
        subprocess.run([signer,'sign','--ks',ks,'--ks-key-alias',env['NIGHTLINE_KEY_ALIAS'],
            '--ks-pass','env:NIGHTLINE_KEYSTORE_PASSWORD','--key-pass','env:NIGHTLINE_KEY_PASSWORD',
            '--v4-signing-enabled','false','--out',final,aligned],env=env,check=True)
        subprocess.run([align,'-c','4',final],check=True)
        if original != cert(final) or contents(apk)!=contents(final):
            raise ValueError('Signer or app contents changed')
        before, after = apk.stat().st_size,final.stat().st_size
        print(f'{apk.name}: {before:,} -> {min(before,after):,} bytes')
        if after < before:
            final.replace(apk)

if __name__ == '__main__':
    if len(sys.argv)<2:
        raise SystemExit('APK path required')
    for file in sys.argv[1:]:
        optimize(file)
