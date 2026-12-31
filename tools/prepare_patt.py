# NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
# AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
"""Use the two hash-pinned PattNG distributions. No installation or execution."""
from prepare_android import ROOT, MAIN, verified, extract
import base64, hashlib, json, subprocess, tempfile, zlib
from pathlib import Path
from zipfile import ZipFile

def prepare(work, target):
    manifest = json.loads((ROOT/'tools/patt.json').read_text())
    key = manifest.pop('listVerificationKey')
    digest = base64.b64encode(hashlib.sha256(key.encode('ascii')).digest()).decode()
    for abi,(url,sha) in manifest.items():
        with ZipFile(verified(url,sha,work)) as z:
            for src,dst in [('libaether.so','libpatt.so'),('libpsiphon-tunnel-core.so','libpsiphon-tunnel-core.so'),('liblyrebird.so','liblyrebird.so')]:
                extract(z,'lib/'+abi+'/'+src,target/'jniLibs'/abi/dst)
            if abi != 'arm64-v8a': continue
            doc=json.loads(zlib.decompress(z.read('assets/psiphon_servers.dat')))
            if doc['signingPublicKeyDigest']!=digest: raise ValueError('Unexpected server list signer')
            (work/'key.der').write_bytes(base64.b64decode(key))
            (work/'signature').write_bytes(base64.b64decode(doc['signature']))
            data=doc['data'].encode()
            subprocess.run(['openssl','dgst','-sha256','-keyform','DER','-verify',str(work/'key.der'),
                            '-signature',str(work/'signature')],input=data,check=True)
            countries=set()
            for line in doc['data'].splitlines():
                try:
                    code=json.loads(bytes.fromhex(line.strip()).split(b' ',4)[4])['region']
                    if len(code)==2 and code.isascii() and code.isalpha(): countries.add(code.upper())
                except (ValueError,IndexError,KeyError): pass
            if not countries: raise ValueError('No valid entries')
            dest=target/'assets'/'patt'
            dest.mkdir(parents=True,exist_ok=True)
            (dest/'entries.txt').write_bytes(data)
            (dest/'regions.txt').write_text('\n'.join(sorted(countries)))
            print(len(countries),'regions verified')
if __name__=='__main__':
    with tempfile.TemporaryDirectory() as d: prepare(Path(d),MAIN)
