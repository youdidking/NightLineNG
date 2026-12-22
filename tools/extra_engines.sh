#!/usr/bin/env bash
set -euo pipefail
base=app/src/main
licenses=$base/assets/licenses
mkdir -p "$licenses"
cp NOTICE "$licenses/Alan-NOTICE.txt"
cp licenses/Alan-AGPL-3.0.txt "$licenses/"
work=$(mktemp -d)
while read -r abi arch native fox; do
  dir="$base/jniLibs/$abi"
  mkdir -p "$dir"
  curl --retry 3 -fsSL "https://raw.githubusercontent.com/DrAlanK/Alan-RIP-Dpi-Android/f4524b5b189c9fffe2b603174ac60b98dd11839a/app/src/main/jniLibs/$abi/libalan-oob.so" -o "$dir/libalan-oob.so"
  echo "$native  $dir/libalan-oob.so" | sha256sum -c -
  nm -D "$dir/libalan-oob.so" > "$work/symbols"
  for symbol in nativeSendOob nativeWaitReadable nativeTuneTcpSocket; do
    grep -F "Java_com_alan_ripdpi_core_AlanNativeSocket_$symbol" "$work/symbols"
  done
  curl --retry 3 -fsSL "https://github.com/armanlife/arman-vpn-client/releases/download/v1.0.22/arman-vpn-core-1.0.22-linux-$arch.tar.gz" -o "$work/$arch.tgz"
  echo "$fox  $work/$arch.tgz" | sha256sum -c -
  tar -xOzf "$work/$arch.tgz" "arman-vpn-core-linux-$arch/arman-vpn-core" > "$dir/libfox.so"
  chmod 755 "$dir/libfox.so"
  tar -xOzf "$work/$arch.tgz" "arman-vpn-core-linux-$arch/LICENSE" > "$licenses/arman-vpn-LICENSE.txt"
done <<'PINS'
arm64-v8a arm64 b50ef2a7139d318a465e9b38136db716ed1de886fefc8bd9f89e44effa73a4e1 b4aabffee2da3f37b4fd6dada228653e8706d813c463a8323501b1b581e18545
armeabi-v7a armv7 e7d01e18ec01acbfb4cd43123a79f63e362248b53a451ad3c7cf9f3d9de9946d 6e6b81ce320b11ee7bed4894aa7e4e62ec64daaa48d37469501ebfa9fc11f2be
PINS
