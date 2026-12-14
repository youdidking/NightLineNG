package com.nightline.ng.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.nightline.ng.core.design.components.NLIcons
import com.nightline.ng.core.design.components.NLCard
import com.nightline.ng.core.design.components.formatBytes
import com.nightline.ng.core.design.components.formatSpeed
import com.nightline.ng.core.design.theme.AppThemeStyle
import com.nightline.ng.core.design.theme.MonoSmallStyle
import com.nightline.ng.core.design.theme.MonoStyle
import com.nightline.ng.core.design.theme.NL
import com.nightline.ng.data.model.AppSettings
import com.nightline.ng.data.model.RoutingPreset
import com.nightline.ng.data.network.NodeAnalyzer
import com.nightline.ng.data.store.NightLineStore
import com.nightline.ng.engines.api.ConnectionState
import com.nightline.ng.engines.manager.MultiCoreEngineManager
import com.nightline.ng.engines.manager.RuleDataUpdater
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/**
 * Settings is a short index of pages, grouped the way v2rayNG, NekoBox and
 * Aether group theirs: connection, engines, app. A row is a name and its
 * current value; every real control is open on its own page, nothing is
 * hidden behind an "advanced" fold and no page explains itself.
 */
internal enum class SettingsPage {
    ROOT, CONNECTION, CORE, ROUTING, PER_APP, AUTOMATION,
    WIREGUARD, TOR_AETHER, SCANNER, PANEL_INSTALLER,
    APPEARANCE, LOGS, ENGINES, BACKUP, ABOUT
}

