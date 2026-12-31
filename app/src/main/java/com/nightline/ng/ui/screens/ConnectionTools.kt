// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng.ui.screens

import android.app.ActivityManager
import android.content.Context
import android.net.*
import android.os.Build
import android.os.PowerManager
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
