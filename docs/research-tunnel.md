# Tunnel and log research — NightLineNG section 1 (2026-12-13)

Scope: the 1.0.0 device report (proxy-only Xray on 127.0.0.1:10808 showed
connected; tunnel mode crashed on connect; the log must be exact and must
not be lost), the whole tunnel path, and persistent logging. No device log
was available, so every cause below is proven or bounded from source, and
nothing here claims a phone test. Local compile/test was forbidden by the
user; GitHub Actions builds.

## The root cause that is certain

hev's `src/hev-jni.c` at the pinned SHA registers its natives in
`JNI_OnLoad` against `hev/htproxy/TProxyService` (PKGNAME/CLSNAME defaults;
our CI passes no `-DPKGNAME`) with signatures
`TProxyStartService (Ljava/lang/String;I)Z`, `TProxyStopService ()Z`,
`TProxyIsRunning ()Z`, `TProxyGetStats ()[J`. 1.0.0's
`network/vpn/src/main/java/hev/htproxy/TProxyService.java` declared start
and stop `void` and had no `TProxyIsRunning`. `RegisterNatives` therefore
cannot find the methods, `JNI_OnLoad` returns `JNI_ERR`, and
`System.loadLibrary("hev-socks5-tunnel")` fails on **every** hev tunnel
start. Proxy-only never touches the class, which is exactly the reported
split. Whether a given ART build turns that load failure into a process
abort or a throwable our old `runCatching` caught (after which the service
stopped itself over a TUN that had just been established) cannot be proven
without logcat; that the tunnel could never come up can. Fixed by declaring
the upstream four signatures, checking Start's boolean, and checking
`TProxyIsRunning()` after a moment (the config is parsed on hev's thread).

## Complete reference inventory

From `NightLineNG-Blueprint.md` (integrated source table),
`docs/IMPLEMENTATION_CHECKLIST.md` and `THIRD_PARTY_NOTICES.md`, plus
NekoBox, which this section was asked to read. "Read here" means direct
file reading at the stated commit in this section; the rest belong to other
sections and are listed so nothing is silently dropped.

| Reference | Commit | This section |
|---|---|---|
| 2dust/v2rayNG | `acffdd53f168905607303ba848f05f56648f1307` | read here |
| patterniha/PattNG | `d1af7d8f54b195a58f44ae74883759d5731b9f2d` | read here |
| MatsuriDayo/NekoBoxForAndroid | `5768494d8ae3c74a057bb6d46c0f8dc071b0d821` (HEAD when read; not in the Blueprint) | read here |
| heiher/hev-socks5-tunnel | `74a76b9eca60f34b72f333f8664d353a0c9adf20` | read here |
| xjasonlyu/tun2socks | `a28d36d0bc2f90e5c93dfb9b580354d28be9c8b1` | read here |
| XTLS/Xray-core | `ea4ba94dc7e678920fbd9ead8ce0b0194ff7a4e2` | read here (service/core path) |
| SagerNet/sing-box | `c56f922c48ebbc336ccc53acbc7ed8f1a71f24b3` | read here (service/core path) |
| amnezia-vpn/amneziawg-go | `1015ffbe5c7c17b1911521bdd9c8f63b8bfc5c11` | read here (TUN path) |
| amnezia-vpn/amneziawg-android | `ff15093bf3856fea0947923474870b86efb682f0` | read here (TUN path) |
| DrAlanK/Alan-RIP-Dpi-Android | `18bfc53ab80eb6d1596848912344d131f3b0de72` | other section; Blueprint: socket TCP bridge, no real TUN/IPv6, so no tunnel pattern taken |
| CluvexStudio/ZedSecure | `aa807789b97df992de10db51d4132ec2973dae6b` | other section (generators/tests) |
| QW-AI-Code/Aether | `e8f06f243df0e93a8ef0b8720eaf0a696898c558` | other section; here it is only a child-process core behind the same SOCKS contract. Its possible internal Psiphon component is `docs/research-psiphon.md`'s open gate, not solved here |
| immaghzbad/AetherST | `fcf57f7bee1e17b1e342cf5712e08c3587c84f7c` | deliberately not used: proprietary, binary-only engine |
| Diniboy1123/usque | `6aa03fc97d12848dce34eedbd187fb1077b5d1ea` | other section; Blueprint: `nativetun` unsupported on Android, so SOCKS behind our TUN only |
| Chocolate4U/Iran-v2ray-rules, Iran-sing-box-rules | `676695ea…`, `33fa2596…` | other section (routing data) |
| Psiphon-Labs/psiphon-tunnel-core + Android library | `3130abc71c690a93bbce1529940fd4824694c170` | removed: `docs/research-psiphon.md` — no public authorised path without a user config or others' embedded data. This section deleted its tunnel/log dependency and did no adapter work |
| shirokhorshid android + core fork | `2c719306…`, `520f37c9…` | deliberately not read or used here: no fork data, config, keys or CDN/fronting |
| guardianproject/tor-android | AAR 0.4.9.17, README `8a79302e…` | other section; here only the existing Tor/mapdns contract was preserved |
| youdidking/NightLine, JourneyApps/zxing, DB-IP, fonts | see notices | panel/QR/data/fonts, no tunnel surface |

## File by file: read / taken / deliberately not taken

### heiher/hev-socks5-tunnel `74a76b9e…`
Read: `src/hev-jni.c`, `android/hev/htproxy/TProxyService.java`,
`src/hev-main.c`, `src/hev-socks5-tunnel.c` (fd ownership),
`src/hev-config.c` (keys and `hev_config_reset` defaults),
`src/hev-config-const.h`, `conf/main.yml`, `src/misc/hev-logger.c`,
`Android.mk`, `Application.mk`.
Taken: the exact four JNI signatures; Start=true only means the worker
thread exists, so IsRunning is checked after 350 ms and in the watchdog;
an external fd is the caller's ("The fd belongs to the caller"), so the
service closes the ParcelFileDescriptor after Stop, never twice; Stop
quits and joins, so it runs off the main thread; upstream defaults for
stack/buffers/timeouts instead of our numbers (1.0.0's legacy
`read-write-timeout: 60000` also cut TCP to 60 s); `misc.log-file` so hev's
own warnings are imported into the one app log; mapdns keys verbatim for
Tor. Not taken: standalone executable/root mode, post-up scripts, offload
tuning, socket mark — no root, and the defaults are the tested path.

### 2dust/v2rayNG `acffdd53…` (hev submodule `75dbc1e9…`)
Read: `service/CoreVpnService.kt`, `service/TProxyService.kt`,
`service/CoreProxyOnlyService.kt`, `handler/NotificationManager.kt`
(foreground calls), `util/LogUtil.kt`, `enums/VpnInterfaceAddressConfig.kt`,
`AndroidManifest.xml` (services), `compile-hevtun.sh`.
Taken: the four boolean/long[] natives (theirs in `com.v2ray.ang.service`
because they build with `-DPKGNAME=com/v2ray/ang/service`; ours must stay
`hev.htproxy`); minimal hev YAML; TUN addresses 10.10.14.1/30 and
fc00::10:10:14:1/126 (their option 1, already ours); consent checked in
the service (`VpnService.prepare`); foreground notification first in
`onStartCommand`; sticky on success, not-sticky plus stopSelf on failed
setup; per-app self-exclusion; stop order bridge → core → interface;
proxy-only as a mode with no TUN and no consent.
Not taken: TUN-first order (their Xray is in-process via gomobile and can
be handed the fd; our core is a child process, so the listener is verified
before a TUN can blackhole the device); `specialUse` FGS (see NekoBox);
`:daemon` process split (our state, log and UI are one process by design;
a split would need IPC for state and logs); `establish()!!` with the
Builder outside the try (PattNG fixed exactly that); logcat-only logging;
root/iptables mode; HTTP proxy append and LAN sharing (not this section).

### patterniha/PattNG `d1af7d8f…` (hev submodule = our pin `74a76b9e…`)
Read: `service/CoreVpnService.kt` and `service/TProxyService.kt` in full
diff against v2rayNG, `contracts/Tun2SocksControl.kt` references,
manifest FGS lines.
Taken: hev start returns a boolean and a dead bridge ends the start
(`failTun2Socks`) instead of "connected over a tunnel nothing reads";
IsRunning looked at once at the end of start; the whole Builder inside the
guard, not only `establish()`; IPv6 establish failure falls back once to
IPv4 (`establishFallingBackToIpv4`); DNS servers Android refuses are
skipped, and an IPv6 DNS server is left out of an IPv4 tunnel because
`addDnsServer` allows the family and IPv6 would go around the VPN;
onDestroy tears down what would outlive the service.
Not taken: minSdk 29 assumptions (we are 24; `setMetered` stays guarded),
their Aether/Psiphon profile machinery (see the Psiphon decision), code
itself (GPL; patterns reimplemented).

### MatsuriDayo/NekoBoxForAndroid `5768494d…`
Read: `bg/VpnService.kt`, `bg/BaseService.kt` (start/stop/network),
`bg/ServiceNotification.kt`, `utils/DefaultNetworkListener.kt`,
`utils/CrashHandler.kt`, `ktx/Logs.kt`, `moe/matsuri/nb4a/NativeInterface.kt`
(protect), manifest services/permissions.
Taken: `systemExempted` FGS with `FOREGROUND_SERVICE_SYSTEM_EXEMPTED` and
the typed `startForeground` on API 34+, guarded so a refusal is reported
(theirs toasts; ours is the session error plus persistent log);
`establish()` null is a named failure, not a crash; a crash handler that
records thread and stack before the process dies; stop cancels the
connecting job first, then cleans up; revoke stops the runner.
Not taken: in-process sing-box (libbox) with the TUN fd and
`autoDetectInterfaceControl → protect(fd)`, and the
DefaultNetworkListener/`setUnderlyingNetworks` machinery — both exist
because their core is in-process and inside the tunnel's routing. Our
cores are child processes with our UID, and our package is outside the TUN
in every per-app mode, so they dial the default network directly before
and after a network change; a callback would be cosmetic state that can
itself go wrong. Also not taken: ProcessPhoenix rebirth after a crash
(we record and let the system kill us; the next start shows why), wake
lock, `:bg` process, settings dump in crash reports (secrets).

### xjasonlyu/tun2socks `a28d36d0…`
Read: `engine/engine.go`, `engine/key.go`, `engine/parse.go`,
`core/device/fdbased/{fd.go,fd_unix.go,open_linux.go}`.
Taken: `engine.Start() error` / `Stop() error`. 1.0.0 called
`StartOrFatal`, which is `log.Fatalf` — os.Exit — on any start error, and
the UI even warned the app could close. At the same SHA StartOrFatal is
three lines around Start, so the bridge now reports the error, recovers
panics, exposes isRunning/lastError, and stops a half-opened device on
failure. The fd device closes the fd it was given, so the bridge keeps
duplicating and Kotlin owns the original.
Not taken: restAPI, interface binding, TUN pre/post-up commands, multicast
— a VpnService fd needs none of them, and commands from a config are an
attack surface. Still optional, never default: no Android CI upstream.

### XTLS/Xray-core `ea4ba94d…` and SagerNet/sing-box `c56f922c…`
Read: Xray `main/main.go`, `main/run.go`; sing-box `cmd/sing-box/cmd_run.go`,
libbox inventory.
Taken/verified: `run -c <file>` is the real CLI for both; a config error
exits (Xray 23) instead of listening, so listener verification plus the
core's own logged lines and exit code are the honest start contract;
SIGTERM (Android `Process.destroy()`) is a clean shutdown for both
(`signal.Notify(..., SIGTERM)`), which is what stop and onDestroy rely on.
Not taken: Xray's own TUN inbound and sing-box libbox/TUN in-process —
one TUN and one bridge for every core is the architecture; per-core TUNs
would multiply exactly the surface that just broke. SIGHUP reload: our
sessions restart the core, they do not mutate a running config.

### amnezia-vpn/amneziawg-go `1015ffbe…` and amneziawg-android `ff15093b…`
Read: go `tun/tun_linux.go` (CreateUnmonitoredTUNFromFD),
`device/device.go` (Up/Close) locations against our bridge's cited
symbols; android `tunnel/.../backend/GoBackend.java` in full for the
Builder, turnOn, protect, stop and onDestroy.
Taken: consent check before the TUN; endpoint resolved before establish;
blocking TUN; `detachFd()` ownership transfer; protect(v4/v6) after
turnOn; split-tunnel `allowFamily` when there is no default route
(without it Android blocks unrouted families instead of letting them
bypass — 1.0.0 missed this); turnOff in onDestroy. Our bridge also
recovers panics now, with cleanup by ownership stage.
Not taken: UAPI unix socket (already refused in the bridge: it can read
keys back and its default directory is unwritable unrooted), their
service-as-future shape, excluded/included app lists from the .conf (our
per-app settings are the one contract), DNS search domains (not in our
profile model).

## Other 1.0.0 defects found in this surface, all fixed

1. Uncaught paths in a SupervisorJob launch (Android: process death):
   Builder calls outside any guard, hev config `writeText`, engine
   start/stop exceptions, `systemStartIntent()` and `startForeground` on
   the main thread, traffic sampler, watchdog restart. Now one guarded
   session job; expected refusals and unexpected throwables (with stack)
   both become the session error.
2. Races: async engine stop racing a new start; stop during connect;
   watchdog restarting a core while a stop cleaned up; a stale failure
   calling stopSelf over a newer start. Now a session mutex plus a
   generation per request; stops/new starts cancel connect, watchdog and
   sampler first.
3. Dead bridge read as connected (hev thread death, tun2socks flag);
   watchdog now ends the session. Core death restart stays bounded (5).
4. `StartOrFatal`/`StopOrFatal` could exit the app (above).
5. IPv6 DNS on an IPv4 tunnel leaked the family; IPv6 fallback only
   triggered on null, not on a Builder/establish throw; per-app problems
   were indistinguishable from establish failure.
6. Unknown operating mode / bridge / per-app mode silently became
   VPN/hev/OFF; out-of-range SOCKS port reached the cores; MTU was clamped
   silently. All refused or logged now.
7. Proxy-only was START_STICKY, so a sticky restart rebuilt it as a system
   start and refused it; VPN and proxy-only shared one CONNECTED with no
   mode anywhere. `sessionMode` plus mode in every stage line,
   notification and tile.
8. onDestroy cancelled the scope with core processes still running and an
   async stop that would never run. Synchronous best-effort teardown now.
9. Core config files (possibly an account secret) could survive a
   cancelled stop; stop is NonCancellable. Core exit codes were not logged.
10. AmneziaWG: no blocking TUN, no split-tunnel allowFamily, establish
    error swallowed to null, a linkage Error would leak the detached fd,
    Go panics killed the app.
11. Tile stop could throw on a background-start refusal; boot receiver and
    subscription worker could throw; SessionLauncher encoding could throw
    into a click handler.
12. `java.util.Base64` (API 26+) was in AmneziaWgUapi/ConfigCompiler, not
    this section's files; the engines section has since replaced it with a
    shared codec. No Base64 remains in this section's path.

## Persistent log contract

`LogBus` keeps `entries`/`log`/`clear`/`redact` and adds `init(context)`,
called early by the UI and by the VPN service, tile, boot receiver and
subscription worker themselves. App-private `filesDir/logs/nightline.log`
plus one rotated file, 1 MiB each, one escaped line per entry (full
timestamp, level, tag, message), read back on start, pre-init lines kept
and written out, redaction before memory and disk (URIs, URL tokens, JSON
and plain secrets, Authorization/Bearer, bare UUIDs) and again on read.
Each line is written and the file closed, so the stage line before a
native call survives a native crash. The uncaught-exception handler writes
thread and stack, then chains to the previous handler. Only explicit
`clear()` erases. Logging is guarded end to end and can degrade to memory,
never throw. Limits, stated plainly: a native SIGSEGV/SIGABRT or Go panic
below a recover cannot be caught from Kotlin — the staged session log is
the evidence; rotation discards the oldest file at the cap, which is a
size limit, not a silent clear.

## Migration warning (integration)

Deleting the Psiphon enums without a data migration breaks old installs:
`ignoreUnknownKeys` does not forgive an unknown enum value, so one stored
Psiphon profile can fail the whole `profiles.json` decode and quarantine
every profile. Before typed decode, drop profiles whose kind or
preferredEngine is Psiphon, clear a selected id and `chainProfileId`
references to them, and reject or count them in old backups. Details in
`docs/research-psiphon.md`. This section's files no longer reference the
enums, so they compile only together with that removal.

## CI checks this section could not add (build.yml is not its file)

- Assert the four signatures in `TProxyService.java` against
  `src/hev-jni.c` at the pinned SHA; the 1.0.0 defect was invisible to a
  build that only checked the .so exists.
- The tun2socks step greps `func StartOrFatal`/`StopOrFatal`; upstream
  still has them, so it passes, but the bridge contract is now
  `func Start() error` / `func Stop() error` and the grep should say so.
- Negative assert for the removed in-process core in the APK, per
  `docs/research-psiphon.md`, without printing embedded strings.

## Second device report (2026-12-13, later): still crashing, ping inaccurate

No device log again, so nothing below claims a phone test. References were
re-read file by file at: v2rayNG `acffdd53f168905607303ba848f05f56648f1307`,
PattNG `05a6a85d1ad14e1c3d00dfa9c40d15847076b471` (newer than the first pass),
NekoBox `5768494d8ae3c74a057bb6d46c0f8dc071b0d821`, hev
`74a76b9eca60f34b72f333f8664d353a0c9adf20`, tun2socks
`a28d36d0bc2f90e5c93dfb9b580354d28be9c8b1`, plus the two places the first
pass could not see into: 2dust/AndroidLibXrayLite
`2588aa7d8eb8879a05ba98f263d13faf4facdaf1` (`libv2ray_utils.go`) and
matsuridayo/libneko `1c47a3af71990a7b2192e03292b4d246c308ef0b`
(`speedtest/`). Patterns reimplemented; no code, binary or embedded data
copied, and no Psiphon anything.

### Crash paths found in our code, with the evidence

1. **Foreground-service type (API 34/35), the strongest candidate.**
   Android's FGS type table allows `systemExempted` for, among others,
   "VPN apps (configured using Settings > Network & Internet > VPN)"; the
   `ServiceInfo` source says "**Active** VPN apps". Before the first VPN
   consent, in proxy-only mode, or after consent moved to another VPN,
   `startForeground(systemExempted)` throws
   `ForegroundServiceTypeNotAllowedException`. We caught it and called
   `stopSelf()`, but the caller used `startForegroundService`, and on
   API 31+ an unfulfilled foreground contract ends in
   `ForegroundServiceDidNotStartInTimeException` — a process crash seconds
   after the tap. NekoBox (`bg/ServiceNotification.kt`, manifest
   `systemExempted`, target 35) only ever starts a consented VPN;
   v2rayNG/PattNG, which also have proxy-only, declare `specialUse` with
   `FOREGROUND_SERVICE_SPECIAL_USE` in both manifests. Fix in code: try
   `specialUse` first, `systemExempted` second, log which won; a stop also
   fulfils the contract first (v2rayNG `NotificationManager.ensureForeground()`
   runs first in `onStartCommand` for exactly this). **The manifest must
   follow** (not this section's file): both permissions,
   `foregroundServiceType="specialUse|systemExempted"` and the
   `android.app.PROPERTY_SPECIAL_USE_FGS_SUBTYPE` property.
2. **`START_STICKY` returned before setup was known to work.** Our setup is
   asynchronous; PattNG/v2rayNG `CoreVpnService.onStartCommand` set up
   synchronously, sticky only on success, `START_NOT_STICKY` + `stopSelf()`
   on failure "to avoid infinite restart loops"; NekoBox `BaseService` is
   `START_NOT_STICKY` outright. A native crash mid-start under sticky is
   restarted into the same crash, and a sticky restart carries no extras,
   so it rebuilt the currently selected profile. Now never sticky;
   always-on is restarted by the VPN framework itself.
3. **Unguarded starts in click handlers.** `MainActivity` called
   `VpnService.prepare`, the consent launcher and `startForegroundService`
   bare, in the click and in the activity result; a background/OEM refusal
   was an uncaught crash. Tile `onClick` (store, `openApp`), the
   subscription worker/scheduler and the system-start rebuild had the same
   shape. All are session errors or log lines now. `POST_NOTIFICATIONS`
   was also never requested, so on API 33+ the foreground notification and
   its Stop action were silently hidden.
4. **`TransactionTooLargeException` by construction.** The whole profile,
   options and chain profile travelled in Intent extras; Binder caps a
   transaction near 1 MiB process-wide, so a large raw JSON config crashed
   the caller before the service ran. Requests over 128 KiB now go through
   an app-private file the service reads once and deletes (path validated
   inside `filesDir/session-requests`, stale files pruned).
5. **onDestroy racing a native start.** Teardown on the main thread closed
   the TUN while a session job could be between `establish()` and
   `TProxyStartService`/tun2socks/AmneziaWG `turnOn`, handing native code a
   closed and possibly reused fd. A `destroyed` flag plus one gate around
   every native start and the teardown closes that window; a detached
   AmneziaWG fd is closed if destroyed wins.
6. **Watchdog and smart check could crash the process they supervise.** An
   uncaught throwable in the watchdog's `SupervisorJob` launch, or anything
   non-cancellation escaping `SmartConnectCoordinator.runBoundedCheck` into
   a UI `launch`, was a process crash. Both are bounded and logged/failed.
7. `Service.onCreate` and notification building were bare; both degrade to
   a log line / plain notification now, and the Stop action has a real icon.

Checked and not changed, with the reason: hev JNI signatures and fd
ownership (re-read `src/hev-jni.c`: start/stop/isRunning/stats, external fd
is the caller's, stop joins; our YAML matches v2rayNG/PattNG
`TProxyService.kt` plus upstream `misc.log-file`), tun2socks
`engine.Start()/Stop() error` bridge, per-app self-exclusion, IPv6 fallback,
protect() (our cores are child processes outside the TUN; AmneziaWG sockets
are protected), revoke, boot consent check. Remaining native risk, stated
plainly: a SIGSEGV in hev/gVisor/AmneziaWG or a Go runtime clash when both
c-shared Go libraries (awg and tun2socks) are loaded in one process cannot
be caught from Kotlin. What changed is the witness: `LogBus` now records
API 30+ `ApplicationExitInfo` (native crash, ANR, low memory, initialisation
failure, with status and description) into the persistent log on the next
start, once per exit, so the next report can name the killer instead of
guessing.

### Ping: what the references actually do, and why ours was multiples higher

- v2rayNG/PattNG real delay, `AndroidLibXrayLite/libv2ray_utils.go`
  `measureInstDelay`: one `http.Transport`, keep-alives **on**, **two** GETs
  of the delay URL (`https://www.gstatic.com/generate_204` default,
  `AppConfig.kt`) inside one 12 s context, 200 or 204 accepted, the
  **minimum** returned. The second GET reuses the TLS connection.
  Batch (`service/RealPingWorkerService.kt`): a 1 s TCP gate for simple TCP
  profiles, concurrency setting default 16, TCPing at twice the threads,
  native cancellation by batch id because a cancelled coroutine does not
  reach a blocking native call.
- NekoBox: `bg/proto/UrlTest.kt` (5 s, default `http://cp.cloudflare.com/`)
  into `libcore/box.go` `UrlTest` into libneko `speedtest.UrlTest`,
  standard RTT: two GETs, keep-alives on, timed from headers written to
  first response byte. Also warm. `TcpPing` is one `net.DialTimeout`,
  DNS inside the number.
- TCP ping in v2rayNG/PattNG (`handler/SpeedtestManager.kt`
  `socketConnectTime`): one connect, unresolved host, so DNS is inside the
  number, wall clock.

Ours sent **one** `Connection: close` request and reported it: SOCKS, the
fresh test core's first dial to its server, the server's DNS, a full TLS
handshake to Google, then the 204 — several round trips plus a cold core.
The earlier OkHttp version also resolved the test host locally first, which
is the roughly-three-second number: a slow or poisoned local resolver, not
the node. And `measureColdWarmRealDelay` opened a fresh connection for its
"warm" request, so both numbers were cold.

Now (`NodeAnalyzer.measureRealHttp204Detailed`): domain-name SOCKS CONNECT
(resolved inside the tunnel), TLS with SNI and hostname verification, two
204 requests on one keep-alive connection with headers and body fully
consumed (204/304, Content-Length, chunked), cold and warm kept apart, the
minimum stored, exact 204 only (a captive portal's 200 is not a working
node), one overall deadline (10 s default), a named error stage
(`socks connect refused (code 5)`, `tls: ...`, `http 403`, `timeout`)
instead of a bare -1, and cancellation closes the socket. TCP ping keeps
DNS outside the number (the blueprint correction, so it can read lower than
v2rayNG's on a slow resolver) but DNS now has a 3 s deadline that actually
returns, batch results are reported outside the probe permit so the caller's
disk write cannot skew the next measurement, and the detailed probe no
longer spends up to eight timeouts on one number. No constant or invented
number anywhere; a failure is -1 with a stage.

Not this section's files, needed for the numbers to match the references in
practice: the test core is a fresh child process per node (manager), so the
cold request still pays its first dial — the warm number is the comparable
one; `testProfiles` concurrency 3 and its under-3 s retry are the manager's;
each ping result rewrites the whole profiles file (store), which is the
batch's real bottleneck on a big subscription; GOOS=linux cores and their
DNS are the CI/manager sections' open gate.

## Ping and the connected exit, exactly v2rayNG's method (2026-12-13, later)

The user asked for ping and for recognising the connected IP and country
"from v2rayNG, exactly that, mounted here". This supersedes the two
deliberate deviations in the section above (exact-204-only at 10 s, and TCP
with DNS outside the number). References, read file by file and not run:
2dust/v2rayNG `acffdd53f168905607303ba848f05f56648f1307` (GPL-3.0) —
`handler/SpeedtestManager.kt`, `service/RealPingWorkerService.kt`,
`service/CoreTestService.kt`, `core/CoreServiceManager.kt`
(`measureV2rayDelay`), `core/CoreNativeManager.kt`,
`core/CoreConfigManager.kt` (`getV2rayConfig4Speedtest`),
`handler/SettingsManager.kt`, `AppConfig.kt`, `util/HttpUtil.kt`,
`dto/{IPAPIInfo,ConnectionTestResult,RealPingResult,RealPingEvent}.kt`,
`vm/MainViewModel.kt` (batch, current-server test, status format),
`extension/_Ext.kt`, `enums/EConfigType.kt`, the settings forms and
`handler/AngConfigManager.kt` (sort) — and 2dust/AndroidLibXrayLite
`2588aa7d8eb8879a05ba98f263d13faf4facdaf1` (LGPL-3.0),
`libv2ray_utils.go` in full plus the probe context in `libv2ray_main.go`.
NightLineNG is GPL-3.0-or-later; the methods are reimplemented in this
app's own code, no upstream code or data copied, and this section is the
attribution. No local compile or test was run (the user's rule); CI builds.

### What upstream actually does

- **TCPing** (`SpeedtestManager.socketConnectTime`, callers pass 1000 ms):
  one `Socket.connect(InetSocketAddress(host, port), 1000)` timed from
  before the address is built, so resolution is inside the number, wall
  clock, -1 on any failure, 0 possible. Eligibility
  (`RealPingWorkerService.startTcping`): not complex (custom, custom
  outbound, policy group, proxy chain), not Hysteria2 or WireGuard, ALPN
  not entirely h3, plain server and port. It forgets its own MASQUE and
  Hysteria v1.
- **Real delay** (`libv2ray_utils.go measureInstDelay`): one
  `http.Transport`, keep-alives on, 6 s TLS handshake timeout, dialling
  through the core, one 12 s context, **two** GETs whatever the first did
  (an error or bad status is remembered, the second still runs), **200 or
  204**, Go's default redirect following, body read to the end inside the
  timing, the **minimum** of what succeeded. A custom `DialContext`
  without `ForceAttemptHTTP2` means HTTP/1.1. Empty URL becomes
  `https://www.google.com/generate_204`; the setting defaults to
  `https://www.gstatic.com/generate_204`. The running core's probe is
  cancelled by stopping the core (`cancelProbes`); a batch profile is an
  in-process instance with inbounds stripped and only
  proxyman/dispatcher/log apps kept, started inside the same 12 s, and its
  native call is *not* reached by cancelling the coroutine.
- **Batch** (`RealPingWorkerService`, `CoreTestService`, `MainViewModel`):
  concurrency setting default 16 (clamped 1..128), TCPing on twice the
  threads, a 1 s TCP gate before a simple profile's real ping (ALPN
  *starting* with h3 skips the gate — upstream's inconsistency with
  TCPing), custom configs serialised globally, old delays cleared first,
  each result stored and reported as it lands with a progress count, UI
  flushes every 500 ms, optional auto-sort (delay ascending, non-positive
  last) and auto-remove-invalid afterwards, foreground service with a
  cancel action.
- **Connected IP and country** (`CoreServiceManager.measureV2rayDelay` +
  `SpeedtestManager.getRemoteIPInfo`): only from the user's connection
  test. Delay against the configured URL; on -1, once against
  `https://www.google.com/generate_204`; the delay is shown first; only if
  it succeeded, one GET of the IP API URL — a user setting, default
  **`https://api.ip.sb/geoip`** — through the running proxy (Xray's HTTP
  inbound, OkHttp, 5 s connect and read timeouts, `Connection: close`,
  redirects followed), JSON read as `ip`/`clientIp`/`ip_addr`/`query` and
  `country_code`/`country`/`countryCode`/`location.country_code`, shown as
  `(CC) address` under the delay. No caching, no node-name guessing, and
  no IP at all in a batch test.

### What is implemented here, and the remaining differences

`NodeAnalyzer` now carries upstream's constants and methods: one-connect
TCPing with DNS inside and upstream eligibility (plus our UDP/serverless
kinds), batch TCPing at 32 with per-result and progress callbacks,
`passesTcpGateForRealPing`, two-attempt 12 s real delay accepting 200/204
with redirects, 6 s TLS handshake, minimum stored and both attempts kept,
and `testActiveConnection` — primary, fallback, delay callback first, then
one IP-service GET through the tunnel only on success. Cancellation closes
the socket in flight in every one of them. The old ipwho.is lookup, its
day-long cache keyed by SOCKS port (a new node inherited the last node's
country) and the unused online server-country lookup are gone.

Differences that remain, none of them silent:

1. **Transport.** Upstream dials in-process (`core.Dial`) and asks the IP
   service through an HTTP inbound; here every core is a child process
   behind one SOCKS5 listener, so the same HTTP/1.1 requests are made by
   hand over SOCKS5 with the domain name in the CONNECT. The first attempt
   pays a loopback SOCKS handshake; the warm attempt does not. Core
   startup is the manager's and is outside the 12 s, where upstream's
   in-process instance starts inside it.
2. **Country source.** The exit address is looked up in the offline DB-IP
   Lite table first (`OfflineCountry.lookupIp`), and the country from the
   same IP-service response is only the fallback; `countrySource` says
   which. Same request, same address, no extra service — but a Lite
   database and ip.sb can disagree on a recently moved range, and then
   this app shows DB-IP's answer where v2rayNG shows ip.sb's.
3. **Guards upstream lacks.** The returned address must be an IP literal
   (a hostname would be resolved locally), an HTTPS-to-HTTP redirect is
   refused, no gzip is offered, a body over 1 MiB is not drained, the IP
   request has one 5 s deadline instead of 5 s per phase, the clock is
   monotonic, and a sub-millisecond result reads 1 because stored results
   here treat non-positive as failure.
4. **Not this section's files.** The real-ping batch is still the engine
   manager's: concurrency 3, an under-3 s failure retried once (upstream
   retries nothing — its two attempts are inside the measurement), no TCP
   gate, no clearing of old delays, no progress count, and each result
   rewrites the profiles file. `passesTcpGateForRealPing` and
   `REAL_PING_CONCURRENCY` are ready for it, but 16 concurrent child cores
   are not 16 in-process instances and that number needs a device, not a
   copy. The UI still passes TCPing concurrency 8, calls the legacy
   `lookupExitCountryCode` from its opt-in, and has no IP API URL setting;
   the contract below is what it should call. AmneziaWG has no SOCKS port,
   so it has no connection test here at all.

### Privacy, plainly

`api.ip.sb` learns the tunnel's exit address, the time, and a
`User-Agent: NightLineNG` — that is the question a connection test asks,
and v2rayNG asks the same service the same way. No profile, server,
identifier or local address is sent, the request is made inside the tunnel
with the domain resolved there, it happens only when a test the user
started (or explicitly enabled) has already succeeded, and no other
service is contacted for the country. The delay URLs likewise see the exit
address, upstream and here. TCPing connects to the user's own profile
servers from the real network, DNS included, which is what TCPing is.

### UI contract

Home, on the explicit ping tap (and only there, or under the existing
online-country opt-in with `fetchExitIp` as the gate):
`NodeAnalyzer.testActiveConnection(socksPort, delayUrl, ipApiUrl = IP_API_URL, fetchExitIp, offlineCountry = { OfflineCountry.lookupIp(context, it) }, onDelay = { … })`
returning `ConnectionTestResult(delayMs, coldMs, warmMs, error,
usedFallbackUrl, exitIp, exitCountryCode, countrySource, ipError)`.
States: testing; `onDelay` with `delayMs > 0` and no IP yet; final with
`(CC) IP`; `delayMs <= 0` plus `error` (a stage, never a number);
`delayMs > 0` plus `ipError` (tunnel works, IP unknown — not a failure);
cancelled throws and must land nothing. Clear the result on every new
session or node, and never show the stored server country as the exit.
Nodes: TCPing `measureTcpPings(visible, onProgress, onResult)` at its
default concurrency, -1 for ineligible as upstream stores it; real batch
`measureRealHttp204Delay(port, url)` per core, minimum only, no IP.
