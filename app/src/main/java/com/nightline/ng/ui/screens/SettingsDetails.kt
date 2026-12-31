// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng.ui.screens

import com.nightline.ng.engines.api.label
import android.os.Build
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.nightline.ng.BuildConfig
import com.nightline.ng.core.design.components.NLCard
import com.nightline.ng.core.design.theme.EnglishTitleStyle
import com.nightline.ng.core.design.theme.LocalStatusColors
import com.nightline.ng.core.design.theme.MonoSmallStyle
import com.nightline.ng.core.design.theme.MonoStyle
import com.nightline.ng.core.design.theme.NL
import com.nightline.ng.data.generator.AccountGenerators
import com.nightline.ng.data.model.AppSettings
import com.nightline.ng.data.network.NodeAnalyzer
import com.nightline.ng.data.parser.UniversalConfigParser
import com.nightline.ng.data.store.NightLineStore
import com.nightline.ng.engines.api.EngineType
import com.nightline.ng.engines.api.ProfileConfig
import com.nightline.ng.engines.api.ProfileKind
import com.nightline.ng.engines.api.AetherConfig
import com.nightline.ng.engines.api.ProfileOptionRules
import com.nightline.ng.engines.api.TorConfig
import com.nightline.ng.engines.manager.MultiCoreEngineManager
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.util.UUID

/**
 * MASQUE registration. The consent box is the user's own agreement to
 * Cloudflare's terms and the button stays disabled without it, because the
 * backend passes usque's `-a`. The whole redacted process log is shown, not a
 * prefix, and the account file itself is stored app-private and never printed.
 */
