# Third-party notices

NightLineNG's own code is GPL-3.0-or-later (see `LICENSE`, including why).
Everything below keeps its own licence. No core binary is in this repository:
CI builds or fetches each component and copies its licence text into
`app/src/main/assets/licenses/`; a missing licence text fails CI rather than
shipping silently. This file is an inventory, not a substitute for those
texts, and not legal advice.

## Bundled at CI time

| Component | Pin | Licence | How it ships |
|---|---|---|---|
| [Psiphon Tunnel Core](https://github.com/Psiphon-Labs/psiphon-tunnel-core/tree/v2.0.44) | Android library 2.0.44 | GPL-3.0 | Official AAR, Android ARM only. Network configuration supplied separately by the user. |
| [flag-icons](https://github.com/lipis/flag-icons/tree/v7.8.0) | 7.8.0 | MIT | Local WebP flags, credit and licence in assets/licenses/flag-icons-MIT.txt |
| Android NDK runtime | r28c ARM64 | LLVM runtime licences | libc++_shared.so with 16 KiB alignment. See bundled NDK NOTICE. |
| XTLS/Xray-core | `ea4ba94dc7e678920fbd9ead8ce0b0194ff7a4e2` | MPL-2.0 | separate executable |
| SagerNet/sing-box | `c56f922c48ebbc336ccc53acbc7ed8f1a71f24b3` | GPL-3.0-or-later + name/affiliation condition in its LICENSE | separate executable; NightLineNG is independent and not affiliated with SagerNet |
| Diniboy1123/usque | `671805cc9fd54748ace416710c886d556fb33bd0` | MIT | built for Android by `tools/android_usque.sh` |
| heiher/hev-socks5-tunnel | `74a76b9eca60f34b72f333f8664d353a0c9adf20` | MIT | JNI library |
| amnezia-vpn/amneziawg-go | `1015ffbe5c7c17b1911521bdd9c8f63b8bfc5c11` | MIT (Go deps incl. x/sys, x/crypto, x/net BSD-3-Clause; uber atomic MIT) | cgo/JNI bridge |
| youdidking/NightLine panel | `07b5cf84b20b956af79ea032a66b253c04d2d113`, 2.6.3, hash-checked | **non-commercial + attribution** | asset; its LICENSE, FONT_LICENSES.txt and THIRD_PARTY_NOTICES.txt ship beside it |
| Chocolate4U/Iran-v2ray-rules | 202612160041 | GPL-3.0; upstream data sources keep their licences | geoip.dat, geosite.dat |
| Chocolate4U/Iran-sing-box-rules | cc9b8ed1a1c3da04c27a8e76d4acbf23304f7c12 | GPL-3.0; upstream data sources keep their licences | .srs rule-sets |
| guardianproject/tor-android + Tor | AAR `0.4.9.17` from Maven Central, SHA-1 checked; README at `8a79302e9b931e4545583d935dd71df1b0148941` | BSD-3-Clause; bundled libevent/OpenSSL/zlib/zstd notices still to complete before public distribution | only `libtor.so` extracted, not a Gradle dependency; direct Tor, no bridges |
| QW-AI-Code/Aether | `01c5c93669977f81b589082f3c48169f2d15662d` | **AGPL-3.0-or-later** + its THIRD_PARTY_NOTICES; not relicensed under NightLineNG's GPL | separate executable built by upstream's own script, API 26+; distributing it carries AGPL source obligations |
| xjasonlyu/tun2socks | `a28d36d0bc2f90e5c93dfb9b580354d28be9c8b1` | MIT | optional cgo/JNI bridge beside hev |
| DB-IP IP to Country Lite | December 2026, published SHA-1 checked in CI | CC BY 4.0 — IP Geolocation by DB-IP (https://db-ip.com) | converted in CI to `assets/geoip/country.bin`, attribution in assets and Settings |
| Vazirmatn, JetBrains Mono, Rye, Cinzel Decorative | upstream at CI time | SIL OFL-1.1 | fonts, OFL text in assets |

The non-commercial panel is the one real conflict: the GPL code does not make
an APK containing the panel sellable. Free distribution with attribution is
what both licences allow; selling requires removing the panel or separate
permission.

## Library dependencies (Gradle)

Apache-2.0 unless noted: AndroidX core-ktx 1.15.0, lifecycle-runtime-ktx
2.8.7, activity-compose 1.9.3, Compose BOM 2024.11.00 (ui, ui-graphics,
foundation, animation, material3, material-icons-extended),
navigation-compose 2.8.4, work-runtime-ktx 2.10.0; Kotlin and
kotlinx-coroutines-android 1.9.0, kotlinx-serialization-json 1.7.3;
OkHttp 4.12.0 (Square); JourneyApps zxing-android-embedded 4.3.0 and ZXing
core. Their transitive dependencies are resolved by Gradle at CI time.

**Open gate, stated plainly:** there is no generated, complete transitive
inventory yet (Gradle and the Go cores' module trees), and a core's root
LICENSE does not by itself cover every transitive Go module. Before public
distribution, generate that inventory in CI (e.g. a Gradle licence report
plus `go list -m all` licence collection per core) and ship it; until then
this file must not be read as complete.

## Additional runtime components in 1.4

- [PattNG 2.4.7-P85](https://github.com/patterniha/PattNG/releases/tag/2.4.7-P85), [source](https://github.com/patterniha/PattNG/tree/b9929a9146960b278a434e299a8b2765c51d6685). The build extracts the PattNG Aether executable, Psiphon CLI, Lyrebird and signed public server data. The two release digests are in tools/patt.json. Each component remains under its upstream terms. Preserve corresponding sources and applicable notices when distributing binaries.
- [Concord](https://github.com/concord-net/concord/tree/fcd534e14290150415c52bff02509ad330499105) GPL-3.0-or-later, standalone process built by CI.
- [SnakeYAML Engine](https://bitbucket.org/snakeyaml/snakeyaml-engine) 2.9, Apache-2.0.

- [Bridge Android](https://github.com/m4hdisa/Bridge-Android/tree/570a78346270d5f6d95b7b211b2d3d8e685dac1f/native/free), GPL-3.0-or-later. The workflow builds native/free as a standalone program. See tools/android_public.sh and the notices in assets/licenses. The public services are independent of NightLineNG.

## Additional engines

Alan-RIP-Dpi VEC Engine by DrAlanK. Modified Android integration of
[DrAlanK (Alan-RIP-Dpi)](https://github.com/DrAlanK/Alan-RIP-Dpi-Android/tree/f4524b5b189c9fffe2b603174ac60b98dd11839a).
See [NOTICE](NOTICE) and [AGPLv3](licenses/Alan-AGPL-3.0.txt). The VEC sources and OOB library retain their terms.
GPLv3 and AGPLv3 section 13 apply to the combined work. Provide corresponding source with distributions.

[Arman VPN core v1.0.24](https://github.com/armanlife/arman-vpn-client/tree/v1.0.24)
runs as a separate process with a NightLineNG startup modification to locate the Android [Aether relay](https://github.com/arman-org/Aether/releases/tag/arman-v2.4.0-1). The build changes are in tools/extra_engines.sh. Licenses and notices are bundled in the APK.

## Design references

[Bridge for Android](https://github.com/m4hdisa/Bridge-Android/tree/570a78346270d5f6d95b7b211b2d3d8e685dac1f) informed the connection health and recovery controls.

FlClash v0.9.7 (d488ab6), WhiteDNS/WhiteVPN (bd73289), kos19191/warp-scout-src (ca34aa1) and joycecurcirt539-dot/Mirrly-TG-Proxy (d2103a0).

Hiddify App (12a2e0bd) informed the response time display.

Read for design only; no code copied into the product: 2dust/v2rayNG
(GPL-3.0, `57907cf354d9769200ed4717b4430d605abe0952`),
CluvexStudio/ZedSecure
(AGPL-3.0, `793d684596bb246901121d35a9e596e686637664`),
immaghzbad/AetherST (proprietary, `fcf57f7bee1e17b1e342cf5712e08c3587c84f7c`),
[shirokhorshid](https://github.com/shirokhorshid/shirokhorshid-android/tree/2c719306c2340938cbafcb3dc59c8e03173bcf8c) and MatsuriDayo/NekoBoxForAndroid (GPL-3.0).
The Psiphon Android library and the PattNG CLI are separate integration paths.
The preview build (except Concord, PattNG, usque 5.0.0 and Psiphon) reuses native components from the project's hash-checked
previous ARM packages. Rule updates are pinned in tools/rules.json. See tools/prepare_android.py for the inputs.


## Routing and interface additions

- Public-domain [Natural Earth](https://www.naturalearthdata.com/) 1:110m country geometry and label points, converted to a small dot atlas.
- Public Tor bootstrap data from [Orbot](https://github.com/guardianproject/orbot-android/blob/f7de56a76c579bafd2a38816f9b70c6a807f5512/app/src/main/assets/builtin-bridges.json). The catalog also checks the upstream default branch for updates.
- [InviZible Pro](https://github.com/gedsh/InviZible/tree/316652f03e7441dfe36ed211447e2ee5b557a15f) inspired the public/manual bridge selector and transport groups.
- NightLineNG modifies Bridge native/free at build time to filter provider-advertised ports and transports, via tools/public_options.py.

## Project links

[OnionHop](https://github.com/center2055/OnionHop) · [InviZible Pro](https://github.com/gedsh/InviZible) · [Orbot](https://github.com/guardianproject/orbot-android) · [Hiddify](https://github.com/hiddify/hiddify-app) · [v2rayNG](https://github.com/2dust/v2rayNG) · [Bridge Android](https://github.com/m4hdisa/Bridge-Android) · [شیر و خورشید](https://github.com/shirokhorshid/shirokhorshid-android) · [PattNG](https://github.com/patterniha/PattNG) · [Aether](https://github.com/QW-AI-Code/Aether) · [Psiphon](https://github.com/Psiphon-Labs/psiphon-tunnel-core) · [Concord](https://github.com/concord-net/concord) · [FlClash](https://github.com/concord-net/FlClash/releases/tag/v0.9.7) · [Arman VPN](https://github.com/armanlife/arman-vpn-client) · [ZedSecure](https://github.com/CluvexStudio/ZedSecure) · [WhiteVPN](https://github.com/WhiteDNS/WhiteVPN) · [WarpScout](https://github.com/kos19191/warp-scout-src) · [Mirrly](https://github.com/joycecurcirt539-dot/Mirrly-TG-Proxy)

GitHub mark via [Simple Icons](https://simpleicons.org/). GitHub is a trademark of GitHub, Inc.

### CDN and network identification

* [Shir o Khorshid tunnel core](https://github.com/shirokhorshid/psiphon-tunnel-core/blob/520f37c980df6909830ad541b42c305e648ed60d/psiphon/frontedMeekCDNScanBuiltIn.go) provides the bundled candidate data and grouping. The snapshot lists its upstream sources. Candidate membership does not imply current reachability.
* Network icons identify their respective operators. Irancell uses its public website icon. MCI and RighTel use site icons for mci.ir and rightel.ir retrieved via the Google favicon service. Trademarks remain with their owners.