@Composable
fun SettingsScreen(
    store: NightLineStore,
    settings: AppSettings,
    connectionState: ConnectionState,
    engineManager: MultiCoreEngineManager
) {
    val isFa = settings.isPersian
    var page by remember { mutableStateOf(SettingsPage.ROOT) }

    fun title(target: SettingsPage): String = when (target) {
        SettingsPage.ROOT -> L(isFa, "تنظیمات", "Settings")
        SettingsPage.CONNECTION -> L(isFa, "اتصال", "Connection")
        SettingsPage.CORE -> L(isFa, "هسته", "Core")
        SettingsPage.ROUTING -> L(isFa, "مسیریابی", "Routing")
        SettingsPage.PER_APP -> L(isFa, "برنامه‌ها", "Per-app")
        SettingsPage.AUTOMATION -> L(isFa, "تست و خودکار", "Tests and automation")
        SettingsPage.WIREGUARD -> "WireGuard"
        SettingsPage.TOR_AETHER -> "Tor / Aether"
        SettingsPage.SCANNER -> L(isFa, "اندپوینت‌ها", "Endpoints")
        SettingsPage.PANEL_INSTALLER -> L(isFa, "پنل NightLine", "NightLine panel")
        SettingsPage.APPEARANCE -> L(isFa, "ظاهر و زبان", "Appearance")
        SettingsPage.LOGS -> L(isFa, "لاگ", "Logs")
        SettingsPage.ENGINES -> L(isFa, "نسخهٔ هسته‌ها", "Core versions")
        SettingsPage.BACKUP -> L(isFa, "بکاپ", "Backup")
        SettingsPage.ABOUT -> L(isFa, "درباره", "About")
    }

    BackHandler(enabled = page != SettingsPage.ROOT) { page = SettingsPage.ROOT }

    Column(
        modifier = Modifier.fillMaxSize().padding(NL.pagePadding),
        verticalArrangement = Arrangement.spacedBy(NL.space12)
    ) {
        if (page == SettingsPage.ROOT) {
            PageHeader(title(page))
        } else {
            Row(
                modifier = Modifier.fillMaxWidth().heightIn(min = NL.touch),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = { page = SettingsPage.ROOT }) {
                    Icon(
                        NLIcons.Back,
                        contentDescription = L(isFa, "بازگشت", "Back")
                    )
                }
                Text(
                    title(page),
                    style = MaterialTheme.typography.headlineSmall,
                    maxLines = 1,
                    softWrap = false,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }

        // One quiet page transition; reduced motion gets none. The app
        // picker and the log own their LazyColumn.
        AnimatedContent(
            targetState = page,
            modifier = Modifier.weight(1f),
            transitionSpec = {
                if (settings.reducedMotion) {
                    EnterTransition.None togetherWith ExitTransition.None
                } else {
                    (fadeIn(tween(NL.animPage)) +
                        slideInHorizontally(tween(NL.animPage)) { it / 24 }) togetherWith
                        fadeOut(tween(NL.animFast * 2))
                }
            },
            label = "settingsPage"
        ) { shown ->
        when (shown) {
            SettingsPage.PER_APP -> PerAppPicker(store, settings, Modifier.fillMaxSize())
            SettingsPage.LOGS -> LogScreen(settings, connectionState, Modifier.fillMaxSize())
            else -> Column(
                modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(NL.space12)
            ) {
                when (shown) {
                    SettingsPage.ROOT -> SettingsIndex(settings, ::title) { page = it }
                    SettingsPage.CONNECTION -> ConnectionSettings(store, settings)
                    SettingsPage.CORE -> CoreSettings(store, settings)
                    SettingsPage.ROUTING -> RoutingSettings(store, settings)
                    SettingsPage.AUTOMATION -> AutomationSettings(store, settings, connectionState)
                    SettingsPage.APPEARANCE -> AppearanceSettings(store, settings)
                    SettingsPage.WIREGUARD -> WireGuardSettings(store, settings)
                    SettingsPage.TOR_AETHER -> TorAetherSettings(store, settings)
                    SettingsPage.PANEL_INSTALLER -> PanelInstallerSettings(store, settings)
                    SettingsPage.SCANNER -> EndpointSettings(store, settings, engineManager)
                    SettingsPage.ENGINES -> EngineSettings(settings, engineManager)
                    SettingsPage.BACKUP -> BackupSettings(store, settings, connectionState)
                    SettingsPage.ABOUT -> AboutSettings(settings)
                    SettingsPage.PER_APP, SettingsPage.LOGS -> Unit
                }
                Spacer(modifier = Modifier.height(NL.space16))
            }
        }
        }
    }
}

@Composable
private fun SettingsIndex(
    settings: AppSettings,
    title: (SettingsPage) -> String,
    open: (SettingsPage) -> Unit
) {
    val isFa = settings.isPersian
    val apps = settings.perAppPackages.split(Regex("[\\n\\r,;]+")).count { it.isNotBlank() }
    val groups = listOf(
        L(isFa, "اتصال", "Connection") to listOf(
            SettingsPage.CONNECTION to
                "${if (settings.operatingMode == "PROXY_ONLY") L(isFa, "پروکسی", "Proxy") else "VPN"}" +
                " · 127.0.0.1:${settings.socksPort} · MTU ${settings.mtu}",
            SettingsPage.CORE to listOfNotNull(
                "Fragment".takeIf { settings.enableFragment },
                "Noise".takeIf { settings.enableNoise },
                "Mux".takeIf { settings.enableMux },
                settings.logLevel
            ).joinToString(" · "),
            SettingsPage.ROUTING to
                if (isFa) settings.routingPreset.labelFa else settings.routingPreset.labelEn,
            SettingsPage.PER_APP to when (settings.perAppMode) {
                "ALLOW" -> L(isFa, "فقط $apps اپ", "Only $apps apps")
                "DENY" -> L(isFa, "همه جز $apps اپ", "All but $apps apps")
                else -> L(isFa, "همه", "All apps")
            },
            SettingsPage.AUTOMATION to null
        ),
        L(isFa, "موتورها", "Engines") to listOf(
            SettingsPage.WIREGUARD to null,
            SettingsPage.TOR_AETHER to null,
            SettingsPage.SCANNER to null,
            SettingsPage.PANEL_INSTALLER to null
        ),
        L(isFa, "برنامه", "App") to listOf(
            SettingsPage.APPEARANCE to
                (AppThemeStyle.entries.find { it.name == settings.themeName }
                    ?.let { if (isFa) it.titleFa else it.titleEn } ?: settings.themeName) +
                " · " + if (isFa) "فارسی" else "English",
            SettingsPage.LOGS to null,
            SettingsPage.ENGINES to null,
            SettingsPage.BACKUP to null,
            SettingsPage.ABOUT to null
        )
    )
    groups.forEach { (label, rows) ->
        SectionLabel(label)
        NLCard {
            rows.forEachIndexed { index, (target, value) ->
                if (index > 0) HorizontalDivider()
                NavRow(
                    title(target), value,
                    icon = when (target) {
                        SettingsPage.CONNECTION -> NLIcons.Power
                        SettingsPage.CORE -> NLIcons.Core
                        SettingsPage.ROUTING -> NLIcons.Route
                        SettingsPage.PER_APP -> NLIcons.Apps
                        SettingsPage.AUTOMATION -> NLIcons.Gauge
                        SettingsPage.WIREGUARD -> NLIcons.Key
                        SettingsPage.TOR_AETHER -> NLIcons.Tunnel
                        SettingsPage.SCANNER -> NLIcons.Target
                        SettingsPage.PANEL_INSTALLER -> NLIcons.Panel
                        SettingsPage.APPEARANCE -> NLIcons.Home
                        SettingsPage.LOGS -> NLIcons.Log
                        SettingsPage.ENGINES -> NLIcons.Nodes
                        SettingsPage.BACKUP -> NLIcons.Backup
                        else -> NLIcons.Info
                    }
                ) { open(target) }
            }
        }
    }
}

@Composable
private fun ConnectionSettings(store: NightLineStore, settings: AppSettings) {
    val isFa = settings.isPersian
    val scope = rememberCoroutineScope()
    var dohInput by remember { mutableStateOf(settings.customDns) }
    var dohResult by remember { mutableStateOf<String?>(null) }
    var dohBusy by remember { mutableStateOf(false) }

    NLCard(title = L(isFa, "حالت", "Mode")) {
        ChoiceChips(
            options = listOf(
                "VPN" to "VPN",
                "PROXY_ONLY" to L(isFa, "پروکسی", "Proxy")
            ),
            selected = if (settings.operatingMode == "PROXY_ONLY") "PROXY_ONLY" else "VPN",
            onSelected = { mode -> store.updateSettings { it.copy(operatingMode = mode) } }
        )
        Spacer(modifier = Modifier.height(NL.space8))
        SavedIntField(
            fieldKey = "socksPort",
            label = "SOCKS5",
            initial = settings.socksPort,
            range = 1024..65534,
            isFa = isFa,
            onSave = { value -> store.updateSettings { it.copy(socksPort = value) } }
        )
        Text(
            "HTTP · 127.0.0.1:${settings.socksPort + 1}",
            style = MonoSmallStyle,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }

    NLCard(title = "TUN") {
        ChoiceChips(
            options = listOf("HEV" to "hev", "TUN2SOCKS" to "tun2socks"),
            selected = if (settings.tunBridge == "TUN2SOCKS") "TUN2SOCKS" else "HEV",
            onSelected = { value -> store.updateSettings { it.copy(tunBridge = value) } }
        )
        Spacer(modifier = Modifier.height(NL.space8))
        SavedIntField(
            fieldKey = "mtu",
            label = "MTU",
            initial = settings.mtu.coerceIn(576, 1500),
            range = 576..1500,
            isFa = isFa,
            onSave = { value -> store.updateSettings { it.copy(mtu = value) } }
        )
        SettingSwitch(
            title = "IPv6",
            checked = settings.enableIpv6,
            onCheckedChange = { value -> store.updateSettings { it.copy(enableIpv6 = value) } }
        )
        if (settings.enableIpv6) {
            SettingSwitch(
                title = L(isFa, "ترجیح IPv6", "Prefer IPv6"),
                checked = settings.preferIpv6,
                onCheckedChange = { value ->
                    store.updateSettings { it.copy(preferIpv6 = value) }
                }
            )
        }
    }

    NLCard(title = "DNS") {
        SavedTextField(
            fieldKey = "customDns",
            label = "DoH",
            initial = settings.customDns,
            isFa = isFa,
            validate = { value ->
                if (value.startsWith("https://") && isHttpUrl(value)) null
                else L(isFa, "نشانی HTTPS نیست.", "Not an HTTPS address.")
            },
            onSave = { value -> store.updateSettings { it.copy(customDns = value) } }
        )
        Spacer(modifier = Modifier.height(NL.space8))
        SavedTextField(
            fieldKey = "dnsServer",
            label = L(isFa, "DNS تونل", "Tunnel DNS"),
            initial = settings.dnsServer,
            isFa = isFa,
            validate = { value ->
                if (value.isNotBlank() && !value.contains(' ') && !value.contains('/')) null
                else L(isFa, "فقط یک IP.", "One IP only.")
            },
            onSave = { value -> store.updateSettings { it.copy(dnsServer = value) } }
        )
        Spacer(modifier = Modifier.height(NL.space8))
        SavedTextField(
            fieldKey = "secondaryDnsUrl",
            label = L(isFa, "DoH دوم · Xray", "Second DoH · Xray"),
            initial = settings.secondaryDnsUrl,
            isFa = isFa,
            validate = { value ->
                if (value.isEmpty() ||
                    (value.length <= 300 && value.startsWith("https://") && isHttpUrl(value))
                ) null else L(isFa, "خالی یا نشانی HTTPS.", "Blank or an HTTPS address.")
            },
            onSave = { value -> store.updateSettings { it.copy(secondaryDnsUrl = value) } }
        )
        SettingSwitch(
            title = L(isFa, "بدون کش DNS · Xray", "Disable DNS cache · Xray"),
            checked = settings.dnsDisableCache,
            onCheckedChange = { value ->
                store.updateSettings { it.copy(dnsDisableCache = value) }
            }
        )
        Spacer(modifier = Modifier.height(NL.space12))
        OutlinedTextField(
            value = dohInput,
            onValueChange = { dohInput = it },
            label = { Text(L(isFa, "چک DoH", "DoH check")) },
            textStyle = MonoStyle,
            minLines = 2,
            maxLines = 6,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(NL.space8))
        OutlinedButton(
            enabled = !dohBusy,
            onClick = {
                dohBusy = true
                scope.launch {
                    val urls = dohInput.lines().map { it.trim() }.filter { it.isNotEmpty() }
                    val results = NodeAnalyzer.checkUserDohEndpoints(urls)
                    dohResult = if (results.isEmpty()) {
                        L(isFa, "نشانی HTTPS معتبری نیست.", "No valid HTTPS address.")
                    } else {
                        results.joinToString("\n") { result ->
                            "${if (result.ok) "OK ${result.ms} ms" else "FAIL"} · ${result.url}"
                        }
                    }
                    dohBusy = false
                }
            },
            modifier = Modifier.heightIn(min = NL.touch)
        ) { Text(if (dohBusy) L(isFa, "در حال چک…", "Checking…") else L(isFa, "چک", "Check")) }
        if (dohResult != null) {
            Spacer(modifier = Modifier.height(NL.space8))
            Text(dohResult!!, style = MonoSmallStyle)
        }
    }

    SystemSettings(store, settings)
}

@Composable
private fun RangeField(
    key: String,
    label: String,
    initial: String,
    isFa: Boolean,
    onSave: (String) -> Unit
) {
    SavedTextField(
        fieldKey = key,
        label = label,
        initial = initial,
        isFa = isFa,
        validate = { value ->
            if (isRangeText(value)) null else L(isFa, "بازه‌ای مثل 16-32.", "A range like 16-32.")
        },
        onSave = onSave
    )
    Spacer(modifier = Modifier.height(NL.space8))
}

@Composable
private fun CoreSettings(store: NightLineStore, settings: AppSettings) {
    val isFa = settings.isPersian

    NLCard(title = "Xray / sing-box") {
        SettingSwitch(
            title = "Sniffing",
            checked = settings.enableSniffing,
            onCheckedChange = { value ->
                store.updateSettings { it.copy(enableSniffing = value) }
            }
        )
        if (settings.enableSniffing) {
            SettingSwitch(
                title = "Sniffing route only · Xray",
                checked = settings.sniffingRouteOnly,
                onCheckedChange = { value ->
                    store.updateSettings { it.copy(sniffingRouteOnly = value) }
                }
            )
        }
        SettingSwitch(
            title = "DNS hijack",
            checked = settings.enableDnsHijack,
            onCheckedChange = { value ->
                store.updateSettings { it.copy(enableDnsHijack = value) }
            }
        )
        SettingSwitch(
            title = "UDP · Xray",
            checked = settings.enableUdp,
            onCheckedChange = { value -> store.updateSettings { it.copy(enableUdp = value) } }
        )
        SettingSwitch(
            title = "TCP Fast Open · Xray",
            checked = settings.tcpFastOpen,
            onCheckedChange = { value ->
                store.updateSettings { it.copy(tcpFastOpen = value) }
            }
        )
        SettingSwitch(
            title = L(isFa, "مسدودسازی UDP 443", "Block UDP 443"),
            checked = settings.blockUdp443,
            onCheckedChange = { value ->
                store.updateSettings { it.copy(blockUdp443 = value) }
            }
        )
        Spacer(modifier = Modifier.height(NL.space8))
        Text(L(isFa, "سطح لاگ هسته", "Core log level"), style = MaterialTheme.typography.bodyLarge)
        ChoiceChips(
            options = listOf("debug", "info", "warning", "error", "none").map { it to it },
            selected = settings.logLevel,
            onSelected = { level -> store.updateSettings { it.copy(logLevel = level) } }
        )
    }

    NLCard(title = L(isFa, "مهلت‌های Xray", "Xray timeouts")) {
        SavedIntField(
            fieldKey = "xrayHandshakeSeconds",
            label = L(isFa, "دست‌دادن (ثانیه)", "Handshake (s)"),
            initial = settings.xrayHandshakeSeconds,
            range = 0..300,
            isFa = isFa,
            helper = L(isFa, "۰ = پیش‌فرض هسته · ۱ تا ۳۰۰", "0 = core default · 1..300"),
            onSave = { value ->
                store.updateSettings { it.copy(xrayHandshakeSeconds = value) }
            }
        )
        Spacer(modifier = Modifier.height(NL.space8))
        SavedIntField(
            fieldKey = "xrayConnIdleSeconds",
            label = L(isFa, "بیکاری اتصال (ثانیه)", "Connection idle (s)"),
            initial = settings.xrayConnIdleSeconds,
            range = 0..3600,
            isFa = isFa,
            helper = L(isFa, "۰ = پیش‌فرض هسته · ۱ تا ۳۶۰۰", "0 = core default · 1..3600"),
            onSave = { value ->
                store.updateSettings { it.copy(xrayConnIdleSeconds = value) }
            }
        )
        Spacer(modifier = Modifier.height(NL.space8))
        SavedTextField(
            fieldKey = "httpHeaderUserAgent",
            label = "HTTP User-Agent · Xray",
            initial = settings.httpHeaderUserAgent,
            isFa = isFa,
            validate = { value ->
                if (value.length <= 300 && value.none { it.isISOControl() }) null
                else L(isFa, "حداکثر ۳۰۰ نویسه.", "At most 300 characters.")
            },
            onSave = { value ->
                store.updateSettings { it.copy(httpHeaderUserAgent = value) }
            }
        )
    }

    NLCard(title = "TLS") {
        SettingSwitch(
            title = L(isFa, "پذیرش گواهی نامعتبر", "Allow insecure"),
            checked = settings.allowInsecure,
            onCheckedChange = { value ->
                store.updateSettings { it.copy(allowInsecure = value) }
            }
        )
        Spacer(modifier = Modifier.height(NL.space8))
        Text("Fingerprint", style = MaterialTheme.typography.bodyLarge)
        ChoiceChips(
            options = listOf(
                "", "chrome", "firefox", "safari", "ios", "android", "edge",
                "360", "qq", "random", "randomized", "unsafe"
            ).map { it to it.ifBlank { L(isFa, "کانفیگ", "config") } },
            selected = settings.fingerprintOverride,
            onSelected = { value ->
                store.updateSettings { it.copy(fingerprintOverride = value) }
            }
        )
        Spacer(modifier = Modifier.height(NL.space8))
        SavedTextField(
            fieldKey = "alpnOverride",
            label = "ALPN",
            initial = settings.alpnOverride,
            isFa = isFa,
            validate = { value ->
                if (!value.contains(' ')) null else L(isFa, "بدون فاصله.", "No spaces.")
            },
            onSave = { value -> store.updateSettings { it.copy(alpnOverride = value) } }
        )
        if (settings.fingerprintOverride == "unsafe") {
            Spacer(modifier = Modifier.height(NL.space8))
            SavedTextField(
                fieldKey = "cipherSuites",
                label = "Cipher suites",
                initial = settings.cipherSuites,
                isFa = isFa,
                onSave = { value -> store.updateSettings { it.copy(cipherSuites = value) } }
            )
        }
    }

    NLCard(title = "Fragment · Xray") {
        SettingSwitch(
            title = "Fragment",
            checked = settings.enableFragment,
            onCheckedChange = { value ->
                store.updateSettings { it.copy(enableFragment = value) }
            }
        )
        if (settings.enableFragment) {
            SavedTextField(
                fieldKey = "fragmentPackets",
                label = "Packets",
                initial = settings.fragmentPackets,
                isFa = isFa,
                validate = { value ->
                    if (value.isEmpty() || value == "tlshello" || isRangeText(value)) null
                    else "tlshello / 1-3"
                },
                onSave = { value -> store.updateSettings { it.copy(fragmentPackets = value) } }
            )
            Spacer(modifier = Modifier.height(NL.space8))
            RangeField("fragmentLength", L(isFa, "طول", "Length"), settings.fragmentLength, isFa) {
                value -> store.updateSettings { it.copy(fragmentLength = value) }
            }
            RangeField("fragmentDelay", L(isFa, "تأخیر", "Delay"), settings.fragmentDelay, isFa) {
                value -> store.updateSettings { it.copy(fragmentDelay = value) }
            }
            RangeField("fragmentMaxSplit", "Max split", settings.fragmentMaxSplit, isFa) { value ->
                store.updateSettings { it.copy(fragmentMaxSplit = value) }
            }
        }
    }

    NLCard(title = "Noise · Xray") {
        SettingSwitch(
            title = "Noise",
            checked = settings.enableNoise,
            onCheckedChange = { value -> store.updateSettings { it.copy(enableNoise = value) } }
        )
        if (settings.enableNoise) {
            RangeField("noiseLength", L(isFa, "طول", "Length"), settings.noiseLength, isFa) { value ->
                store.updateSettings { it.copy(noiseLength = value) }
            }
            RangeField("noiseDelay", L(isFa, "تأخیر", "Delay"), settings.noiseDelay, isFa) { value ->
                store.updateSettings { it.copy(noiseDelay = value) }
            }
        }
    }

    NLCard(title = "Mux · Xray") {
        SettingSwitch(
            title = "Mux",
            checked = settings.enableMux,
            onCheckedChange = { value -> store.updateSettings { it.copy(enableMux = value) } }
        )
        if (settings.enableMux) {
            SavedIntField(
                fieldKey = "muxMaxInnerConns",
                label = "Max inner connections",
                initial = settings.muxMaxInnerConns,
                range = 1..128,
                isFa = isFa,
                onSave = { value -> store.updateSettings { it.copy(muxMaxInnerConns = value) } }
            )
            Spacer(modifier = Modifier.height(NL.space8))
            SavedIntField(
                fieldKey = "muxXudpMaxInnerConns",
                label = "XUDP max inner connections",
                initial = settings.muxXudpMaxInnerConns,
                range = 0..128,
                isFa = isFa,
                onSave = { value ->
                    store.updateSettings { it.copy(muxXudpMaxInnerConns = value) }
                }
            )
            Spacer(modifier = Modifier.height(NL.space8))
            Text("XUDP · UDP 443", style = MaterialTheme.typography.bodyLarge)
            ChoiceChips(
                options = listOf("reject", "allow", "skip").map { it to it },
                selected = settings.muxXudpProxyUdp443,
                onSelected = { value ->
                    store.updateSettings { it.copy(muxXudpProxyUdp443 = value) }
                }
            )
        }
    }
}

@Composable
private fun RoutingSettings(store: NightLineStore, settings: AppSettings) {
    val isFa = settings.isPersian
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var status by remember { mutableStateOf(store.ruleDataStatus()) }
    var message by remember { mutableStateOf<String?>(null) }
    var busy by remember { mutableStateOf(false) }
    var manualFile by remember { mutableStateOf("geoip.dat") }
    var manualUrl by remember { mutableStateOf("") }
    var manualSha by remember { mutableStateOf("") }

    NLCard(title = L(isFa, "حالت", "Preset")) {
        ChoiceChips(
            options = RoutingPreset.entries.map { it.name to if (isFa) it.labelFa else it.labelEn },
            selected = settings.routingPreset.name,
            onSelected = { name ->
                RoutingPreset.entries.find { it.name == name }?.let { preset ->
                    store.updateSettings { it.copy(routingPreset = preset) }
                }
            }
        )
        Spacer(modifier = Modifier.height(NL.space8))
        Text("Domain strategy · Xray", style = MaterialTheme.typography.bodyLarge)
        ChoiceChips(
            options = listOf("AsIs", "IPIfNonMatch", "IPOnDemand").map { it to it },
            selected = settings.domainStrategy,
            onSelected = { value -> store.updateSettings { it.copy(domainStrategy = value) } }
        )
        SettingSwitch(
            title = L(isFa, "شبکهٔ محلی مستقیم", "Bypass LAN"),
            checked = settings.bypassLan,
            onCheckedChange = { value -> store.updateSettings { it.copy(bypassLan = value) } }
        )
        SettingSwitch(
            title = L(isFa, "مسدودسازی تبلیغات", "Block ads"),
            checked = settings.blockAds,
            onCheckedChange = { value -> store.updateSettings { it.copy(blockAds = value) } }
        )
    }

    NLCard(title = L(isFa, "قواعد سفارشی", "Custom rules")) {
        SavedTextField(
            fieldKey = "customDirect",
            label = L(isFa, "مستقیم", "Direct"),
            initial = settings.customDirect,
            isFa = isFa,
            singleLine = false,
            minLines = 3,
            onSave = { value -> store.updateSettings { it.copy(customDirect = value) } }
        )
        Spacer(modifier = Modifier.height(NL.space8))
        SavedTextField(
            fieldKey = "customProxy",
            label = L(isFa, "پروکسی", "Proxy"),
            initial = settings.customProxy,
            isFa = isFa,
            singleLine = false,
            minLines = 3,
            onSave = { value -> store.updateSettings { it.copy(customProxy = value) } }
        )
        Spacer(modifier = Modifier.height(NL.space8))
        SavedTextField(
            fieldKey = "customBlock",
            label = L(isFa, "مسدود", "Block"),
            initial = settings.customBlock,
            isFa = isFa,
            singleLine = false,
            minLines = 3,
            onSave = { value -> store.updateSettings { it.copy(customBlock = value) } }
        )
    }

    NLCard(title = L(isFa, "فایل‌های قواعد", "Rule files")) {
        status.forEach { file ->
            Row(
                modifier = Modifier.fillMaxWidth().padding(vertical = NL.space4),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(file.fileName, style = MonoStyle, modifier = Modifier.weight(1f))
                Text(
                    if (file.sizeBytes > 0L) {
                        "${formatBytes(file.sizeBytes)} · ${formatDateTime(file.modifiedMillis)}"
                    } else {
                        L(isFa, "نیست", "missing")
                    },
                    style = MonoSmallStyle,
                    color = if (file.sizeBytes > 0L) MaterialTheme.colorScheme.onSurfaceVariant
                    else MaterialTheme.colorScheme.error
                )
            }
        }
        Spacer(modifier = Modifier.height(NL.space8))
        Button(
            enabled = !busy,
            onClick = {
                busy = true
                scope.launch {
                    val results = RuleDataUpdater.updateAll(context.applicationContext)
                    status = withContext(Dispatchers.IO) { store.ruleDataStatus() }
                    message = results.joinToString("\n") { result ->
                        if (result.ok) "${result.name} · ${formatBytes(result.bytes)}"
                        else "${result.name} · ${result.error}"
                    }
                    busy = false
                }
            },
            modifier = Modifier.fillMaxWidth().heightIn(min = 52.dp)
        ) {
            Text(
                if (busy) L(isFa, "در حال به‌روزرسانی…", "Updating…")
                else L(isFa, "به‌روزرسانی قواعد", "Update rules")
            )
        }
        if (message != null) {
            Spacer(modifier = Modifier.height(NL.space8))
            Text(message!!, style = MonoSmallStyle)
        }
    }

    NLCard(title = L(isFa, "فایل دستی", "Manual file")) {
        ChoiceChips(
            options = listOf("geoip.dat", "geosite.dat", "geoip-ir.srs", "geosite-ir.srs")
                .map { it to it },
            selected = manualFile,
            onSelected = { manualFile = it }
        )
        Spacer(modifier = Modifier.height(NL.space8))
        OutlinedTextField(
            value = manualUrl,
            onValueChange = { manualUrl = it },
            label = { Text("HTTPS URL") },
            textStyle = MonoStyle,
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(NL.space8))
        OutlinedTextField(
            value = manualSha,
            onValueChange = { manualSha = it.trim() },
            label = { Text("SHA-256") },
            textStyle = MonoStyle,
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(NL.space8))
        OutlinedButton(
            enabled = !busy && manualUrl.isNotBlank() && manualSha.isNotBlank(),
            onClick = {
                busy = true
                scope.launch {
                    message = store.updateRuleFile(manualFile, manualUrl, manualSha)
                    status = withContext(Dispatchers.IO) { store.ruleDataStatus() }
                    busy = false
                }
            },
            modifier = Modifier.heightIn(min = NL.touch)
        ) { Text(L(isFa, "دانلود", "Download")) }
    }
}

@Composable
private fun AutomationSettings(
    store: NightLineStore,
    settings: AppSettings,
    connectionState: ConnectionState
) {
    val isFa = settings.isPersian
    val scope = rememberCoroutineScope()
    var downloadUrl by remember { mutableStateOf("") }
    var downloadBusy by remember { mutableStateOf(false) }
    var speed by remember { mutableStateOf<String?>(null) }
    NLCard(title = L(isFa, "تست", "Tests")) {
        SavedTextField(
            fieldKey = "realDelayUrl",
            label = "HTTP 204 URL",
            initial = settings.realDelayUrl,
            isFa = isFa,
            validate = { value ->
                if (isHttpUrl(value)) null else L(isFa, "نشانی معتبر نیست.", "Not a valid address.")
            },
            onSave = { value -> store.updateSettings { it.copy(realDelayUrl = value) } }
        )
        SettingSwitch(
            title = L(isFa, "بررسی هوشمند هنگام باز شدن", "Smart check on open"),
            checked = settings.smartAutoCheck,
            onCheckedChange = { value ->
                store.updateSettings { it.copy(smartAutoCheck = value) }
            }
        )
        SettingSwitch(
            title = L(isFa, "جایگزین خودکار بعد از خطا", "Fallback after an error"),
            checked = settings.autoFallback,
            onCheckedChange = { value -> store.updateSettings { it.copy(autoFallback = value) } }
        )
        SettingSwitch(
            title = L(isFa, "کشور خروجی آنلاین", "Online exit country"),
            checked = settings.onlineCountryLookup,
            onCheckedChange = { value ->
                store.updateSettings { it.copy(onlineCountryLookup = value) }
            }
        )
    }
    if (connectionState == ConnectionState.CONNECTED) {
        NLCard(title = L(isFa, "سرعت دانلود", "Download speed")) {
            OutlinedTextField(
                value = downloadUrl,
                onValueChange = { downloadUrl = it },
                label = { Text("URL") },
                textStyle = MonoStyle,
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(NL.space8))
            OutlinedButton(
                enabled = !downloadBusy && isHttpUrl(downloadUrl),
                onClick = {
                    downloadBusy = true
                    scope.launch {
                        val measured = NodeAnalyzer.measureDownloadThroughSocks(
                            settings.socksPort,
                            downloadUrl.trim(),
                            maxBytes = 1_000_000L
                        )
                        speed = if (measured > 0) formatSpeed(measured)
                        else L(isFa, "انجام نشد.", "Failed.")
                        downloadBusy = false
                    }
                },
                modifier = Modifier.heightIn(min = NL.touch)
            ) {
                Text(
                    if (downloadBusy) L(isFa, "در حال تست…", "Testing…")
                    else L(isFa, "تست", "Test")
                )
            }
            if (speed != null) Text(speed!!, style = MonoSmallStyle)
        }
    }
    SubscriptionUpdateSettings(store, settings)
}

@Composable
private fun AppearanceSettings(store: NightLineStore, settings: AppSettings) {
    val isFa = settings.isPersian
    NLCard(title = L(isFa, "تم", "Theme")) {
        AppThemeStyle.entries.forEach { style ->
            Row(
                modifier = Modifier.fillMaxWidth().heightIn(min = NL.touch),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    if (isFa) style.titleFa else style.titleEn,
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.weight(1f)
                )
                RadioButton(
                    selected = settings.themeName == style.name,
                    onClick = { store.updateSettings { it.copy(themeName = style.name) } }
                )
            }
        }
    }
    NLCard(title = L(isFa, "زبان", "Language")) {
        ChoiceChips(
            options = listOf("fa" to "فارسی", "en" to "English"),
            selected = if (settings.isPersian) "fa" else "en",
            onSelected = { value -> store.updateSettings { it.copy(isPersian = value == "fa") } }
        )
        SettingSwitch(
            title = L(isFa, "حرکت کاهش‌یافته", "Reduced motion"),
            checked = settings.reducedMotion,
            onCheckedChange = { value -> store.updateSettings { it.copy(reducedMotion = value) } }
        )
    }
}
