#!/usr/bin/env bash
set -euo pipefail
base=app/src/main
licenses=$base/assets/licenses
mkdir -p "$licenses"
cp NOTICE "$licenses/Alan-NOTICE.txt"
cp licenses/Alan-AGPL-3.0.txt "$licenses/"
work=$(mktemp -d)
# Arman 1.0.24. Register the packaged Android relay as the mobile client does.
trap 'rm -rf -- "$work"' EXIT
rev=dbceb19e266d6e771a42dd1f144bc6d3a4e39dcc
curl --retry 3 -fsSL "https://codeload.github.com/armanlife/arman-vpn-client/tar.gz/$rev" -o "$work/core.tgz"
echo "418c809903d9695d54ce8db7cdfa06dfeeda5ec1ca7f65da78d41acd826dae86  $work/core.tgz" | sha256sum -c -
tar xzf "$work/core.tgz" -C "$work" --strip-components=1 "arman-vpn-client-$rev/core" "arman-vpn-client-$rev/LICENSE"
cp "$work/LICENSE" "$licenses/arman-vpn-LICENSE.txt"
cat > "$work/core/cmd/arman-vpn-core/nightline.go" <<'GO'
package main

import (
    "os"
    "path/filepath"
    "github.com/armanlife/arman-vpn-client/core/internal/warp"
)

func init() {
    exe := os.Args[0]
    if !filepath.IsAbs(exe) {
        exe, _ = os.Executable()
    }
    if filepath.IsAbs(exe) {
        warp.SetBinary(filepath.Join(filepath.Dir(exe), "libfoxrelay.so"))
    }
}
GO
while read -r abi arch native relay; do
  dir="$base/jniLibs/$abi"
  mkdir -p "$dir"
  curl --retry 3 -fsSL "https://raw.githubusercontent.com/DrAlanK/Alan-RIP-Dpi-Android/f4524b5b189c9fffe2b603174ac60b98dd11839a/app/src/main/jniLibs/$abi/libalan-oob.so" -o "$dir/libalan-oob.so"
  echo "$native  $dir/libalan-oob.so" | sha256sum -c -
  nm -D "$dir/libalan-oob.so" > "$work/symbols"
  for symbol in nativeSendOob nativeWaitReadable nativeTuneTcpSocket; do
    grep -F "Java_com_alan_ripdpi_core_AlanNativeSocket_$symbol" "$work/symbols"
  done
  curl --retry 3 -fsSL "https://github.com/arman-org/Aether/releases/download/arman-v2.4.0-1/aether-android-$abi.tar.gz" -o "$work/$abi.gz"
  echo "$relay  $work/$abi.gz" | sha256sum -c -
  tar -xOzf "$work/$abi.gz" aether > "$dir/libfoxrelay.so"
  for notice in aether-LICENSE THIRD-PARTY-NOTICES; do
    tar -xOzf "$work/$abi.gz" "LICENSES/$notice.txt" > "$licenses/fox-relay-$notice.txt"
  done
  out="$PWD/$dir/libfox.so"
  (cd "$work/core" && CGO_ENABLED=0 GOOS=linux GOARCH="$arch" GOARM=7 go build -trimpath -buildvcs=false \
    -ldflags="-s -w -X github.com/armanlife/arman-vpn-client/core/internal/version.Current=1.0.24" \
    -o "$out" ./cmd/arman-vpn-core)
  chmod 755 "$dir/libfox.so" "$dir/libfoxrelay.so"
done <<'PINS'
arm64-v8a arm64 b50ef2a7139d318a465e9b38136db716ed1de886fefc8bd9f89e44effa73a4e1 abf96a03b09835538d934de05ce3eda42535f2b0a7441b8f99bc0ad7c854d934
armeabi-v7a arm e7d01e18ec01acbfb4cd43123a79f63e362248b53a451ad3c7cf9f3d9de9946d 6c74401549f53b0772833d55dfd05f8a079ceb72ccf5c951aede10d9ae6bcddc
PINS
