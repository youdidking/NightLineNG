package com.nightline.ng.ui.screens

import android.app.Activity
import android.app.ActivityManager
import android.content.Context
import android.net.*
import android.os.Build
import android.os.PowerManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.nightline.ng.core.design.components.NLCard
import com.nightline.ng.data.store.NightLineStore
import com.nightline.ng.engines.api.*
import com.nightline.ng.engines.manager.XrayGroup
import com.nightline.ng.engines.manager.ConfigCompiler
import kotlinx.coroutines.*
import java.util.UUID

@Composable
internal fun ToolField(label: String, value: String, secret: Boolean = false, change: (String)->Unit) {
    OutlinedTextField(value, { if (it.length <= 2048) change(it) }, Modifier.fillMaxWidth(),
        singleLine = true, label = { Text(label) },
        visualTransformation = if (secret) PasswordVisualTransformation() else VisualTransformation.None)
}

@Composable
internal fun GroupBuilder(store: NightLineStore, fa: Boolean) {
    val all by store.profiles.collectAsStateWithLifecycle()
    val available = remember(all) { all.filter(XrayGroup::eligible) }
    var selected by remember { mutableStateOf(listOf<String>()) }
    var mode by remember { mutableStateOf("roundRobin") }
    var title by remember { mutableStateOf("") }
    var query by remember { mutableStateOf("") }
    var page by remember(query) { mutableIntStateOf(0) }
    var message by remember { mutableStateOf("") }
    val results = remember(available, query) { available.filter { it.name.contains(query,true) || it.group.contains(query,true) } }
    val members = selected.mapNotNull { id -> available.firstOrNull { it.id == id } }
    NLCard(title = L(fa,"گروه اتصال Xray","Xray connection group")) {
        ChoiceChips(listOf("roundRobin" to L(fa,"نوبتی","Round robin"), "random" to L(fa,"تصادفی","Random"),
            "leastPing" to L(fa,"کمترین تأخیر","Least ping"), "leastLoad" to L(fa,"کمترین بار","Least load"),
            "chain" to L(fa,"زنجیره","Chain")),mode) { mode=it }
        Text(L(fa,"۲ تا ۸ پروفایل مستقل را به ترتیب انتخاب کن. یک کپی از تنظیمات فعلی ذخیره می‌شود.",
            "Choose 2–8 independent profiles in order. This saves a snapshot of their current settings."))
        if (mode in listOf("leastLoad","leastPing")) Text(L(fa,
            "در زمان اتصال، هسته هر دو دقیقه مسیرها را با www.gstatic.com می‌سنجد.",
            "While connected, the core probes www.gstatic.com every two minutes."))
        ToolField(L(fa,"نام گروه","Group name"),title) {title=it.take(80)}
        ToolField(L(fa,"جست‌وجوی سرورها","Filter servers"),query) {query=it}
        if (results.isEmpty()) Text(L(fa,"پروفایل Xray سازگار پیدا نشد.","No eligible Xray profiles."))
        for (item in results.drop(page * 8).take(8)) {
            val idx = selected.indexOf(item.id)
            TextButton(onClick = {
                selected = if (idx >= 0) selected - item.id else selected + item.id
                message=""
            }, enabled = idx >= 0 || selected.size < 8, modifier = Modifier.fillMaxWidth()) {
                Text((if (idx >= 0) "✓ ${idx+1} · " else "+ ") + item.label + " · " + item.group, maxLines=2)
            }
        }
        Row {
            TextButton(onClick={page--},enabled=page>0) { Text(L(fa,"قبلی","Previous")) }
            TextButton(onClick={page++},enabled=(page+1)*8 < results.size) { Text(L(fa,"بعدی","Next")) }
            TextButton(onClick={selected=emptyList()}) { Text(L(fa,"پاک کردن","Clear")) }
        }
        if (members.isNotEmpty()) Text(members.joinToString(" → ") { it.label })
        Button(enabled = members.size in 2..8 && members.size == selected.size, onClick = {
            message = if (runCatching {
                val node = ProfileConfig(UUID.randomUUID().toString(), title.trim().ifBlank { "Xray · $mode" },
                    "Xray",rawConfig=XrayGroup.encode(mode,members.map {it.rawConfig}))
                ConfigCompiler.compile(node, EngineType.XRAY)
                store.addProfile(node)
                store.profiles.value.any { it.id == node.id }
            }.getOrDefault(false)) L(fa,"در فهرست سرورها ذخیره شد.","Saved to servers.")
            else L(fa,"اعضا باید معتبر و متفاوت باشند.","Choose distinct valid members.")
        }) { Text(L(fa,"ذخیرهٔ پروفایل","Save profile")) }
        if (message.isNotEmpty()) SignalNote(message) { message="" }
    }
}

