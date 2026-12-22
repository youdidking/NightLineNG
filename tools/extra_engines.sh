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
  curl --retry 3 -fsSL "https://github.com/armanlife/arman-vpn-client/releases/download/v1.0.24/arman-vpn-core-linux-$arch.tar.gz" -o "$work/$arch.tgz"
  echo "$fox  $work/$arch.tgz" | sha256sum -c -
  tar -xOzf "$work/$arch.tgz" "arman-vpn-core-linux-$arch/arman-vpn-core" > "$dir/libfox.so"
  chmod 755 "$dir/libfox.so"
  tar -xOzf "$work/$arch.tgz" "arman-vpn-core-linux-$arch/LICENSE" > "$licenses/arman-vpn-LICENSE.txt"
done <<'PINS'
arm64-v8a arm64 b50ef2a7139d318a465e9b38136db716ed1de886fefc8bd9f89e44effa73a4e1 ae92ad6fc552595249a4ab1ddb45388730fd65d28df90d38c138454cb0dbf1b3
armeabi-v7a armv7 e7d01e18ec01acbfb4cd43123a79f63e362248b53a451ad3c7cf9f3d9de9946d 1b640d1bd57f1824c2c4003ef57aa83519ef06d5e50171c4f1daf227e16472ab
PINS
