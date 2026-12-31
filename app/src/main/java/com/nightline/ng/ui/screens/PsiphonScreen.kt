// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng.ui.screens

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.Image
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import androidx.compose.ui.res.painterResource
import com.nightline.ng.R
import com.nightline.ng.engines.manager.PsiphonRegions
import java.util.Locale
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.nightline.ng.core.design.components.NLCard
import com.nightline.ng.core.design.theme.NL
import com.nightline.ng.data.model.AppSettings
import com.nightline.ng.data.store.NightLineStore
import com.nightline.ng.engines.api.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.ByteArrayOutputStream
import java.util.UUID

@Composable
internal fun PsiphonIcon(modifier: Modifier = Modifier) {
    Image(painterResource(R.drawable.ic_nl_psiphon), null, modifier)
}

@Composable
internal fun PsiphonScreen(store: NightLineStore, settings: AppSettings) {
    val fa = settings.isPersian
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var message by remember { mutableStateOf<String?>(null) }
    var name by remember { mutableStateOf("Psiphon") }
    var busy by remember { mutableStateOf(false) }
    val profiles by store.profiles.collectAsState()
    val selected by store.selectedProfileId.collectAsState()
    val picker = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) scope.launch {
            busy = true
            val ok = withContext(Dispatchers.IO) {
                runCatching {
                    val raw = checkNotNull(context.contentResolver.openInputStream(uri)).use { input ->
                        val result = ByteArrayOutputStream()
                        val buf = ByteArray(8192)
                        while (true) {
                            val n = input.read(buf)
                            if (n < 0) break
                            require(result.size() + n <= PsiphonSettings.MAX_BYTES)
                            result.write(buf, 0, n)
                        }
                        result.toString("UTF-8").removePrefix("\uFEFF").trim()
                    }
                    requireNotNull(PsiphonSettings.parse(raw))
                    val profile = ProfileConfig(
                        id = UUID.randomUUID().toString(), name = name.trim().ifBlank { "Psiphon" },
                        group = "Psiphon", kind = ProfileKind.PSIPHON,
                        preferredEngine = EngineType.PSIPHON, rawConfig = raw
                    )
                    val existing = store.profiles.value.firstOrNull {
                        it.kind == ProfileKind.PSIPHON && it.rawConfig == raw
                    }
                    if (existing == null) store.addProfile(profile)
                    val id = existing?.id ?: profile.id
                    store.selectProfile(id)
                    check(store.selectedProfileId.value == id)
                }.isSuccess
            }
            busy = false
            message = if (ok) L(fa, "انتخاب شد. از خانه متصل شوید.", "Selected. Connect from Home.")
                else L(fa, "خواندن یا ذخیرهٔ فایل ممکن نشد. قالب و حجم فایل را بررسی کنید.",
                    "Could not import this file. Check its format and size.")
        }
    }
    ManagedProfiles(store,fa,"psiphon")
    var manual by remember { mutableStateOf(false) }
    TextButton(onClick={manual=!manual}) { Text(L(fa,"پیشرفته · تنظیمات شخصی سایفون","Advanced · Custom Psiphon")) }
    if(!manual) return
    NLCard {
        Row(verticalAlignment = Alignment.CenterVertically) {
            PsiphonIcon(Modifier.padding(end = NL.space12).size(38.dp))
            Text("Psiphon · 2.0.44", style = MaterialTheme.typography.titleMedium)
        }
        Spacer(Modifier.height(NL.space12))
        Text(L(fa, "فایل JSON مجاز شبکهٔ خود را انتخاب کنید. حداکثر حجم ۵۱۲ کیلوبایت است. سرور یا حساب آماده همراه برنامه نیست.",
            "Import an authorized network JSON file up to 512 KiB. No preset servers or accounts are included."))
        Spacer(Modifier.height(NL.space12))
        Text(L(fa, "این اتصال فقط TCP است. برای VPN از پل hev استفاده کنید. قواعد مسیریابی ایران روی این هسته اعمال نمی‌شوند.",
            "TCP only. Use the hev bridge for VPN mode. Iran routing presets do not apply to this core."),
            style = MaterialTheme.typography.bodySmall)
        Spacer(Modifier.height(NL.space12))
        OutlinedTextField(value = name, onValueChange = { name = it.take(80) },
            label = { Text(L(fa, "نام اتصال", "Connection name")) }, singleLine = true,
            modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(NL.space12))
        Button(onClick = { picker.launch(arrayOf("*/*")) }, enabled = !busy, modifier = Modifier.fillMaxWidth()) {
            Text(L(fa, "انتخاب فایل پیکربندی", "Choose configuration file"))
        }
        message?.let { SignalNote(it) { message=null } }
    }
    val exits = profiles.filter { it.kind == ProfileKind.PSIPHON }
    val hops = profiles.filter { it.preferredEngine in setOf(EngineType.AETHER, EngineType.TOR) &&
        it.chainProfileId == null }
    exits.forEach { profile ->
        NLCard(onClick = { store.selectProfile(profile.id) }) {
            val configRegion = remember(profile.rawConfig) {
                PsiphonSettings.parse(profile.rawConfig)?.defaultRegion.orEmpty()
            }
            val exit = profile.psiphonRegion ?: configRegion
            val regions = remember(profile.id, exit) {
                PsiphonSettings.availableRegions(PsiphonRegions.read(context, profile.id) + listOf(configRegion, exit))
            }
            var show by remember { mutableStateOf(false) }
            Row(verticalAlignment = Alignment.CenterVertically) {
                CountryBadge(exit)
                Column(Modifier.weight(1f)) {
                    Text(profile.label, style = MaterialTheme.typography.titleMedium)
                    Text(if (profile.id == selected) L(fa, "انتخاب شده", "Selected") else L(fa, "انتخاب", "Select"),
                        color = MaterialTheme.colorScheme.primary)
                }
            }
            Spacer(Modifier.height(NL.space12))
            Text(L(fa, "مسیر تا سایفون", "First hop to Psiphon"), style = MaterialTheme.typography.titleSmall)
            ChoiceChips(listOf("auto" to L(fa,"خودکار","Auto"),"direct" to L(fa,"مستقیم","Direct"),
                "cdn" to "CDN","conduit" to "Conduit",
                "custom" to L(fa,"دستی","Custom")),profile.psiphonMode) { choice ->
                store.updateProfile(profile.copy(psiphonMode=choice,lastPingMs=null,lastTestType=null,lastTestedMillis=null))
            }
            var showOptions by remember { mutableStateOf(false) }
            TextButton(onClick = { showOptions = !showOptions }) {
                Text(L(fa, "تنظیمات پیشرفتهٔ سایفون", "Advanced Psiphon settings") +
                    if (showOptions) " −" else " +")
            }
            if (showOptions) PsiphonOptionsEditor(
                fa, profile.psiphonMode, profile.psiphonOptions ?: PsiphonOptions()
            ) { next ->
                store.updateProfile(profile.copy(
                    psiphonOptions = next,
                    lastPingMs = null, lastTestType = null, lastTestedMillis = null
                ))
            }
            val extra = profiles.filter { it.id == profile.chainProfileId && it !in hops }
            ChoiceChips(listOf("" to L(fa, "مستقیم", "Direct")) + (hops + extra).map { it.id to it.label },
                profile.chainProfileId.orEmpty()) { id ->
                message = store.setChainProfile(profile.id, id.ifEmpty { null })
            }
            Text(L(fa, "برای افزودن مسیر، در بخش Tor / Aether یک پروفایل بسازید. تغییرات برای اتصال بعدی است.",
                "Create a profile in Tor / Aether to add a first hop. Changes apply next time you connect."),
                style = MaterialTheme.typography.bodySmall)
            Spacer(Modifier.height(NL.space8))
            val locale = if (fa) Locale("fa") else Locale.ENGLISH
            fun title(code: String) = if (code.isEmpty()) L(fa, "خودکار", "Automatic")
                else Locale("", code).getDisplayCountry(locale)
            Box {
                OutlinedButton(onClick = { show = true }, modifier = Modifier.fillMaxWidth()) {
                    Text(L(fa, "کشور خروجی", "Exit country") + " · " + title(exit))
                }
                DropdownMenu(expanded = show, onDismissRequest = { show = false }) {
                    (listOf("") + regions).forEach { code ->
                        DropdownMenuItem(text = { Text(title(code)) }, leadingIcon = { CountryBadge(code) },
                            onClick = {
                                show = false
                                if (!store.setPsiphonRegion(profile.id, code)) {
                                    message = L(fa, "ذخیره نشد", "Could not save")
                                }
                            })
                    }
                }
            }
            if (regions.isEmpty()) Text(L(fa, "بعد از دریافت فهرست کشورها از هسته، دوباره این بخش را باز کنید.",
                "Reopen this page after the core reports available countries."), style = MaterialTheme.typography.bodySmall)
        }
    }
}