@Composable
internal fun MasqueSettings(store: NightLineStore, settings: AppSettings,easyConnect:(ProfileConfig)->Unit) {
    val isFa = settings.isPersian
    var section by androidx.compose.runtime.saveable.rememberSaveable { mutableStateOf(if(Build.VERSION.SDK_INT>=29) "warp" else "usque") }
    val methods=buildList {
        if(Build.VERSION.SDK_INT>=29) add("warp" to "WARP")
        add("usque" to "MASQUE")
        add("best" to L(isFa,"برترین‌ها","Top routes"))
    }
    ChoiceChips(methods,section) { section=it }
    if(section=="warp") { ManagedProfiles(store,isFa,"warp",easyConnect); return }
    if(section=="best") { WarpFavorites(store,isFa); return }
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val profiles by store.profiles.collectAsState()
    var consent by remember { mutableStateOf(false) }
    var busy by remember { mutableStateOf(false) }
    var message by remember { mutableStateOf<String?>(null) }
    var log by remember { mutableStateOf<String?>(null) }

    NLCard(title = "MASQUE (usque)") {
        SettingSwitch(title=L(isFa,"الزام تبادل کلید ترکیبی ML-KEM","Require hybrid ML-KEM"),
            checked=settings.masqueRequirePq, onCheckedChange={ v -> store.updateSettings { it.copy(masqueRequirePq=v) } })
        SettingSwitch(title=L(isFa,"اتصال مجدد حتی در حالت بیکار","Reconnect even while idle"),
            checked=settings.masqueAlwaysReconnect, onCheckedChange={ v -> store.updateSettings { it.copy(masqueAlwaysReconnect=v) } })
        Spacer(modifier = Modifier.height(NL.space8))
        ChoiceChips(
            options = listOf("H3" to "H3 (QUIC)", "H2" to "H2 (TCP/TLS)"),
            selected = if (settings.masqueTransport == "H2") "H2" else "H3",
            onSelected = { transport -> store.updateSettings { it.copy(masqueTransport = transport) } }
        )
        Spacer(modifier = Modifier.height(NL.space8))
        SavedTextField(
            fieldKey = "masqueSni",
            label = "SNI",
            initial = settings.masqueSni,
            isFa = isFa,
            validate = { value ->
                if (!value.contains(' ') && !value.contains('/')) null
                else L(isFa, "فقط یک نام میزبان.", "One host name only.")
            },
            onSave = { value -> store.updateSettings { it.copy(masqueSni = value) } }
        )
        Spacer(modifier = Modifier.height(NL.space8))
        SavedIntField(
            fieldKey = "masqueConnectPort",
            label = L(isFa, "پورت اتصال", "Connect port"),
            initial = settings.masqueConnectPort,
            range = 1..65535,
            isFa = isFa,
            onSave = { value -> store.updateSettings { it.copy(masqueConnectPort = value) } }
        )
        Spacer(modifier = Modifier.height(NL.space12))
        Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = consent, onCheckedChange = { consent = it })
            Text(
                L(
                    isFa,
                    "با شرایط Cloudflare موافقم.", "I agree to Cloudflare's terms."
                ),
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.weight(1f)
            )
        }
        Spacer(modifier = Modifier.height(NL.space8))
        Button(
            enabled = consent && !busy,
            onClick = start@{
                if(busy) return@start
                busy = true
                message = null
                log = null
                scope.launch {
                    val current = store.settings.value
                    val result = AccountGenerators.generateMasqueAccount(
                        context.applicationContext,
                        transport = current.masqueTransport,
                        sni = current.masqueSni,
                        connectPort = current.masqueConnectPort
                    )
                    result.fold(
                        onSuccess = { registration ->
                            val profileId = UUID.randomUUID().toString()
                            store.addProfile(
                                ProfileConfig(
                                    id = profileId,
                                    name = nextConfigName(profiles,isFa),
                                    group = "MASQUE",
                                    kind = ProfileKind.MASQUE,
                                    preferredEngine = EngineType.MASQUE,
                                    rawConfig = registration.rawConfig,
                                    masqueConfig = registration.metadata
                                )
                            )
                            // The stored profile is the only copy once the
                            // write is read back; the registration directory
                            // with the same secret does not stay behind.
                            if (store.profiles.value.any { it.id == profileId }) {
                                store.selectProfile(profileId)
                                runCatching { File(registration.configPath).parentFile?.deleteRecursively() }
                            }
                            message = if(store.selectedProfileId.value!=profileId)
                                L(isFa,"ذخیره یا انتخاب حساب ناموفق بود.","Could not save or select account.")
                            else L(
                                isFa,
                                "حساب MASQUE ذخیره شد: ${registration.metadata.endpointHost}:${registration.metadata.connectPort}",
                                "MASQUE account saved: ${registration.metadata.endpointHost}:${registration.metadata.connectPort}"
                            )
                            log = registration.log.ifBlank { null }
                        },
                        onFailure = { error ->
                            message = L(isFa, "ثبت‌نام انجام نشد.", "Registration did not succeed.")
                            log = error.message ?: error.javaClass.simpleName
                        }
                    )
                    busy = false
                }
            },
            modifier = Modifier.fillMaxWidth().heightIn(min = 52.dp)
        ) {
            Text(
                if (busy) L(isFa, "در حال ثبت‌نام…", "Registering…")
                else L(isFa, "ساخت حساب", "Create account")
            )
        }
        if (message != null) {
            Spacer(modifier = Modifier.height(NL.space8))
            SignalNote(message.orEmpty()) { message=null }
        }
        if (log != null) {
            Spacer(modifier = Modifier.height(NL.space8))
            Text(L(isFa, "لاگ", "Log"), style = MaterialTheme.typography.titleSmall)
            Text(log!!, style = MonoSmallStyle)
        }
    }

    val accounts = profiles.filter { it.preferredEngine == EngineType.MASQUE }
    NLCard(title = L(isFa, "حساب‌های ذخیره‌شده", "Saved accounts")) {
        if (accounts.isEmpty()) {
            Text(L(isFa, "حساب MASQUE ندارید.", "No MASQUE account yet."), style = MaterialTheme.typography.bodyMedium)
        } else {
            accounts.forEach { profile ->
                Text(profile.label, style = MaterialTheme.typography.titleSmall)
                profile.masqueConfig?.let { meta ->
                    Text(
                        "${meta.transport} · ${meta.endpointHost}:${meta.connectPort} · ${meta.tunnelIpv4}" +
                            if (meta.sni.isNotBlank()) " · SNI ${meta.sni}" else "",
                        style = MonoSmallStyle,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
internal fun WireGuardSettings(store: NightLineStore, settings: AppSettings) {
    val isFa = settings.isPersian
    var ini by remember { mutableStateOf("") }
    var message by remember { mutableStateOf<String?>(null) }
    var name by remember { mutableStateOf("WireGuard") }
    var privateKey by remember { mutableStateOf("") }
    var publicKey by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }
    var endpoint by remember { mutableStateOf("") }
    var allowedIps by remember { mutableStateOf("0.0.0.0/0") }
    var dns by remember { mutableStateOf("") }
    var mtu by remember { mutableStateOf("1280") }
    var keepalive by remember { mutableStateOf("25") }

    NLCard(title = L(isFa, "وارد کردن INI", "Import an INI")) {
        Spacer(modifier = Modifier.height(NL.space8))
        OutlinedTextField(
            value = ini,
            onValueChange = { ini = it },
            label = { Text("[Interface] … [Peer]") },
            textStyle = MonoStyle,
            minLines = 6,
            maxLines = 12,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(NL.space8))
        Button(
            enabled = ini.isNotBlank(),
            onClick = {
                val count = store.importRawText(ini, "WireGuard")
                message = if (count > 0) {
                    L(isFa, "پروفایل ذخیره شد.", "Profile saved.")
                } else {
                    L(
                        isFa,
                        "قبول نشد.", "Refused."
                    )
                }
                if (count > 0) ini = ""
            },
            modifier = Modifier.fillMaxWidth().heightIn(min = 52.dp)
        ) { Text(L(isFa, "وارد کردن", "Import")) }
    }

    NLCard(
        title = L(isFa, "ساخت دستی", "Build by hand"),
    ) {
        val fields = listOf(
            Triple(L(isFa, "نام", "Name"), name) { value: String -> name = value },
            Triple("PrivateKey", privateKey) { value: String -> privateKey = value },
            Triple("PublicKey", publicKey) { value: String -> publicKey = value },
            Triple("Address", address) { value: String -> address = value },
            Triple("Endpoint", endpoint) { value: String -> endpoint = value },
            Triple("AllowedIPs", allowedIps) { value: String -> allowedIps = value },
            Triple("DNS", dns) { value: String -> dns = value },
            Triple("MTU", mtu) { value: String -> mtu = value },
            Triple("PersistentKeepalive", keepalive) { value: String -> keepalive = value }
        )
        fields.forEach { (label, value, onChange) ->
            OutlinedTextField(
                value = value,
                onValueChange = { onChange(it.replace("\n", "").replace("\r", "")) },
                label = { Text(label) },
                textStyle = MonoStyle,
                singleLine = true,
                visualTransformation = if (label == "PrivateKey") PasswordVisualTransformation()
                else VisualTransformation.None,
                modifier = Modifier.fillMaxWidth().padding(vertical = NL.space4)
            )
        }
        Spacer(modifier = Modifier.height(NL.space8))
        Button(
            onClick = {
                val cleanMtu = mtu.toIntOrNull()?.coerceIn(576, 9000)
                val cleanKeepalive = keepalive.toIntOrNull()?.coerceIn(0, 65535)
                if (cleanMtu == null || cleanKeepalive == null) {
                    message = L(isFa, "MTU و keepalive باید عدد باشند.", "MTU and keepalive must be numbers.")
                } else {
                    val text = buildString {
                        appendLine("[Interface]")
                        appendLine("Name = ${name.trim().ifBlank { "WireGuard" }}")
                        appendLine("PrivateKey = ${privateKey.trim()}")
                        appendLine("Address = ${address.trim()}")
                        if (dns.isNotBlank()) appendLine("DNS = ${dns.trim()}")
                        appendLine("MTU = $cleanMtu")
                        appendLine()
                        appendLine("[Peer]")
                        appendLine("PublicKey = ${publicKey.trim()}")
                        appendLine("Endpoint = ${endpoint.trim()}")
                        appendLine("AllowedIPs = ${allowedIps.trim().ifBlank { "0.0.0.0/0" }}")
                        appendLine("PersistentKeepalive = $cleanKeepalive")
                    }
                    val count = store.importRawText(text, "WireGuard")
                    message = if (count > 0) {
                        L(isFa, "پروفایل ذخیره شد.", "Profile saved.")
                    } else {
                        L(
                            isFa,
                            "قبول نشد.", "Refused."
                        )
                    }
                    if (count > 0) privateKey = ""
                }
            },
            modifier = Modifier.fillMaxWidth().heightIn(min = 52.dp)
        ) { Text(L(isFa, "ساخت و ذخیره", "Build and save")) }
        if (message != null) {
            Spacer(modifier = Modifier.height(NL.space8))
            SignalNote(message.orEmpty()) { message=null }
        }
    }
}

/**
 * The user's own endpoints only: at most 32 host:port pairs they typed, one
 * TCP connect each. A TCP answer is not a working node, so an endpoint can be
 * applied only after this exact config passed a real tunnel test through it.
 */
@Composable
internal fun EndpointSettings(
    store: NightLineStore,
    settings: AppSettings,
    engineManager: MultiCoreEngineManager
) {
    val isFa = settings.isPersian
    val scope = rememberCoroutineScope()
    val profiles by store.profiles.collectAsState()
    val compatible = profiles.filter { UniversalConfigParser.isCdnCompatible(it) }
    var selectedId by remember { mutableStateOf<String?>(null) }
    var input by remember { mutableStateOf("") }
    var results by remember { mutableStateOf<List<NodeAnalyzer.EndpointCheckResult>>(emptyList()) }
    var verified by remember { mutableStateOf<ProfileConfig?>(null) }
    var verifiedDelay by remember { mutableStateOf<Int?>(null) }
    var message by remember { mutableStateOf<String?>(null) }
    var busy by remember { mutableStateOf(false) }
    val profile = compatible.find { it.id == selectedId } ?: compatible.firstOrNull()

    NLCard(title = L(isFa, "اندپوینت‌ها", "Endpoints")) {
        Spacer(modifier = Modifier.height(NL.space8))
        if (compatible.isEmpty()) {
            Text(
                L(
                    isFa,
                    "نود سازگار نیست.", "No compatible node."
                ),
                style = MaterialTheme.typography.bodyMedium
            )
        } else {
            ChoiceChips(
                options = compatible.map { it.id to it.label },
                selected = profile?.id.orEmpty(),
                onSelected = { selectedId = it; verified = null; verifiedDelay = null }
            )
            Spacer(modifier = Modifier.height(NL.space8))
            OutlinedTextField(
                value = input,
                onValueChange = { input = it },
                label = { Text("host:port") },
                textStyle = MonoStyle,
                minLines = 3,
                maxLines = 8,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(NL.space8))
            Button(
                enabled = !busy && input.isNotBlank(),
                onClick = {
                    busy = true
                    verified = null
                    verifiedDelay = null
                    scope.launch {
                        results = NodeAnalyzer.checkUserEndpoints(
                            input.lines().map { it.trim() }.filter { it.isNotEmpty() }
                        )
                        message = if (results.isEmpty()) {
                            L(isFa, "host:port معتبری نبود.", "No valid host:port pair.")
                        } else {
                            L(isFa, "${results.size} اندپوینت چک شد.", "Checked ${results.size} endpoint(s).")
                        }
                        busy = false
                    }
                },
                modifier = Modifier.fillMaxWidth().heightIn(min = 52.dp)
            ) { Text(if (busy) L(isFa, "در حال چک…", "Checking…") else L(isFa, "چک TCP", "TCP check")) }
        }
        if (message != null) {
            Spacer(modifier = Modifier.height(NL.space8))
            SignalNote(message.orEmpty()) { message=null }
        }
    }

    if (results.isNotEmpty() && profile != null) {
        NLCard(title = L(isFa, "نتیجه‌ها", "Results")) {
            results.forEach { result ->
                Row(
                    modifier = Modifier.fillMaxWidth().heightIn(min = NL.touch),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f).padding(end = NL.space8)) {
                        Text(
                            result.endpoint,
                            style = MonoStyle,
                            maxLines = 1,
                            softWrap = false,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            if (result.reachable) "TCP ${result.tcpMs} ms" else "FAIL · ${result.error ?: "--"}",
                            style = MonoSmallStyle,
                            color = if (result.reachable) LocalStatusColors.current.success
                            else MaterialTheme.colorScheme.error
                        )
                    }
                    if (result.reachable) {
                        OutlinedButton(
                            enabled = !busy,
                            onClick = {
                                val candidate = UniversalConfigParser.withUserEndpoint(profile, result.endpoint)
                                if (candidate == null) {
                                    message = L(
                                        isFa,
                                        "قبول نشد.", "Refused."
                                    )
                                } else {
                                    busy = true
                                    scope.launch {
                                        val current = store.settings.value
                                        val port = withContext(Dispatchers.IO) { findFreeTestPort(current.socksPort) }
                                        val options = current.toRuntimeOptions()
                                        val delay = if (port == null) -1 else {
                                            engineManager.testProfile(candidate, options, port) { testPort ->
                                                NodeAnalyzer.measureRealHttp204Delay(testPort, options.realDelayUrl,options.probeMs,options.probeSamples)
                                            }
                                        }
                                        if (delay > 0) {
                                            verified = candidate.copy(
                                                lastPingMs = delay,
                                                lastTestedMillis = System.currentTimeMillis(),
                                                successCount = candidate.successCount + 1
                                            )
                                            verifiedDelay = delay
                                            message = L(
                                                isFa,
                                                "$delay ms", "$delay ms"
                                            )
                                        } else {
                                            verified = null
                                            verifiedDelay = null
                                            message = L(
                                                isFa,
                                                "تونل کار نکرد.", "Tunnel failed."
                                            )
                                        }
                                        busy = false
                                    }
                                }
                            },
                            modifier = Modifier.heightIn(min = NL.touch)
                        ) { Text(L(isFa, "تست واقعی", "Real test")) }
                    }
                }
            }
            val ready = verified
            if (ready != null) {
                Spacer(modifier = Modifier.height(NL.space8))
                Button(
                    onClick = {
                        message = if (store.updateProfile(ready)) {
                            L(
                                isFa,
                                "اندپوینت اعمال شد (${verifiedDelay ?: "--"} ms).",
                                "Endpoint applied (${verifiedDelay ?: "--"} ms)."
                            )
                        } else {
                            L(isFa, "نود دیگر وجود ندارد.", "The node no longer exists.")
                        }
                        verified = null
                        verifiedDelay = null
                    },
                    modifier = Modifier.fillMaxWidth().heightIn(min = 52.dp)
                ) { Text(L(isFa, "اعمال", "Apply")) }
            }
        }
    }
}

/**
 * One draft option field for a profile being created here. Nothing is saved
 * by typing: the profile button below validates every field through
 * ProfileOptionRules and stores them together, or stores nothing.
 */
@Composable
private fun ProfileOptionField(
    label: String,
    value: String,
    helper: String? = null,
    numeric: Boolean = false,
    secret: Boolean = false,
    onChange: (String) -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        OutlinedTextField(
            value = value,
            onValueChange = { entered ->
                val oneLine = entered.replace("\n", "").replace("\r", "")
                onChange(if (numeric) oneLine.filter { it.isDigit() }.take(9) else oneLine)
            },
            label = { Text(label) },
            singleLine = true,
            textStyle = MonoStyle,
            visualTransformation = if (secret) PasswordVisualTransformation() else VisualTransformation.None,
            keyboardOptions = if (numeric) KeyboardOptions(keyboardType = KeyboardType.Number)
            else KeyboardOptions.Default,
            modifier = Modifier.fillMaxWidth()
        )
        if (helper != null) {
            Text(
                helper,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Spacer(modifier = Modifier.height(NL.space8))
    }
}

@Composable
internal fun TorAetherSettings(store: NightLineStore, settings: AppSettings, aetherOnly:Boolean=false) {
    val isFa = settings.isPersian
    var section by androidx.compose.runtime.saveable.rememberSaveable(aetherOnly) { mutableStateOf(if(aetherOnly) "aether" else "tor") }
    val modes=buildList {
        add("tor" to L(isFa,"مستقیم","Direct"))
        if(Build.VERSION.SDK_INT>=29) add("bridge" to L(isFa,"با پل","Use bridges"))
    }
    if(!aetherOnly && modes.size>1) ChoiceChips(modes,section) { section=it }
    if(section=="bridge") ManagedProfiles(store,isFa,"tor")
    val profiles by store.profiles.collectAsState()
    var exitCountry by remember { mutableStateOf("") }
    var minutes by remember { mutableStateOf("10") }
    var isolated by remember { mutableStateOf(false) }
    var isolatePort by remember { mutableStateOf(false) }
    var avoidDisk by remember { mutableStateOf(false) }
    var safeSocks by remember { mutableStateOf(false) }
    var v6 by remember { mutableStateOf(false) }
    var protocol by remember { mutableStateOf("MASQUE") }
    var scan by remember { mutableStateOf("BALANCED") }
    var noize by remember { mutableStateOf("OFF") }
    var http2 by remember { mutableStateOf(false) }
    var fragment by remember { mutableStateOf(false) }
    var ipVersion by remember { mutableStateOf("AUTO") }
    var turboFirst by remember { mutableStateOf(true) }
    var quickReconnect by remember { mutableStateOf(true) }
    var manualEndpoint by remember { mutableStateOf("") }
    var echMode by remember { mutableStateOf("OFF") }
    var echConfig by remember { mutableStateOf("") }
    var keepalive by remember { mutableStateOf("0") }
    var validateSeconds by remember { mutableStateOf("0") }
    var reconnectSeconds by remember { mutableStateOf("0") }
    var noProfileRetry by remember { mutableStateOf(false) }
    var message by remember { mutableStateOf<String?>(null) }
    if(section=="tor") NLCard(title = L(isFa,"اتصال مستقیم","Direct connection")) {
        Spacer(modifier = Modifier.height(NL.space8))
        CountryMenu(isFa,exitCountry) { exitCountry=it; message=null }
        Text(L(isFa,"عمر مدار، دقیقه","Circuit lifetime, minutes"))
        ChoiceChips(listOf("5","10","20","30").map { it to it },minutes) { minutes=it }
        SettingSwitch(title=L(isFa,"مدار جدا برای هر مقصد","Separate circuit per address"),checked=isolated,onCheckedChange={isolated=it})
        SettingSwitch(title=L(isFa,"مدار جدا برای هر پورت","Separate circuit per port"),checked=isolatePort,onCheckedChange={isolatePort=it})
        SettingSwitch(title=L(isFa,"کاهش نوشتن روی حافظه","Reduce disk writes"),checked=avoidDisk,onCheckedChange={avoidDisk=it})
        SettingSwitch(title=L(isFa,"رد درخواست‌های SOCKS با DNS محلی","Reject SOCKS requests with local DNS"),checked=safeSocks,onCheckedChange={safeSocks=it})
        FilterChip(v6,{ v6=!v6 },label={Text("IPv6")})
        Spacer(modifier = Modifier.height(NL.space8))
        Button(
            onClick = {
                val cc = exitCountry.trim().lowercase()
                if (cc.isNotEmpty() && (cc.uppercase() !in java.util.Locale.getISOCountries() && cc != "xk")) {
                    message = L(isFa, "کشور باید دو حرف باشد.", "The country must be two letters.")
                } else {
                    val opts=TorConfig(cc,minutes.toInt(),isolated,v6,isolatePort,avoidDisk,safeSocks)
                    val prior=profiles.find { it.kind==ProfileKind.TOR && it.tor==opts }
                    val id=prior?.id ?: UUID.randomUUID().toString()
                    if(prior==null) store.addProfile(
                        ProfileConfig(
                            id = id,
                            name = "Tor · "+cc.uppercase().ifEmpty { "Auto" },
                            group = "Tor",
                            kind = ProfileKind.TOR,
                            preferredEngine = EngineType.TOR,
                            rawConfig = "tor://direct" + if (cc.isEmpty()) "" else "?exit=$cc",
                            tor = TorConfig(cc,minutes.toInt(),isolated,v6,isolatePort,avoidDisk,safeSocks)
                        )
                    )
                    store.selectProfile(id)
                    message = if(store.selectedProfileId.value==id) L(isFa,"تور انتخاب شد.","Tor selected.") else L(isFa,"ذخیره نشد.","Save failed.")
                }
            },
            modifier = Modifier.fillMaxWidth().heightIn(min = 52.dp)
        ) { Text(L(isFa, "ساخت پروفایل Tor", "Create a Tor profile")) }
        profiles.filter { it.kind == ProfileKind.TOR }.forEach { node -> OutlinedButton(onClick={store.selectProfile(node.id)}) { Text(node.label+" · "+(node.tor?.exitCountry?.uppercase()?.ifEmpty { "Auto" } ?: "Auto")+" · "+(node.tor?.circuitMinutes ?: 10)+"m") } }
    }
    if(section=="aether") NLCard(title = "Aether") {
        Spacer(modifier = Modifier.height(NL.space8))
        Text(L(isFa, "پروتکل", "Protocol"), style = MaterialTheme.typography.titleSmall)
        ChoiceChips(
            options = listOf("MASQUE" to "MASQUE", "WG" to "WireGuard", "GOOL" to "Gool", "GOOL_CLASSIC" to "Gool classic", "MIM" to "MASQUE x2"),
            selected = protocol, onSelected = { protocol = it }
        )
        Text(L(isFa, "حالت اسکن", "Scan mode"), style = MaterialTheme.typography.titleSmall)
        ChoiceChips(
            options = listOf("TURBO", "BALANCED", "THOROUGH", "STEALTH", "IRONCLAD").map { it to it.lowercase() },
            selected = scan, onSelected = { scan = it }
        )
        Text("Noize", style = MaterialTheme.typography.titleSmall)
        ChoiceChips(
            options = listOf("OFF", "LIGHT", "FIREWALL", "BALANCED", "GFW", "AGGRESSIVE").map { it to it.lowercase() },
            selected = noize, onSelected = { noize = it }
        )
        SettingSwitch(
            title = "MASQUE HTTP/2",
            checked = http2, onCheckedChange = { http2 = it }
        )
        SettingSwitch(
            title = "Fragment",
            checked = fragment, onCheckedChange = { fragment = it }
        )
        Text(L(isFa, "نسخهٔ IP", "IP version"), style = MaterialTheme.typography.titleSmall)
        ChoiceChips(
            options = listOf(
                "AUTO" to L(isFa, "خودکار", "Auto"),
                "IPV4" to "IPv4",
                "IPV6" to "IPv6",
                "DUAL" to L(isFa, "هر دو", "Dual")
            ),
            selected = ipVersion, onSelected = { ipVersion = it; message = null }
        )
        Spacer(modifier = Modifier.height(NL.space8))
        if(scan=="BALANCED" && manualEndpoint.isBlank()) SettingSwitch(
            title=L(isFa,"شروع سریع، سپس حالت متعادل پس از ۱۸ ثانیه","Try Turbo for 18 s before Balanced"),
            checked=turboFirst,onCheckedChange={turboFirst=it})
        SettingSwitch(
            title = L(isFa, "اتصال دوبارهٔ سریع", "Quick reconnect"),
            checked = quickReconnect,
            onCheckedChange = { quickReconnect = it; message = null }
        )
        ProfileOptionField(
            label = L(isFa, "اندپوینت دستی یا خالی", "Manual endpoint or blank"),
            value = manualEndpoint,
            onChange = { manualEndpoint = it; message = null }
        )
        Text("ECH", style = MaterialTheme.typography.titleSmall)
        ChoiceChips(
            options = listOf(
                "OFF" to L(isFa, "خاموش", "Off"),
                "AUTO" to "auto",
                "CONFIG" to L(isFa, "کانفیگ خودتان", "Your config")
            ),
            selected = echMode, onSelected = { echMode = it; message = null }
        )
        if (echMode == "CONFIG") {
            ProfileOptionField(
                label = L(isFa, "کانفیگ ECH", "ECH config"),
                value = echConfig,
                onChange = { echConfig = it; message = null }
            )
        }
        ProfileOptionField(
            label = "Keepalive (s)",
            value = keepalive,
            numeric = true,
            onChange = { keepalive = it; message = null }
        )
        ProfileOptionField(
            label = L(isFa, "مهلت راستی‌آزمایی (ثانیه)", "Validate seconds"),
            value = validateSeconds,
            numeric = true,
            onChange = { validateSeconds = it; message = null }
        )
        ProfileOptionField(
            label = L(isFa, "تأخیر اتصال دوباره (ثانیه)", "Reconnect seconds"),
            value = reconnectSeconds,
            numeric = true,
            onChange = { reconnectSeconds = it; message = null }
        )
        SettingSwitch(
            title = L(isFa, "بدون تلاش دوبارهٔ پروفایل", "No profile retry"),
            checked = noProfileRetry,
            onCheckedChange = { noProfileRetry = it; message = null }
        )
        Button(
            enabled = Build.VERSION.SDK_INT >= 26,
            onClick = {
                val seconds = listOf(keepalive, validateSeconds, reconnectSeconds)
                    .map { it.toIntOrNull() }
                val options = if (seconds.any { it == null }) null else {
                    ProfileOptionRules.normalizedAether(
                        AetherConfig(
                            protocol = protocol,
                            scanMode = scan,
                            http2 = http2,
                            noize = noize,
                            fragment = fragment,
                            ipVersion = ipVersion,
                            turboFirst=turboFirst,
                            quickReconnect = quickReconnect,
                            manualEndpoint = manualEndpoint,
                            echMode = echMode,
                            echConfig = echConfig,
                            keepaliveSeconds = seconds[0] ?: 0,
                            validateSeconds = seconds[1] ?: 0,
                            reconnectSeconds = seconds[2] ?: 0,
                            noProfileRetry = noProfileRetry
                        )
                    )
                }
                if (options == null) {
                    message = L(
                        isFa,
                        "تنظیم‌ها قبول نشدند.", "Options refused."
                    )
                } else {
                    val prior=profiles.find { it.preferredEngine==EngineType.AETHER && it.aether==options }
                    val profileId = prior?.id ?: UUID.randomUUID().toString()
                    if(prior==null) store.addProfile(
                        ProfileConfig(
                            id = profileId,
                            name = "Aether · "+options.protocol+" · "+options.manualEndpoint.ifBlank { options.scanMode },
                            group = "Aether",
                            kind = ProfileKind.AETHER,
                            preferredEngine = EngineType.AETHER,
                            // The marker keeps its original five options, so
                            // older backups and profiles still parse; every
                            // typed option lives in the aether block beside it.
                            rawConfig = "aether://${options.protocol}?scan=${options.scanMode}" +
                                "&noize=${options.noize}&h2=${options.http2}&fragment=${options.fragment}",
                            aether = options
                        )
                    )
                    message = if (store.profiles.value.any { it.id == profileId && it.aether == options }) {
                        store.selectProfile(profileId)
                        L(isFa,"پروفایل Aether انتخاب شد.","Aether profile selected.")
                    } else {
                        L(isFa, "ذخیره انجام نشد؛ دوباره امتحان کنید.", "The profile was not stored; try again.")
                    }
                }
            },
            modifier = Modifier.fillMaxWidth().heightIn(min = 52.dp)
        ) {
            Text(
                if (Build.VERSION.SDK_INT >= 26) L(isFa, "ساخت پروفایل Aether", "Create an Aether profile")
                else L(isFa, "Aether اندروید ۸ به بالا می‌خواهد", "Aether needs Android 8 or newer")
            )
        }
        profiles.filter { it.kind == ProfileKind.AETHER }.forEach { profile ->
            // Shape only; never the manual endpoint or the ECH config.
            val detail = profile.aether?.let {
                " · ${it.ipVersion}" + if (it.manualEndpoint.isEmpty()) " · ${it.scanMode}" else " · manual"
            }.orEmpty()
            OutlinedButton(onClick={store.selectProfile(profile.id)}) { Text(profile.label+" · "+nodeDescriptor(profile,isFa)+detail) }
        }
    }
    if (message != null) SignalNote(message.orEmpty()) { message=null }
}

// Build revisions from the pinned workflow. Reading this list must never
// load JNI libraries or start a subprocess in the application process.
internal fun bundledCoreInfo(nativeDir: String?, fa: Boolean): List<String> {
    val components = listOf(
        "Xray" to "libxray.so",
        "sing-box" to "libsingbox.so",
        "MASQUE · usque" to "libusque.so",
        "Tor" to "libtor.so",
        "Aether" to "libaether.so",
        "WARP" to "libpatt.so",
        "Firefox VPN" to "libfox.so",
        "VEC / OOB" to "libalan-oob.so",
        "Public VPN" to "libfree.so",
        "Concord" to "libconcord.so",
        "Lyrebird" to "liblyrebird.so",
        "Psiphon CLI" to "libpsiphon-tunnel-core.so",
        "Psiphon" to "libgojni.so",
        "AmneziaWG" to "libnightline-awg.so",
        "hev" to "libhev-socks5-tunnel.so",
        "tun2socks" to "libnightline-tun2socks.so"
    )
    return components.map { (title, file) ->
        val installed = !nativeDir.isNullOrBlank() && runCatching {
            File(nativeDir, file).let { binary ->
                binary.isFile && binary.length() >= 52L && binary.inputStream().use { input ->
                    input.read() == 0x7f && input.read() == 69 && input.read() == 76 && input.read() == 70
                }
            }
        }.getOrDefault(false)
        "$title · " + if (installed) L(fa,"موجود","Installed") else L(fa, "در دسترس نیست", "Unavailable")
    }
}

@Composable
internal fun EngineSettings(settings: AppSettings) {
    val isFa = settings.isPersian
    val nativeDir = LocalContext.current.applicationInfo?.nativeLibraryDir
    var lines by remember(nativeDir, isFa) { mutableStateOf<List<String>?>(null) }
    LaunchedEffect(nativeDir, isFa) {
        lines = withContext(Dispatchers.IO) { bundledCoreInfo(nativeDir, isFa) }
    }
    CoreUpdates(isFa)
    NLCard(title=L(isFa,"وضعیت نصب","Installation status"),
        subtitle="Android ${Build.VERSION.RELEASE}   ·   API ${Build.VERSION.SDK_INT}   ·   ${Build.SUPPORTED_ABIS.firstOrNull().orEmpty()}") {
        val current=lines
        if(current==null) androidx.compose.material3.LinearProgressIndicator(Modifier.fillMaxWidth())
        else current.forEachIndexed { index,line ->
            if(index>0) androidx.compose.material3.HorizontalDivider(color=MaterialTheme.colorScheme.outlineVariant.copy(.45f))
            val status=line.substringAfterLast(" · ")
            val installed=status==L(isFa,"موجود","Installed")
            Row(Modifier.fillMaxWidth().padding(vertical=7.dp),verticalAlignment=Alignment.CenterVertically) {
                Text(line.substringBeforeLast(" · "),style=MaterialTheme.typography.titleSmall,modifier=Modifier.weight(1f))
                androidx.compose.material3.Surface(shape=MaterialTheme.shapes.small,
                    color=if(installed) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.errorContainer) {
                    Text((if(installed) "✓  " else "!  ")+status,style=MaterialTheme.typography.labelMedium,
                        modifier=Modifier.padding(horizontal=9.dp,vertical=4.dp))
                }
            }
        }
    }
}

@Composable
internal fun AboutSettings(settings: AppSettings) {
    val isFa = settings.isPersian
    NLCard {
        Text("NightLineNG", style = EnglishTitleStyle)
        Text(
            "v${BuildConfig.VERSION_NAME} · ${Build.SUPPORTED_ABIS.firstOrNull() ?: "--"}",
            style = MonoSmallStyle,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(modifier = Modifier.height(NL.space8))
        Text(L(isFa,"مدیریت پروکسی‌ها، اشتراک‌ها و اتصال VPN در اندروید","Manage proxies, subscriptions and VPN connections on Android."))
    }
    RepositoryButton(settings.reducedMotion,true)
    SoftwareLicenses(isFa)
}
