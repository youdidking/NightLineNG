#!/usr/bin/env bash
# NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
# AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
# Build against Bionic so Go's cgo resolver follows the active Android network.
set -euo pipefail
root="$PWD/app/src/main"
src="$(mktemp -d)"
sha=671805cc9fd54748ace416710c886d556fb33bd0
git init -q "$src"
git -C "$src" fetch --depth=1 https://github.com/Diniboy1123/usque.git "$sha"
git -C "$src" checkout --detach FETCH_HEAD
cd "$src"
test "$(git rev-parse HEAD)" = "$sha"
mkdir -p "$root/assets/licenses"
cp LICENSE.md "$root/assets/licenses/usque-LICENSE.txt"
bin="$ANDROID_NDK_ROOT/toolchains/llvm/prebuilt/linux-x86_64/bin"
for abi in arm64-v8a armeabi-v7a; do
  case "$abi" in
    arm64-v8a) arch=arm64; cc=aarch64-linux-android24-clang ;;
    armeabi-v7a) arch=arm; cc=armv7a-linux-androideabi24-clang ;;
  esac
  mkdir -p "$root/jniLibs/$abi"
  dest="$root/jniLibs/$abi/libusque.so"
  GOOS=android GOARCH="$arch" GOARM=7 CGO_ENABLED=1 CC="$bin/$cc" CXX="$bin/$cc++" \
    go build -mod=readonly -buildmode=pie -trimpath -tags netcgo \
    -ldflags="-s -w -checklinkname=0 -extldflags=-Wl,-z,max-page-size=16384" -o "$dest" .
  "$bin/llvm-readelf" -lW "$dest" | grep 'interpreter: /system/bin/linker'
done
