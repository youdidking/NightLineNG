#!/usr/bin/env bash
# NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
# AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
# Run locally once. The key and passwords stay outside the source directory.
set -euo pipefail
umask 077
repo="${1:?usage: bash tools/setup-signing.sh OWNER/REPO}"
[[ "$repo" =~ ^[A-Za-z0-9_.-]+/[A-Za-z0-9_.-]+$ ]] || exit 2
for cmd in gh keytool openssl base64; do command -v "$cmd" >/dev/null; done
gh auth status
names=$(gh secret list --repo "$repo" --json name --jq '.[].name')
if grep -q '^NIGHTLINE_KEY' <<<"$names"; then
  echo "Signing secrets already exist. Restore missing entries using the original key." >&2
  exit 1
fi
dir="$HOME/.nightline-keys/${repo//\//-}"
mkdir -p "$HOME/.nightline-keys"
mkdir "$dir"
export NIGHTLINE_PASS
NIGHTLINE_PASS=$(openssl rand -hex 30)
printf '%s\n' "$NIGHTLINE_PASS" > "$dir/password"
keytool -genkeypair -storetype PKCS12 -alias nightline -keystore "$dir/release.p12" \
  -storepass:env NIGHTLINE_PASS -keypass:env NIGHTLINE_PASS -keyalg RSA -keysize 3072 \
  -validity 10000 -dname "CN=NightLineNG"
echo "Back up $dir securely. Keep it out of Git."
base64 < "$dir/release.p12" | tr -d '\r\n' | gh secret set NIGHTLINE_KEYSTORE_BASE64 --repo "$repo"
printf '%s' nightline | gh secret set NIGHTLINE_KEY_ALIAS --repo "$repo"
for name in NIGHTLINE_KEYSTORE_PASSWORD NIGHTLINE_KEY_PASSWORD; do
  printf '%s' "$NIGHTLINE_PASS" | gh secret set "$name" --repo "$repo"
done
