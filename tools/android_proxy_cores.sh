#!/usr/bin/env bash
# NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
# AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.

set -euo pipefail
src=$(mktemp -d)
mkdir -p app/src/main/jniLibs/{arm64-v8a,armeabi-v7a}
ndk="$ANDROID_NDK_ROOT/toolchains/llvm/prebuilt/linux-x86_64/bin"
# Use Android libc for endpoint DNS on both ABIs.
build_go_core() {
  local name="$1"
  local repo="$2"
  local sha="$3"
  local pkg="$4"
  local out_name="$5"
  local tags="$6"

  echo "=== Building $name ($out_name) at $sha for arm64-v8a & armeabi-v7a ==="
  # Shallow fetch of the exact blueprint SHA, not a moving branch tip
  # (sing-box's default branch was 'testing' when it was read).
  git init -q "$src/$name"
  git -C "$src/$name" remote add origin "$repo"
  git -C "$src/$name" fetch -q --depth 1 origin "$sha"
  git -C "$src/$name" checkout -q FETCH_HEAD
  test "$(git -C "$src/$name" rev-parse HEAD)" = "$sha"
  pushd "$src/$name" > /dev/null

  local ldflags="-s -w -buildid= -checklinkname=0"
  if [ "$name" = "sing-box" ]; then
    local sb_version
    sb_version="$(jq -er .singbox.version "$GITHUB_WORKSPACE/app/src/main/assets/cores.json")"
    ldflags="$ldflags -X github.com/sagernet/sing-box/constant.Version=${sb_version#v}"
  fi
  local abi cc arch dest
  for abi in arm64-v8a armeabi-v7a; do
    case "$abi" in
      arm64-v8a) arch=arm64; cc=aarch64-linux-android24-clang ;;
      armeabi-v7a) arch=arm; cc=armv7a-linux-androideabi24-clang ;;
    esac
    dest="$GITHUB_WORKSPACE/app/src/main/jniLibs/$abi/$out_name"
    CGO_ENABLED=1 GOOS=android GOARCH="$arch" GOARM=7 CC="$ndk/$cc" CXX="$ndk/$cc++" \
      go build -buildmode=pie -trimpath -tags "netcgo${tags:+,$tags}" \
      -ldflags="$ldflags -extldflags=-Wl,-z,max-page-size=16384" -o "$dest" "$pkg"
    "$ndk/llvm-readelf" -lW "$dest" > "$RUNNER_TEMP/$name-$abi.elf"
    grep -F 'interpreter: /system/bin/linker' "$RUNNER_TEMP/$name-$abi.elf"
  done
  mkdir -p "$GITHUB_WORKSPACE/app/src/main/assets/licenses"
  for lic in LICENSE LICENSE.md COPYING; do
    if [ -f "$lic" ]; then
      cp "$lic" "$GITHUB_WORKSPACE/app/src/main/assets/licenses/${name}-LICENSE.txt"
      break
    fi
  done
  test -s "$GITHUB_WORKSPACE/app/src/main/assets/licenses/${name}-LICENSE.txt" \
    || { echo "::error::no licence file found for $name at the pinned SHA"; exit 1; }
  popd > /dev/null
}

# 1. Xray-core
build_go_core "xray" "https://github.com/XTLS/Xray-core.git" "$(jq -er .xray.sha app/src/main/assets/cores.json)" "./main" "libxray.so" ""

# 2. sing-box
build_go_core "sing-box" "https://github.com/SagerNet/sing-box.git" "$(jq -er .singbox.sha app/src/main/assets/cores.json)" "./cmd/sing-box" "libsingbox.so" "with_gvisor,with_quic,with_utls,with_wireguard,with_clash_api"