@Composable
internal fun DeviceHealth(fa: Boolean) {
    val ctx=LocalContext.current
    var refresh by remember { mutableIntStateOf(0) }
    val report=remember(refresh,fa) {
        val am=ctx.getSystemService(ActivityManager::class.java)
        val mem=ActivityManager.MemoryInfo().also { am.getMemoryInfo(it) }
        val power=ctx.getSystemService(PowerManager::class.java)
        val runtime=Runtime.getRuntime()
        val cm=ctx.getSystemService(ConnectivityManager::class.java)
        val net=cm.getNetworkCapabilities(cm.activeNetwork)
        val mib=1048576
        val battery=ctx.registerReceiver(null,android.content.IntentFilter(android.content.Intent.ACTION_BATTERY_CHANGED))
        val temperature=battery?.getIntExtra(android.os.BatteryManager.EXTRA_TEMPERATURE,-1000) ?: -1000
        listOf("Android ${Build.VERSION.RELEASE} · ${Build.SUPPORTED_ABIS.firstOrNull()}",
            "Native heap · ${android.os.Debug.getNativeHeapAllocatedSize()/mib} MiB",
            "Threads · ${Thread.activeCount()}",
            "Battery · "+(if(temperature> -1000) "${temperature/10.0} °C" else "—"),
            "CPU × ${runtime.availableProcessors()}",
            L(fa,"حافظهٔ آزاد","Available RAM")+" · ${mem.availMem/mib} / ${mem.totalMem/mib} MiB",
            L(fa,"حافظهٔ جاوا","Java heap")+" · ${(runtime.totalMemory()-runtime.freeMemory())/mib} / ${runtime.maxMemory()/mib} MiB",
            L(fa,"فضای آزاد","Disk available")+" · ${ctx.filesDir.usableSpace/mib} MiB",
            L(fa,"صرفه‌جویی باتری","Battery saver")+" · "+ if(power.isPowerSaveMode) L(fa,"فعال","On") else L(fa,"خاموش","Off"),
            L(fa,"اعتبارسنجی اینترنت اندروید","Android network validation")+" · "+
                if(net?.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED)==true) "✓" else "—")
    }
    NLCard(title=L(fa,"وضعیت دستگاه","Device health")) {
        report.forEach { Text(it) }
        val clipboard=androidx.compose.ui.platform.LocalClipboardManager.current
        TextButton(onClick={clipboard.setText(androidx.compose.ui.text.AnnotatedString(report.joinToString("\n")))}) {
            Text(L(fa,"کپی گزارش بدون آدرس و کلید","Copy report without addresses or keys"))
        }
        TextButton(onClick={refresh++}) { Text(L(fa,"به‌روز کردن","Refresh")) }
    }
}

@Composable
internal fun PlatformVpn(fa: Boolean, state: ConnectionState) {
    val context=LocalContext.current
    NLCard(title="Cisco Secure Client · AnyConnect") {
        var host by remember { mutableStateOf("") }
        var missing by remember { mutableStateOf(false) }
        Text(L(fa,"اتصال در کلاینت رسمی Cisco باز می‌شود. اطلاعات ورود را همان‌جا وارد کن.",
            "Connect in the official Cisco client. Enter credentials there."))
        ToolField("VPN gateway",host) {host=it.trim(); missing=false}
        val valid = runCatching {
            val u=java.net.URI("https://$host")
            !u.host.isNullOrBlank() && u.rawUserInfo==null && u.rawQuery==null && u.fragment==null &&
                u.rawPath.isEmpty() && (u.port==-1 || u.port in 1..65535)
        }.getOrDefault(false)
        OutlinedButton(enabled=valid && state in listOf(ConnectionState.DISCONNECTED,ConnectionState.ERROR),onClick={
            val link=android.net.Uri.Builder().scheme("anyconnect").authority("connect").appendQueryParameter("host",host).build()
            missing=runCatching {
                context.startActivity(android.content.Intent(android.content.Intent.ACTION_VIEW,link)
                    .setPackage("com.cisco.anyconnect.vpn.android.avf"))
            }.isFailure
        }) { Text(L(fa,"باز کردن در Cisco","Open in Cisco")) }
        if(missing) Text(L(fa,"کلاینت Cisco در دسترس نیست.","Cisco Secure Client is unavailable."))
    }
    NLCard(title="IKEv2 / IPsec") {
        if (Build.VERSION.SDK_INT >= 30 && context.packageManager.hasSystemFeature("android.software.ipsec_tunnels")) {
            Ikev2Controls(fa, state == ConnectionState.DISCONNECTED || state == ConnectionState.ERROR)
        } else Text(L(fa,"به اندروید ۱۱ و پشتیبانی IPsec نیاز دارد.","Requires Android 11 and IPsec support."))
        OutlinedButton(onClick={runCatching { context.startActivity(android.content.Intent(android.provider.Settings.ACTION_VPN_SETTINGS)) }}) {
            Text(L(fa,"تنظیمات VPN اندروید","Android VPN settings"))
        }
    }
}

