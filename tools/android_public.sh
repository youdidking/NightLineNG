#!/usr/bin/env bash
# NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
# AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
set -euo pipefail
root="$PWD/app/src/main"
src="$(mktemp -d)"
rev=570a78346270d5f6d95b7b211b2d3d8e685dac1f
git init -q "$src"
git -C "$src" fetch --depth=1 https://github.com/m4hdisa/Bridge-Android.git "$rev"
git -C "$src" checkout --detach FETCH_HEAD
test "$(git -C "$src" rev-parse HEAD)" = "$rev"
mkdir -p "$root/assets/licenses"
cp "$src/LICENSE" "$root/assets/licenses/Bridge-GPL.txt"
cd "$src/native/free"
python3 "$root/../../../tools/public_options.py"
export GOTOOLCHAIN=go1.26.10
go mod download
go mod verify
sed -n "42,49p" "$src/.github/get-free.sh" | sed "s/libfree.so and libhello.so/libfree.so/g;s/LICENSE-Apache-2.0.txt/Bridge-gvisor.txt/g" > "$root/assets/licenses/Bridge-NOTICE.txt"
for mod in golang.org/x/sys golang.org/x/time github.com/google/btree; do cp "$(go list -m -f '{{.Dir}}' "$mod")/LICENSE" "$root/assets/licenses/Bridge-${mod##*/}.txt"; done
cp "$(go list -m -f '{{.Dir}}' gvisor.dev/gvisor)/LICENSE" "$root/assets/licenses/Bridge-gvisor.txt"
for abi in arm64-v8a armeabi-v7a; do
  case "$abi" in
    arm64-v8a) arch=arm64; os=android ;;
    armeabi-v7a) arch=arm; os=linux ;;
  esac
  mkdir -p "$root/jniLibs/$abi"
  CGO_ENABLED=0 GOOS="$os" GOARCH="$arch" GOARM=7 go build -mod=readonly -trimpath -buildvcs=false -ldflags="-s -w -buildid=" -o "$root/jniLibs/$abi/libfree.so" .
done
