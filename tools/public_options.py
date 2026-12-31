# NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
# AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
"""Restrict a provider's own server list to the user's selection. No arbitrary dial targets."""
from pathlib import Path
def patch(path,old,new):
    file=Path(path)
    text=file.read_text()
    if text.count(old)!=1: raise ValueError(f'Unexpected upstream in {path}')
    file.write_text(text.replace(old,new))
Path("nightline.go").write_text('''// NightLineNG provider selection, GPL-3.0-or-later
package main
import (
    "net"
    "os"
    "strconv"
)
func nlPort(address string) bool {
    selected:=os.Getenv("NL_SERVICE_PORT")
    if selected=="" { return true }
    _,port,err:=net.SplitHostPort(address)
    return err==nil && port==selected
}
func nlTransport(s VPNServer) bool {
    if !nlPort(s.Address) { return false }
    switch os.Getenv("NL_TRANSPORT") {
    case "tcp": return !s.UDP && s.Obfs4==""
    case "udp": return s.UDP
    case "obfs4": return s.Obfs4!=""
    default: return true
    }
}
func nlOperaPort(ports []int) (int,bool) {
    if len(ports)==0 { ports=[]int{443} }
    selected:=os.Getenv("NL_SERVICE_PORT")
    for _,port:=range ports {
        if selected=="" || strconv.Itoa(port)==selected { return port,true }
    }
    return 0,false
}
''')
patch("tunnels.go","if taken[s.key()] ||","if !nlTransport(s) || taken[s.key()] ||")
patch("opera.go","port := 443\n\t\tif len(e.Ports) > 0 {\n\t\t\tport = e.Ports[0]\n\t\t}", "port,ok := nlOperaPort(e.Ports)\n\t\tif !ok { continue }")
start='func (p *Pool) dial(ctx context.Context, s Server) (net.Conn, error) {'
patch("pool.go",start,start+'\n if !nlPort(s.Address) { return nil, net.InvalidAddrError("service port unavailable") }')