/**
 * Full Psiphon connection settings, following shirokhorshid-android
 * v2026.12.28-9a55795: Beast mode and workers, slow-network timeouts,
 * server tactics, establishment and Conduit timeouts, censored-country
 * relay rejection, individually chosen protocols, custom CDN edge IPs and
 * SNI names, fresh server list, alternate DNS and the detailed log.
 */
@Composable
internal fun PsiphonOptionsEditor(
    fa: Boolean,
    mode: String,
    options: PsiphonOptions,
    builtIn: Boolean = false,
    onChange: (PsiphonOptions) -> Unit
) {
    val o = options
    SectionLabel(L(fa, "اتصال", "Connection"))
    SettingSwitch(
        title = L(fa, "تلاش سریع‌تر برای اتصال (Beast)", "Aggressive establishment (Beast)"),
        checked = o.beastMode, onCheckedChange = { onChange(o.copy(beastMode = it)) }
    )
    if (o.beastMode) {
        Text(L(fa, "تعداد تلاش هم‌زمان", "Parallel attempts"), style = MaterialTheme.typography.titleSmall)
        ChoiceChips(
            PsiphonOptions.WORKER_STOPS.map { it.toString() to it.toString() },
            o.beastWorkers.toString()
        ) { onChange(o.copy(beastWorkers = it.toInt())) }
    }
    SettingSwitch(
        title = L(fa, "مهلت بیشتر در شبکهٔ کند", "Allow slower networks"),
        checked = o.disableTimeouts, onCheckedChange = { onChange(o.copy(disableTimeouts = it)) }
    )
    Text(L(fa, "راهبردهای سرور", "Server tactics"), style = MaterialTheme.typography.titleSmall)
    ChoiceChips(
        listOf("auto" to "Auto", "on" to "On", "off" to "Off"), o.tactics
    ) { onChange(o.copy(tactics = it)) }
    Text(L(fa, "مهلت اتصال به ثانیه", "Connection timeout in seconds"),
        style = MaterialTheme.typography.titleSmall)
    ChoiceChips(
        PsiphonOptions.ESTABLISH_TIMEOUTS.map { it.toString() to it.toString() },
        o.establishTimeoutSeconds.toString()
    ) { onChange(o.copy(establishTimeoutSeconds = it.toInt())) }
    if (builtIn) SettingSwitch(
        title = L(fa, "دریافت فهرست تازه هنگام اتصال", "Fetch server list on connect"),
        checked = o.fetchServerListOnConnect,
        onCheckedChange = { onChange(o.copy(fetchServerListOnConnect = it)) }
    )
    SettingSwitch(
        title = L(fa, "DNS جایگزین", "Alternate DNS"),
        checked = o.alternateDns, onCheckedChange = { onChange(o.copy(alternateDns = it)) }
    )
    SettingSwitch(
        title = L(fa, "لاگ دقیق اتصال", "Detailed connection log"),
        subtitle = L(
            fa, "مرحله، پروتکل، مقصد و پیشرفت اسکن در لاگ برنامه",
            "Stage, protocol, destination and scan progress in the app log"
        ),
        checked = o.diagnosticLog, onCheckedChange = { onChange(o.copy(diagnosticLog = it)) }
    )

    SectionLabel("Conduit")
    Text(L(fa, "مهلت انتظار Conduit به ثانیه", "Conduit wait in seconds"),
        style = MaterialTheme.typography.titleSmall)
    ChoiceChips(
        PsiphonOptions.CONDUIT_TIMEOUTS.map { it.toString() to it.toString() },
        o.conduitTimeoutSeconds.toString()
    ) { onChange(o.copy(conduitTimeoutSeconds = it.toInt())) }
    SettingSwitch(
        title = L(fa, "رد کردن واسطه‌های کشورهای سانسورکننده", "Reject relays in censored countries"),
        checked = o.rejectCensoredProxies,
        onCheckedChange = { onChange(o.copy(rejectCensoredProxies = it)) }
    )

    SectionLabel(L(fa, "پروتکل‌ها", "Protocols"))
    var custom by remember(mode) {
        mutableStateOf(mode == "custom" || o.customProtocols.isNotEmpty())
    }
    SettingSwitch(
        title = L(fa, "انتخاب دستی پروتکل‌ها", "Choose protocols manually"),
        checked = custom,
        onCheckedChange = { enabled ->
            custom = enabled
            if (!enabled) onChange(o.copy(customProtocols = emptyList()))
        }
    )
    if (custom) {
        val familyTitles = mapOf(
            "direct" to L(fa, "مستقیم", "Direct"),
            "fronted" to L(fa, "دامنه‌پوشان", "Domain fronted"),
            "cdn" to "CDN",
            "conduit" to "Conduit"
        )
        PsiphonProtocols.families.forEach { (family, protocols) ->
            Text(familyTitles[family] ?: family, style = MaterialTheme.typography.titleSmall)
            protocols.forEach { protocol ->
                SettingSwitch(
                    title = protocol,
                    checked = protocol in o.customProtocols,
                    onCheckedChange = { checked ->
                        val next = if (checked) o.customProtocols + protocol
                        else o.customProtocols - protocol
                        onChange(o.copy(customProtocols = PsiphonProtocols.parse(next)))
                    }
                )
            }
        }
        if (o.customProtocols.isEmpty()) Text(
            L(fa, "دست‌کم یک پروتکل انتخاب کنید؛ وگرنه روش خودکار استفاده می‌شود.",
                "Choose at least one protocol, otherwise the automatic method is used."),
            style = MaterialTheme.typography.bodySmall
        )
    }

    SectionLabel(L(fa, "CDN سفارشی", "Custom CDN"))
    OutlinedTextField(
        value = o.cdnIps,
        onValueChange = { if (it.length <= 4096) onChange(o.copy(cdnIps = it)) },
        label = { Text(L(fa, "IPهای لبهٔ CDN، هر خط یک IP", "CDN edge IPs, one per line")) },
        modifier = Modifier.fillMaxWidth(), minLines = 2, maxLines = 6
    )
    OutlinedTextField(
        value = o.cdnSnis,
        onValueChange = { if (it.length <= 4096) onChange(o.copy(cdnSnis = it)) },
        label = { Text(L(fa, "نام‌های SNI، هر خط یک نام", "SNI names, one per line")) },
        modifier = Modifier.fillMaxWidth(), minLines = 2, maxLines = 6
    )
    val invalidIps = PsiphonOptions.cdnIpEntries(o.cdnIps).size -
        PsiphonOptions.parseCdnIps(o.cdnIps).size
    val invalidSnis = PsiphonOptions.cdnSniEntries(o.cdnSnis).size -
        PsiphonOptions.parseCdnSnis(o.cdnSnis).size
    if (invalidIps > 0 || invalidSnis > 0) Text(
        L(fa, "برخی IP یا نام SNI معتبر نیست و استفاده نمی‌شود.",
            "Some IP or SNI entries are invalid and will not be used."),
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.error
    )
}
