// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng.ui.screens

import androidx.compose.ui.graphics.graphicsLayer
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.selection.selectable
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.drawscope.Stroke
import com.nightline.ng.core.design.theme.schemeFor
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.nightline.ng.network.vpn.NightLineVpnService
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
    ROOT, CONNECTION, GROUPS, HEALTH, CORE, ROUTING, PER_APP, AUTOMATION,
    MASQUE, WIREGUARD, TOR_AETHER, AETHER, FIREFOX, VEC, PUBLIC, PSIPHON, SCANNER, PANEL_INSTALLER,
    APPEARANCE, LOGS, ENGINES, BACKUP, ABOUT
}

@Composable
internal fun SettingsScreen(
    store: NightLineStore,
    settings: AppSettings,
    connectionState: ConnectionState,
    engineManager: MultiCoreEngineManager,
    initialPage: SettingsPage = SettingsPage.ROOT,
    easyConnect:(com.nightline.ng.engines.api.ProfileConfig)->Unit,
    onPage:(SettingsPage)->Unit
) {
    val isFa = settings.isPersian
    val page=initialPage
    val entrance = androidx.compose.runtime.remember(page,settings.reducedMotion) {
        androidx.compose.animation.core.Animatable(if(settings.reducedMotion) 1f else 0f)
    }
    androidx.compose.runtime.LaunchedEffect(entrance) {
        if (!settings.reducedMotion) entrance.animateTo(1f,androidx.compose.animation.core.tween(220))
    }
    val rootScroll=rememberScrollState()
    val subScroll=androidx.compose.runtime.key(page) { rememberScrollState() }

    fun title(target: SettingsPage): String = when (target) {
        SettingsPage.ROOT -> L(isFa, "تنظیمات", "Settings")
        SettingsPage.GROUPS -> L(isFa,"گروه و زنجیرهٔ Xray","Xray groups and chains")
        SettingsPage.HEALTH -> L(isFa,"وضعیت دستگاه","Device health")
        SettingsPage.CONNECTION -> L(isFa, "اتصال", "Connection")
        SettingsPage.CORE -> L(isFa, "تنظیمات هسته‌ها", "Core settings")
        SettingsPage.ROUTING -> L(isFa, "مسیریابی", "Routing")
        SettingsPage.PER_APP -> L(isFa, "برنامه‌ها", "Per-app")
        SettingsPage.AUTOMATION -> L(isFa, "تست و خودکار", "Tests and automation")
        SettingsPage.MASQUE -> "WARP / MASQUE"
        SettingsPage.WIREGUARD -> "WireGuard"
        SettingsPage.TOR_AETHER -> "Tor"
        SettingsPage.AETHER -> "Aether"
        SettingsPage.FIREFOX -> "Firefox VPN"
        SettingsPage.VEC -> "VEC / OOB"
        SettingsPage.PUBLIC -> L(isFa,"شبکه‌های عمومی","Public networks")
        SettingsPage.PSIPHON -> L(isFa, "سایفون", "Psiphon")
        SettingsPage.SCANNER -> L(isFa, "آزمایش آدرس و پورت", "Endpoint tests")
        SettingsPage.PANEL_INSTALLER -> L(isFa, "پنل NightLine", "NightLine panel")
        SettingsPage.APPEARANCE -> L(isFa, "ظاهر و زبان", "Appearance")
        SettingsPage.LOGS -> L(isFa, "لاگ", "Logs")
        SettingsPage.ENGINES -> L(isFa, "وضعیت هسته‌ها", "Core status")
        SettingsPage.BACKUP -> L(isFa, "بکاپ", "Backup")
        SettingsPage.ABOUT -> L(isFa, "درباره", "About")
    }

    BackHandler(enabled = page != SettingsPage.ROOT) { onPage(SettingsPage.ROOT) }

    Column(
        modifier = Modifier.fillMaxSize().graphicsLayer {
            alpha = .6f + .4f * entrance.value
            translationY = (1f-entrance.value) * 12f * density
        }.padding(NL.pagePadding),
        verticalArrangement = Arrangement.spacedBy(NL.space12)
    ) {
        if (page == SettingsPage.ROOT) {
            PageHeader(title(page))
        } else {
            Row(
                modifier = Modifier.fillMaxWidth().heightIn(min = NL.touch),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = { onPage(SettingsPage.ROOT) }) {
                    Icon(
                        Icons.AutoMirrored.Rounded.ArrowBack,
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

        // The app picker and the log own their LazyColumn.
        when (page) {
            SettingsPage.PER_APP -> PerAppPicker(store, settings, Modifier.weight(1f))
            SettingsPage.LOGS -> LogScreen(settings, connectionState, Modifier.weight(1f))
            else -> Column(
                modifier = Modifier.fillMaxSize().verticalScroll(if(page==SettingsPage.ROOT) rootScroll else subScroll),
                verticalArrangement = Arrangement.spacedBy(NL.space12)
            ) {
                when (page) {
                    SettingsPage.ROOT -> SettingsIndex(settings, ::title) { onPage(it) }
                    SettingsPage.GROUPS -> GroupBuilder(store, isFa)
                    SettingsPage.HEALTH -> DeviceHealth(isFa)
                    SettingsPage.CONNECTION -> ConnectionSettings(store, settings)
                    SettingsPage.CORE -> CoreSettings(store, settings)
                    SettingsPage.ROUTING -> RoutingSettings(store, settings)
                    SettingsPage.AUTOMATION -> AutomationSettings(store, settings, connectionState)
                    SettingsPage.APPEARANCE -> AppearanceSettings(store, settings)
                    SettingsPage.MASQUE -> MasqueSettings(store, settings,easyConnect)
                    SettingsPage.WIREGUARD -> WireGuardSettings(store, settings)
                    SettingsPage.TOR_AETHER -> TorAetherSettings(store, settings)
                    SettingsPage.FIREFOX -> ExtraSettings(store,isFa,true)
                    SettingsPage.VEC -> ExtraSettings(store,isFa,false)
                    SettingsPage.PUBLIC -> PublicNetworks(store,isFa)
                    SettingsPage.AETHER -> TorAetherSettings(store, settings, true)
                    SettingsPage.PSIPHON -> PsiphonScreen(store, settings)
                    SettingsPage.PANEL_INSTALLER -> PanelInstallerSettings(store, settings)
                    SettingsPage.SCANNER -> EndpointSettings(store, settings, engineManager)
                    SettingsPage.ENGINES -> EngineSettings(settings)
                    SettingsPage.BACKUP -> BackupSettings(store, settings, connectionState)
                    SettingsPage.ABOUT -> AboutSettings(settings)
                    SettingsPage.PER_APP, SettingsPage.LOGS -> Unit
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
        L(isFa,"روش‌های اتصال","Connection methods") to listOf(
            SettingsPage.PSIPHON to L(isFa,"کشور و پروتکل","Region and protocol"),
            SettingsPage.TOR_AETHER to L(isFa,"کشور خروجی و پل‌ها","Exit country and bridges"),
            SettingsPage.MASQUE to L(isFa,"حساب‌ها و مسیرهای برتر","Accounts and top routes"),
            SettingsPage.AETHER to "WG · MASQUE · GOOL",
            SettingsPage.WIREGUARD to "INI · AmneziaWG",
            SettingsPage.FIREFOX to L(isFa,"حساب‌ها و موقعیت‌ها","Accounts and locations"),
            SettingsPage.VEC to L(isFa,"روش‌های اتصال TCP","TCP connection methods"),
            SettingsPage.PUBLIC to "Riseup · VeePN · VPN Gate",
            SettingsPage.GROUPS to null,
        ),
        L(isFa,"ابزارها و عیب‌یابی","Tools and diagnostics") to listOf(
            SettingsPage.SCANNER to null,
            SettingsPage.LOGS to null,
            SettingsPage.ENGINES to null,
            SettingsPage.HEALTH to null,
            SettingsPage.PANEL_INSTALLER to null
        ),
        L(isFa,"برنامه","Application") to listOf(
            SettingsPage.APPEARANCE to
                (AppThemeStyle.entries.find { it.name == settings.themeName }
                    ?.let { if (isFa) it.titleFa else it.titleEn } ?: settings.themeName) +
                " · " + if (isFa) "فارسی" else "English",
            SettingsPage.BACKUP to null,
            SettingsPage.ABOUT to null
        )
    )
    var query by androidx.compose.runtime.saveable.rememberSaveable { mutableStateOf("") }
    OutlinedTextField(value=query,onValueChange={query=it.take(80)},singleLine=true,modifier=Modifier.fillMaxWidth(),
        label={Text(L(isFa,"جستجو در تنظیمات","Search settings"))},
        trailingIcon={ if(query.isNotEmpty()) androidx.compose.material3.TextButton(onClick={query=""}) { Text("×") } })
    val term=query.trim().lowercase().replace('ي','ی').replace('ك','ک')
    val matches=groups.mapNotNull { (label,items) ->
        val rows=items.filter { (page,value) ->
            val extra=when(page) {
                SettingsPage.CONNECTION -> "dns doh mtu ipv6 socks بازیابی اینترنت"
                SettingsPage.CORE -> "fragment noise mux فرگمنت نویز"
                SettingsPage.PSIPHON -> "psiphon سایفون"
                SettingsPage.TOR_AETHER -> "tor bridge تور پل"
                SettingsPage.PER_APP -> "split tunnel"
                SettingsPage.AUTOMATION -> "ping delay پینگ"
                else -> ""
            }
            "$label ${title(page)} ${value.orEmpty()} $extra".contains(term,true)
        }
        if(rows.isEmpty()) null else label to rows
    }
    if(matches.isEmpty()) Text(L(isFa,"گزینه‌ای پیدا نشد","No matching settings"))
    matches.forEach { (label, rows) ->
        SectionLabel(label)
        if (label == L(isFa,"روش‌های اتصال","Connection methods")) {
            Column(verticalArrangement = Arrangement.spacedBy(NL.space8)) {
                rows.chunked(2).forEach { row ->
                    Row(horizontalArrangement = Arrangement.spacedBy(NL.space8)) {
                        row.forEach { (target, value) ->
                            Surface(
                                onClick = { open(target) },
                                shape = MaterialTheme.shapes.large,
                                color = MaterialTheme.colorScheme.surface,
                                border = androidx.compose.foundation.BorderStroke(
                                    1.dp, MaterialTheme.colorScheme.primary.copy(alpha = .3f)),
                                modifier = Modifier.weight(1f).heightIn(min = 92.dp)
                            ) {
                                Column(Modifier.padding(NL.space12),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                    RouteGlyph(target, Modifier.size(28.dp))
                                    Text(title(target),
                                        style = MaterialTheme.typography.titleSmall,
                                        maxLines = 2,
                                        overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis)
                                    if (!value.isNullOrBlank()) Text(value,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        maxLines = 2,
                                        overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis)
                                }
                            }
                        }
                        if (row.size == 1) Spacer(Modifier.weight(1f))
                    }
                }
            }
        } else NLCard {
            rows.forEachIndexed { index, (target, value) ->
                if (index > 0) HorizontalDivider()
                NavRow(title(target), value, leading = {
                    RouteGlyph(target,Modifier.padding(end = NL.space12).size(24.dp))
                }) { open(target) }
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
    var bestDoh by remember { mutableStateOf<NodeAnalyzer.DohCheckResult?>(null) }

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

    val hasTun2=java.io.File(LocalContext.current.applicationInfo.nativeLibraryDir,"libnightline-tun2socks.so").isFile
    NLCard(title = "TUN") {
        ChoiceChips(
            options = if(hasTun2) listOf("HEV" to "hev", "TUN2SOCKS" to "tun2socks") else listOf("HEV" to "hev"),
            selected = if (hasTun2 && settings.tunBridge == "TUN2SOCKS") "TUN2SOCKS" else "HEV",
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
        MtuCheck(store,isFa)
        SettingSwitch(
            title = "IPv6",
            checked = settings.enableIpv6,
            onCheckedChange = { value -> store.updateSettings { it.copy(enableIpv6 = value) } }
        )
        SettingSwitch(title = L(isFa, "اتصال دوباره با تغییر شبکه در هسته‌های پروکسی", "Reconnect proxy cores on network change"),
            checked = settings.reconnectOnChange,
            onCheckedChange = { value -> store.updateSettings { it.copy(reconnectOnChange = value) } })
        SettingSwitch(
            title=L(isFa,"آزمون و بازیابی هوشمند همین نود","Test and recover this node"),
            checked=settings.smartRouteRecovery,
            onCheckedChange={ value -> store.updateSettings { it.copy(smartRouteRecovery=value) } })
        if (settings.smartRouteRecovery) Text(L(isFa,
            "در Xray و sing-box هنگام اتصال، پاسخ HTTP بررسی می‌شود. در صورت خطا، روش‌های جایگزین همین نود امتحان می‌شوند.",
            "Check HTTP on Xray and sing-box startup and try compatible alternatives for this session on failure."),
            style=MaterialTheme.typography.bodySmall)
        SettingSwitch(title=L(isFa,"بررسی و بازیابی خودکار تونل","Monitor and recover tunnel"),
            checked=settings.monitorTunnel,
            onCheckedChange={ value -> store.updateSettings { it.copy(monitorTunnel=value) } })
        if(settings.monitorTunnel) Text(L(isFa,
            "از اتصال بعدی، هر ۳۰ ثانیه یک درخواست سبک از پروکسی ارسال می‌شود. سه خطای پی‌درپی می‌تواند اتصال را بازسازی کند.",
            "Starting next connection, check the proxy every 30 seconds. Three consecutive failures can trigger recovery."),
            style=MaterialTheme.typography.bodySmall)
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
        val resolvers = listOf(
            "https://1.1.1.1/dns-query" to "Cloudflare",
            "https://dns.google/dns-query" to "Google",
            "https://dns.quad9.net/dns-query" to "Quad9",
            "https://dns.adguard-dns.com/dns-query" to "AdGuard",
            "https://dns.mullvad.net/dns-query" to "Mullvad"
        )
        ChoiceChips(resolvers, settings.customDns, enabled = !dohBusy) { url ->
            bestDoh = null
            store.updateSettings { it.copy(customDns = url) }
            dohInput = url
            dohResult = null
        }
        Spacer(Modifier.height(NL.space8))
        SavedTextField(
            fieldKey = "customDns-${settings.customDns}",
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
        Spacer(modifier = Modifier.height(NL.space12))
        OutlinedTextField(
            value = dohInput,
            enabled = !dohBusy,
            onValueChange = { dohInput = it.take(8192); bestDoh = null; dohResult = null },
            label = { Text("DoH · DoT · UDP · TCP") },
            placeholder={ Text("tls://dns.google\nudp://1.1.1.1\ntcp://9.9.9.9") },
            textStyle = MonoStyle,
            minLines = 2,
            maxLines = 6,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(NL.space8))
        Text(L(isFa,"برای هر خط یک نشانی وارد کن. UDP و TCP رمزگذاری ندارند. فقط DoH برای هسته ذخیره می‌شود.",
            "One URL per line. UDP and TCP are unencrypted. Only DoH can be applied to the core."))
        SavedTextField(fieldKey="fallbackDoh",label=L(isFa,"DoH جایگزین Xray، اختیاری","Xray fallback DoH (optional)"),
            initial=settings.fallbackDoh,isFa=isFa,validate={ value ->
                if(value.isBlank() || (value.startsWith("https://") && isHttpUrl(value))) null else "HTTPS"
            },onSave={ value -> store.updateSettings { it.copy(fallbackDoh=value.trim()) } })
        fun compareDns(urls: List<String>, json: Boolean = false) {
            if (dohBusy) return
            dohBusy = true
            bestDoh = null
            dohResult = null
            scope.launch {
                try {
                    val results = (if(json) NodeAnalyzer.checkJsonDns(urls) else NodeAnalyzer.checkUserDohEndpoints(urls))
                        .sortedBy { if (it.ok) it.ms else Int.MAX_VALUE }
                    bestDoh = if(json) null else results.firstOrNull { it.ok && it.url.startsWith("https://") }
                    dohResult = if (results.isEmpty()) {
                        L(isFa, "نشانی معتبر نیست.", "No valid resolver address.")
                    } else results.joinToString("\n") { result ->
                        "${if (result.ok) "OK ${result.ms} ms" else "FAIL"} · ${result.url}"
                    }
                } catch (ex: Exception) {
                    if (ex is kotlinx.coroutines.CancellationException) throw ex
                    dohResult = L(isFa, "بررسی ناموفق بود.", "Check failed.")
                } finally { dohBusy = false }
            }
        }
        OutlinedButton(enabled = !dohBusy, onClick = { compareDns(dohInput.lines()) }) {
            Text(if (dohBusy) L(isFa,"در حال بررسی…","Testing…") else L(isFa,"بررسی فهرست من","Check my list"))
        }
        OutlinedButton(enabled = !dohBusy, onClick = { compareDns(resolvers.map { it.first }) }) {
            Text(L(isFa,"مقایسهٔ پنج سرویس DNS","Compare five DNS providers"))
        }
        OutlinedButton(enabled = !dohBusy, onClick = {compareDns(dohInput.lines(),json=true)}) {
            Text(L(isFa,"تست فهرست با DNS-JSON","Test list via DNS-JSON"))
        }
        bestDoh?.let { winner ->
            if (settings.customDns != winner.url) {
                Button(onClick = {
                    store.updateSettings { it.copy(customDns = winner.url) }
                    dohInput = winner.url
                }) {
                    Text(L(isFa,"انتخاب سریع‌ترین DoH","Use fastest DoH") + " · ${winner.ms} ms")
                }
            }
        }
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
        Spacer(modifier = Modifier.height(NL.space8))
        Text(L(isFa, "سطح لاگ هسته", "Core log level"), style = MaterialTheme.typography.bodyLarge)
        ChoiceChips(
            options = listOf("debug", "info", "warning", "error", "none").map { it to it },
            selected = settings.logLevel,
            onSelected = { level -> store.updateSettings { it.copy(logLevel = level) } }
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
            Text(L(isFa,"تنظیم سریع TLS","TLS presets"))
            val preset=when(settings.fragmentLength to settings.fragmentDelay) {
                "32-64" to "1-3" -> "fast"
                "16-32" to "2-10" -> "normal"
                "8-16" to "5-15" -> "small"
                else -> "custom"
            }
            ChoiceChips(listOf("fast" to L(isFa,"کم‌تأخیر","Low delay"),"normal" to L(isFa,"متعادل","Balanced"),
                "small" to L(isFa,"قطعه‌های کوچک","Small fragments")),preset) { mode ->
                val (length,wait)=when(mode) {
                    "fast" -> "32-64" to "1-3"
                    "small" -> "8-16" to "5-15"
                    else -> "16-32" to "2-10"
                }
                store.updateSettings { it.copy(fragmentLength=length,fragmentDelay=wait,fragmentPackets="tlshello") }
            }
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
        androidx.compose.material3.Surface(shape=MaterialTheme.shapes.medium,color=MaterialTheme.colorScheme.secondaryContainer) {
            Text(L(isFa,"تغییر مسیر پس از اتصال مجدد اعمال می‌شود. در حالت مستقیم، ترافیک ایران از تونل خارج می‌شود. قواعد ایران در JSON سفارشی هم قبل از مسیرهای عادی اعمال می‌شوند. AmneziaWG از AllowedIPs پیروی می‌کند.",
                "Reconnect to apply changes. Direct bypasses the tunnel for Iranian traffic. Iran rules precede ordinary custom JSON routes. AmneziaWG uses AllowedIPs."),
                modifier=Modifier.padding(12.dp),style=MaterialTheme.typography.bodySmall)
        }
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
            title = L(isFa, "محافظ تبلیغات و دامنه‌های مخرب", "Ad and threat protection"),
            subtitle=L(isFa,"برای برنامه‌های داخل VPN یا متصل به پروکسی. پس از تغییر دوباره وصل شوید.","Applies to routed apps or proxy clients. Reconnect after changing."),
            checked = settings.blockAds,
            onCheckedChange = { value -> store.updateSettings { it.copy(blockAds = value) } }
        )
    }

    ImportRules(store, isFa)
    NLCard(title = "Xray / sing-box") {
        SettingSwitch(title=L(isFa,"مسدود کردن UDP روی پورت ۴۴۳ (QUIC)","Block UDP on port 443 (QUIC)"),
            checked=settings.blockQuic, onCheckedChange={v -> store.updateSettings {it.copy(blockQuic=v)}})
        SettingSwitch(title=L(isFa,"غیرفعال کردن کش DNS","Disable DNS cache"),
            checked=settings.disableDnsCache, onCheckedChange={v -> store.updateSettings {it.copy(disableDnsCache=v)}})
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
            SignalNote(message.orEmpty()) { message=null }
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
    val port by NightLineVpnService.runningPort.collectAsStateWithLifecycle()
    val session by NightLineVpnService.connectedSince.collectAsStateWithLifecycle()
    val running by NightLineVpnService.runningProfile.collectAsStateWithLifecycle()
    var downloadUrl by remember { mutableStateOf("https://speed.cloudflare.com/__down?bytes=1000000") }
    var downloadBusy by remember { mutableStateOf(false) }
    var speed by remember(session) { mutableStateOf<String?>(null) }
    NLCard(title = L(isFa, "تست", "Tests")) {
        Text(L(isFa,"مهلت هر آزمون مسیر، ثانیه","Timeout per path test, seconds"))
        ChoiceChips(listOf("4","6","10","15","25").map { it to it },settings.probeSeconds.toString()) {
            seconds -> store.updateSettings { it.copy(probeSeconds=seconds.toInt()) }
        }
        Text(L(isFa,"نمونه‌های پینگ واقعی","Real delay samples"))
        ChoiceChips(listOf("1" to L(isFa,"سریع","Quick"),"2" to L(isFa,"بهترین از دو","Best of two"),
            "3" to L(isFa,"میانهٔ سه تست","Median of three")),settings.probeSamples.toString()) {
            count -> store.updateSettings { it.copy(probeSamples=count.toInt()) }
        }
        Text(L(isFa,"تعداد تست همزمان","Concurrent tests"))
        ChoiceChips(listOf("1","2","3","4").map { it to it },settings.probeWorkers.toString()) {
            count -> store.updateSettings { it.copy(probeWorkers=count.toInt()) }
        }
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
            title = L(isFa, "بررسی آنلاین IP و کشور خروجی", "Check exit IP and country online"),
            checked = settings.onlineCountryLookup,
            onCheckedChange = { value ->
                store.updateSettings { it.copy(onlineCountryLookup = value) }
            }
        )
    }
    val activePort=port
    if (connectionState == ConnectionState.CONNECTED && activePort != null &&
        running?.kind != com.nightline.ng.engines.api.ProfileKind.AMNEZIAWG) {
        NLCard(title = L(isFa, "سرعت دریافت و ارسال", "Download and upload")) {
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
                    val token=session
                    scope.launch {
                        val measured = NodeAnalyzer.measureDownloadThroughSocks(
                            activePort,
                            downloadUrl.trim(),
                            maxBytes = 1_000_000L
                        )
                        if(token==session) speed = if (measured > 0) "↓ "+formatSpeed(measured)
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
            OutlinedButton(enabled=!downloadBusy,onClick={
                downloadBusy=true
                val token=session
                scope.launch {
                    val measured=NodeAnalyzer.uploadTest(activePort)
                    if(token==session) speed=if(measured>0) "↑ "+formatSpeed(measured) else L(isFa,"انجام نشد.","Failed.")
                    downloadBusy=false
                }
            }) {Text(L(isFa,"ارسال آزمایشی ۵۱۲ کیلوبایت به Cloudflare","Upload 512 KiB to Cloudflare"))}
            if (speed != null) Text(speed!!, style = MonoSmallStyle)
        }
    }
    SubscriptionUpdateSettings(store, settings)
}

@Composable
private fun AppearanceSettings(store: NightLineStore, settings: AppSettings) {
    val isFa = settings.isPersian
    val iconContext=LocalContext.current.applicationContext
    NLCard(title = L(isFa, "تم", "Theme")) {
        SettingSwitch(L(isFa,"رنگ آیکون مطابق تم","Match launcher icon to theme"),checked=settings.matchLauncher) { enabled ->
            store.updateSettings { it.copy(matchLauncher=enabled) }
        }
        androidx.compose.runtime.LaunchedEffect(settings.themeName,settings.matchLauncher) {
            runCatching { com.nightline.ng.applyLauncher(iconContext,if(settings.matchLauncher) settings.themeName else "CALM_DEFAULT") }
                .onFailure { android.widget.Toast.makeText(iconContext,L(isFa,"تغییر آیکون انجام نشد","Icon change failed"),android.widget.Toast.LENGTH_SHORT).show() }
        }
        AppThemeStyle.entries.forEach { style ->
            val palette = remember(style) { schemeFor(style) }
            val current = settings.themeName == style.name
            Row(Modifier.fillMaxWidth().heightIn(min = 62.dp)
                .selectable(selected = current, role = Role.RadioButton,
                    onClick = { store.updateSettings { it.copy(themeName = style.name) } }),
                verticalAlignment = Alignment.CenterVertically) {
                Canvas(Modifier.padding(end = NL.space12).size(60.dp, 40.dp)) {
                    val radius = CornerRadius(10.dp.toPx())
                    drawRoundRect(Brush.linearGradient(listOf(palette.background, palette.primaryContainer)), cornerRadius = radius)
                    val r = size.height * .20f
                    listOf(palette.secondary,palette.onSurface,palette.primary).forEachIndexed { i,color ->
                        val p = Offset(size.width * (.28f + i*.22f), size.height*.5f)
                        drawCircle(palette.background,r+1.5.dp.toPx(),p)
                        drawCircle(color,r,p)
                    }
                    drawRoundRect(palette.outline.copy(.62f),cornerRadius = radius, style = Stroke(1.dp.toPx()))
                }
                Text(if (isFa) style.titleFa else style.titleEn, style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.weight(1f))
                RadioButton(selected = current, onClick = null)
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
