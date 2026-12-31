#!/usr/bin/env bash
# NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
# AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
set -euo pipefail
base=app/src/main
licenses=$base/assets/licenses
mkdir -p "$licenses"
cp NOTICE "$licenses/VEC-NOTICE.txt"
cp licenses/VEC-AGPL-3.0.txt "$licenses/VEC-AGPL-3.0.txt"
work=$(mktemp -d)
# Arman 1.0.24. Register the packaged Android relay as the mobile client does.
trap 'rm -rf -- "$work"' EXIT
rev=dbceb19e266d6e771a42dd1f144bc6d3a4e39dcc
curl --retry 3 -fsSL "https://codeload.github.com/armanlife/arman-vpn-client/tar.gz/$rev" -o "$work/core.tgz"
echo "418c809903d9695d54ce8db7cdfa06dfeeda5ec1ca7f65da78d41acd826dae86  $work/core.tgz" | sha256sum -c -
tar xzf "$work/core.tgz" -C "$work" --strip-components=1 "arman-vpn-client-$rev/core" "arman-vpn-client-$rev/LICENSE"
cp "$work/LICENSE" "$licenses/arman-vpn-LICENSE.txt"
# The upstream auxv constructor is for a shared library, not a standalone process.
mv "$work/core/mobile/auxv_android.go" "$work/auxv_android.go"
mkdir -p "$work/core/cmd/nightline"
cat > "$work/core/cmd/nightline/main.go" <<'GO'
package main
import (
    "fmt"
    "os"
    "bufio"
    "time"
    "os/signal"
    "syscall"
    "github.com/armanlife/arman-vpn-client/core/mobile"
)
func main() {
    if len(os.Args)!=2 { os.Exit(2) }
    stop:=make(chan os.Signal,1)
    signal.Notify(stop,syscall.SIGTERM,os.Interrupt)
    if mobile.Start(os.Args[1],false)!=nil { os.Exit(3) }
    defer mobile.Stop()
    go func(){
        input:=bufio.NewScanner(os.Stdin)
        for input.Scan() {
            switch input.Text() {
            case "up": mobile.NetworkChanged(true)
            case "down": mobile.NetworkChanged(false)
            }
        }
        stop<-os.Interrupt
    }()
    for i:=0;i<120;i++ {
        if addr:=mobile.DashboardAddress();addr!="" {
            fmt.Println("NLREADY "+addr)
            break
        }
        time.Sleep(100*time.Millisecond)
    }
    for mobile.Running() {
        select {case <-stop: return; case <-time.After(5*time.Second):}
    }
}
GO
ndk="${ANDROID_NDK_ROOT:?Android NDK required}/toolchains/llvm/prebuilt/linux-x86_64/bin"
while read -r abi arch native; do
  dir="$base/jniLibs/$abi"
  mkdir -p "$dir"
  curl --retry 3 -fsSL "https://raw.githubusercontent.com/DrAlanK/Alan-RIP-Dpi-Android/f4524b5b189c9fffe2b603174ac60b98dd11839a/app/src/main/jniLibs/$abi/libalan-oob.so" -o "$dir/libalan-oob.so"
  echo "$native  $dir/libalan-oob.so" | sha256sum -c -
  nm -D "$dir/libalan-oob.so" > "$work/symbols"
  for symbol in nativeSendOob nativeWaitReadable nativeTuneTcpSocket; do
    grep -F "Java_com_alan_ripdpi_core_AlanNativeSocket_$symbol" "$work/symbols"
  done
  cc="$ndk/aarch64-linux-android24-clang"
  if [ "$arch" = arm ]; then cc="$ndk/armv7a-linux-androideabi24-clang"; fi
  test -x "$cc"
  out="$PWD/$dir/libfox.so"
  (cd "$work/core" && CC="$cc" CGO_ENABLED=1 GOOS=android GOARCH="$arch" GOARM=7 go build -buildmode=pie -trimpath -buildvcs=false \
    -ldflags="-s -w -extldflags=-Wl,-z,max-page-size=16384 -X github.com/armanlife/arman-vpn-client/core/internal/version.Current=1.0.24" \
    -o "$out" ./cmd/nightline)
  chmod 755 "$dir/libfox.so"
done <<'PINS'
arm64-v8a arm64 b50ef2a7139d318a465e9b38136db716ed1de886fefc8bd9f89e44effa73a4e1
armeabi-v7a arm e7d01e18ec01acbfb4cd43123a79f63e362248b53a451ad3c7cf9f3d9de9946d
PINS