@RequiresApi(30)
@Composable
private fun Ikev2Controls(fa: Boolean, idle: Boolean) {
    val manager=LocalContext.current.getSystemService(VpnManager::class.java) ?: return
    var server by remember { mutableStateOf("") }
    var identity by remember { mutableStateOf("") }
    var auth by remember { mutableStateOf("EAP") }
    var user by remember { mutableStateOf("") }
    var secret by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }
    var waiting by remember { mutableStateOf(false) }
    val failed=L(fa,"عملیات انجام نشد. تنظیمات و مجوز VPN را بررسی کن.","Check VPN settings and consent.")
    fun start() {
        result=runCatching {
            check(idle)
            if (Build.VERSION.SDK_INT >= 33) manager.startProvisionedVpnProfileSession()
            else @Suppress("DEPRECATION") manager.startProvisionedVpnProfile()
            L(fa,"درخواست اتصال به اندروید ارسال شد.","Connection requested from Android.")
        }.getOrDefault(failed)
    }
    val launcher=rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) {
        waiting=false
        if(it.resultCode == Activity.RESULT_OK) start() else result=L(fa,"مجوز داده نشد.","Permission denied.")
    }
    Text(L(fa,"اندروید این اتصال را مدیریت می‌کند. ذخیره، پروفایل سیستمی قبلی این برنامه را جایگزین می‌کند. وضعیت و قطع اتصال از همین صفحه یا تنظیمات سیستم در دسترس است.",
        "Android manages this tunnel separately. Saving replaces this app’s previous system profile. Manage it here or in system VPN settings."))
    ToolField(L(fa,"آدرس سرور","Server"),server) {server=it}
    ToolField("IKE ID",identity) {identity=it}
    ChoiceChips(listOf("EAP" to "EAP-MSCHAPv2","PSK" to "PSK"),auth) { auth=it; secret="" }
    if (auth=="EAP") ToolField(L(fa,"نام کاربری","Username"),user) {user=it}
    ToolField(if(auth=="EAP") L(fa,"رمز عبور","Password") else "PSK",secret,true) {secret=it}
    Button(enabled=idle && !waiting && server.isNotBlank() && identity.isNotBlank() && secret.isNotBlank() &&
        (auth=="PSK" || user.isNotBlank()),onClick={
        runCatching {
            val builder=Ikev2VpnProfile.Builder(server.trim(),identity.trim())
            if(auth=="EAP") builder.setAuthUsernamePassword(user,secret,null) else builder.setAuthPsk(secret.toByteArray())
            val consent=manager.provisionVpnProfile(builder.build())
            secret=""
            if (consent == null) start() else { waiting=true; launcher.launch(consent) }
        }.onFailure {waiting=false; result=failed}
    }) { Text(L(fa,"ذخیره و اتصال","Save and connect")) }
    if (!idle) Text(L(fa,"ابتدا اتصال فعال برنامه را قطع کن.","Stop the in-app session first."))
    Row {
        TextButton(enabled=idle && !waiting,onClick={start()}) { Text(L(fa,"اتصال مجدد","Reconnect")) }
        TextButton(enabled=idle && !waiting,onClick={
            result=runCatching {manager.stopProvisionedVpnProfile(); L(fa,"درخواست قطع ارسال شد.","Stop requested.")}.getOrDefault(failed)
        }) { Text(L(fa,"قطع","Stop")) }
        if(Build.VERSION.SDK_INT >= 33) TextButton(onClick={
            result=runCatching {
                when(manager.provisionedVpnProfileState?.state) {
                    VpnProfileState.STATE_CONNECTED -> L(fa,"متصل","Connected")
                    VpnProfileState.STATE_CONNECTING -> L(fa,"در حال اتصال","Connecting")
                    VpnProfileState.STATE_FAILED -> L(fa,"خطا","Failed")
                    else -> L(fa,"قطع","Disconnected")
                }
            }.getOrDefault(failed)
        }) { Text(L(fa,"وضعیت","Status")) }
    }
    var confirm by remember { mutableStateOf(false) }
    TextButton(enabled=idle && !waiting,onClick={confirm=true}) {Text(L(fa,"حذف پروفایل سیستمی","Delete system profile"))}
    if (confirm) AlertDialog(onDismissRequest={confirm=false},title={Text(L(fa,"پروفایل IKEv2 حذف شود؟","Delete IKEv2 profile?"))},
        confirmButton={TextButton(onClick={
            confirm=false
            result=runCatching {manager.deleteProvisionedVpnProfile(); L(fa,"حذف شد.","Deleted.")}.getOrDefault(failed)
        }) {Text(L(fa,"حذف","Delete"))}},
        dismissButton={TextButton(onClick={confirm=false}) {Text(L(fa,"لغو","Cancel"))}})
    if(result.isNotEmpty()) Text(result)
}
