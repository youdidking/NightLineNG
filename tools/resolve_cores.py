# NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
# AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
"""Resolve both Android core sources once for the two ABI builds."""
import json
import re
import sys
import urllib.request
from pathlib import Path

sources = {
    'xray': ('XTLS/Xray-core', 'v26.12.22', 'cb0b20ee851d7fd68a903756b0c6ae3cd6486349'),
    'singbox': ('SagerNet/sing-box', 'v1.14.11', 'dd41fd809165ededc39f55d8017713cc7a223b30'),
}
def get(url):
    with urllib.request.urlopen(url,timeout=30) as response:
        return json.load(response)

def resolve(latest):
    result={}
    for key,(repo,tag,sha) in sources.items():
        if latest:
            url='https://api.github.com/repos/'+repo
            release=get(url+'/releases/latest')
            candidate=release['tag_name']
            if release['draft'] or release['prerelease'] or not re.fullmatch(r'v\d+\.\d+\.\d+',candidate):
                raise ValueError('Not a stable tag')
            if tuple(map(int,candidate[1:].split('.')))>tuple(map(int,tag[1:].split('.'))):
                tag=candidate
                sha=get(url+'/commits/'+tag)['sha']
        if not re.fullmatch('[a-f0-9]{40}',sha):
            raise ValueError('Bad SHA')
        result[key]={'version':tag,'sha':sha,'repo':repo}
    return result

if __name__=='__main__':
    data=resolve('--latest' in sys.argv)
    target=Path('app/src/main/assets/cores.json')
    target.parent.mkdir(parents=True,exist_ok=True)
    target.write_text(json.dumps(data,indent=2)+'\n')
    print(target.read_text())
