**English** · [فارسی](README.fa.md)**English** · [فارسی](README.fa.md)

<p align="center">
  <img src="readme-assets/banner-en.png" alt="NightLineNG" width="860">
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Version-1-25231F?style=flat" alt="Version 1">
  <img src="https://img.shields.io/badge/Android-7.0%2B-A58B60?style=flat" alt="Android 7.0+">
  <img src="https://img.shields.io/badge/Engines-Xray%20%C2%B7%20sing--box%20%C2%B7%20Mihomo%20%C2%B7%20Aether-77786B?style=flat" alt="Engines">
  <img src="https://img.shields.io/badge/Languages-English%20%C2%B7%20Persian-713D32?style=flat" alt="Languages">
  <img src="https://img.shields.io/badge/Licence-GPL--3.0-25231F?style=flat" alt="Licence GPL-3.0">
</p>

**NightLineNG** is a multi-core VPN client for Android and the companion app of the
[NightLine panel](https://github.com/youdidking/NightLine). It brings four engines,
on-device Cloudflare WARP/MASQUE, Aether/Psiphon/Tor profiles and the panel's own
installer into one bilingual app with a vintage-newspaper interface — plain wording,
no fake data: your server list stays empty until you add your own.

---

## Download

Get the APK from the [**Releases**](https://github.com/youdidking/NightLineNG/releases) page
(this repository is private, so downloads need repository access):

| File | For |
|---|---|
| `NightLineNG-1.0.0-armeabi-v7a.apk` | 32-bit devices — most older phones (e.g. Galaxy A10) |
| `NightLineNG-1.0.0-arm64-v8a.apk` | 64-bit devices |

New versions install over the previous one with the same signing key; your servers,
subscriptions and settings are kept (database upgrades are real migrations, never wipes).
Aether profiles additionally need Android 10 or newer; everything else runs on Android 7+.

---

## Features

### Engines

- **Xray-core, sing-box and Mihomo built in** — each engine runs in its own process, so a
  core failure cannot take the app or the other engines down with it.
- Connection lifecycle modelled on v2rayNG: the interface **asks the service for the true
  state**, and “Connected” is shown only after the local data path has answered.
- A v2rayNG-style VPN notification: live status and traffic rates in the shade, with
  **Stop** and **Restart** actions; tapping it opens the app.
- Sessions are rebuilt after a system restart and the services support Android's
  always-on VPN; changing a setting while connected restarts the session with the new value.

### WARP & MASQUE

- **WARP and MASQUE accounts are generated on the device** — keys are created locally and
  registered directly with Cloudflare; no third-party server ever holds them.
- MASQUE two ways: the **usque** sidecar chained through sing-box, or **Mihomo's native
  MASQUE** outbound.
- Full MASQUE settings: H3/H2 transport, official IPv4/IPv6, random-range and ZeroTrust
  endpoints, seven ports, the 29-entry SNI list, DNS presets, MTU and keepalive, 1–10 nodes
  per account.
- **AmneziaWG** parameters (Jc/Jmin/Jmax, S1/S2, H1–H4) for WireGuard/WARP profiles on Mihomo.
- Registration uses Cloudflare's current registration host, and when direct access is
  filtered it can run **through the active tunnel** instead.

### Aether & Psiphon

- **Aether profiles**: WARP over MASQUE or WireGuard, WARP-in-WARP, MASQUE-in-MASQUE and
  WireGuard-over-MASQUE, with endpoint scanning.
- **Psiphon** standalone or chained with WARP (WARP→Psiphon or Psiphon→WARP), including
  the CDN-fronted mode of the shirokhorshid build and its bundled, signature-verified
  server list.
- **Tor** standalone or composed into chains (TOR→WARP→PSIPHON). Tor pluggable-transport
  bridges are not bundled yet.

### Panel

- Subscriptions in every NightLine panel format — base64, raw, Xray, sing-box, Clash and
  JSON — with caching, full node extraction and dead-subscription detection.
- A **native in-app panel installer**: the whole installation (Cloudflare Workers or
  Pages) runs inside the app, and when it finishes the app offers to load the new panel's
  subscription for you.
- Panel tools that make real calls: client info (the Home dateline shows your connection's
  city and operator), a speed test on the active connection, private DoH and Press Pass.

### Privacy & routing

- **Iran routing rules** (Chocolate4U) bundled for all three engines, each in its native
  format.
- **Alan DPI-evasion methods** on the Xray engine — the fragment family and the localhost
  mutation bridge, selectable per server.
- Subscription URLs are stored encrypted, logs redact secrets, and account keys are
  generated on-device (see above).

---

## Engines

| Engine | Version | Role |
|---|---|---|
| Xray-core | 26.11.9 | Primary engine — panel nodes, Alan methods, Aether chain anchor |
| sing-box | 1.14.7 | WARP and MASQUE (via usque), modern protocols |
| Mihomo | 1.19.34 | Clash subscriptions, native MASQUE, AmneziaWG |
| Aether | 2.4.0 | WARP / Psiphon / Tor sidecar for Aether profiles |
| usque | bundled | MASQUE data plane for the sing-box path |

---

## Languages

Fully bilingual: **English** (LTR) and **Persian** (fully RTL, set in Vazirmatn).
The newspaper look lives in the design — fonts, rules and palette — while every label
stays plain and conventional in both languages.

---

## Licences

NightLineNG is distributed under **GPL-3.0** (see [`LICENSE`](LICENSE)). Bundled
components keep their own licences, including:

- **Aether** — AGPL-3.0 · source: [patterniha/Aether](https://github.com/patterniha/Aether)
- **Psiphon** (psiphon-tunnel-core, CluvexStudio `shirokhorshid` branch) — GPL-3.0
- **sing-box** — GPL-3.0-or-later · **Mihomo** — GPL-3.0 · **Xray-core** — MPL-2.0
- Fonts (Vazirmatn, Playfair Display, JetBrains Mono) — SIL Open Font License 1.1

The full list, with versions, pins and hashes, is in
[`THIRD_PARTY_NOTICES.md`](THIRD_PARTY_NOTICES.md).

---

## Credits

- **Alan-RIP-Dpi-Android** by [DrAlanK](https://github.com/DrAlanK/Alan-RIP-Dpi-Android) —
  the DPI-evasion methods (the fragment family and the localhost mutation bridge)
  integrated on the Xray engine.
- **UAC SNI Spoofer** by [Floxu1](https://github.com/Floxu1/UAC-SNI-Spoofer-Windows) —
  open work on SNI spoofing with Xray.
