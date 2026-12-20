package com.nightline.ng.ui.screens

import android.os.Build
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.nightline.ng.core.design.components.NLCard
import com.nightline.ng.data.store.NightLineStore
import com.nightline.ng.engines.api.*
import com.nightline.ng.engines.manager.PattRuntime
import java.util.Locale
import java.util.UUID
import kotlinx.coroutines.launch

@Composable
internal fun CountryMenu(fa:Boolean, selected:String, codes:List<String>?=null, choose:(String)->Unit) {
    var show by remember { mutableStateOf(false) }
    val names=remember(fa,codes) {
        val lang=if(fa) Locale("fa") else Locale.ENGLISH
        (codes ?: Locale.getISOCountries().toList()).distinct().associateWith {
            Locale("",it).getDisplayCountry(lang)
        }
    }
    val auto=L(fa,"انتخاب خودکار","Automatic")
    OutlinedButton(onClick={show=true}) {
        if(selected.isNotEmpty()) CountryBadge(selected)
        Text("  "+L(fa,"کشور خروجی","Exit country")+" · "+(names[selected] ?: auto))
    }
    if(show) {
        var q by remember { mutableStateOf("") }
        AlertDialog(onDismissRequest={show=false}, confirmButton={
            TextButton(onClick={show=false}) { Text(L(fa,"بستن","Close")) }
        }, text={
            Column {
                OutlinedTextField(q,{q=it},label={Text(L(fa,"نام یا کد کشور","Name or code"))}, singleLine=true)
                TextButton(onClick={choose(""); show=false}) { Text(auto) }
                LazyColumn(Modifier.heightIn(max=340.dp)) {
                    items(names.keys.filter { code ->
                        "$code ${names[code]} ${Locale("",code).getDisplayCountry(Locale.ENGLISH)}".contains(q.trim(),true)
                    }.sortedBy { names[it] },key={it}) { code ->
                        TextButton(onClick={choose(code);show=false}) {
                            CountryBadge(code)
                            Text("  ${names[code]} · $code")
                        }
                    }
                }
            }
        })
    }
}

@Composable
internal fun ManagedProfiles(store:NightLineStore,fa:Boolean,category:String) {
    val warp=category=="warp"
    val ps=category=="psiphon"
    val context=LocalContext.current.applicationContext
    val scope=rememberCoroutineScope()
    var mode by androidx.compose.runtime.saveable.rememberSaveable(category) { mutableStateOf(if(warp) "wg" else category) }
    var region by androidx.compose.runtime.saveable.rememberSaveable(mode) { mutableStateOf("") }
    var transport by androidx.compose.runtime.saveable.rememberSaveable(mode) { mutableStateOf("auto") }
    var bridges by androidx.compose.runtime.saveable.rememberSaveable(mode) { mutableStateOf("auto") }
    var expanded by androidx.compose.runtime.saveable.rememberSaveable(mode) { mutableStateOf(false) }
    var fast by androidx.compose.runtime.saveable.rememberSaveable(mode) { mutableStateOf(false) }
    var slow by androidx.compose.runtime.saveable.rememberSaveable(mode) { mutableStateOf(false) }
    var online by androidx.compose.runtime.saveable.rememberSaveable(mode) { mutableStateOf(false) }
    var alternate by androidx.compose.runtime.saveable.rememberSaveable(mode) { mutableStateOf(false) }
    var tactics by androidx.compose.runtime.saveable.rememberSaveable(mode) { mutableStateOf("auto") }
    var relay by androidx.compose.runtime.saveable.rememberSaveable(mode) { mutableStateOf("auto") }
    var limit by androidx.compose.runtime.saveable.rememberSaveable(mode) { mutableStateOf("180") }
    val saved by store.profiles.collectAsState()
    val chosen by store.selectedProfileId.collectAsState()
    var agree by remember { mutableStateOf(false) }
    var busy by remember { mutableStateOf(false) }
    var message by remember(mode,region,transport,bridges) { mutableStateOf("") }
    val regions=remember(ps) {
        if(ps) runCatching { context.assets.open("patt/regions.txt").bufferedReader().use { it.readLines() } }.getOrDefault(emptyList()) else null
    }
    NLCard(title=when { ps->"Psiphon"; warp->"WARP"; else->L(fa,"پل‌های Tor","Tor bridges") }) {
        if(ps) PsiphonIcon(Modifier.size(36.dp))
        if(Build.VERSION.SDK_INT<29) {
            Text(L(fa,"نیازمند اندروید ۱۰ یا بالاتر","Requires Android 10+"))
            return@NLCard
        }
        if(warp) ChoiceChips(PattRuntime.modes.drop(2).map { it to it.uppercase() },mode,!busy) { mode=it }
        if(warp) Text(L(fa,"کشور در WARP شرط پذیرش مسیر است و تضمین نمی‌شود. برای شروع خودکار را انتخاب کن.","A WARP region is a constraint, not a guaranteed location. Start with Auto."))
        if(ps || warp) CountryMenu(fa,region,regions) { region=it }
        if(ps || mode in listOf("masque","gool","mim")) {
            val choices=if(ps) listOf("auto","direct","cdn") else listOf("auto","h2","h3")
            ChoiceChips(choices.map { it to it.uppercase() },transport,!busy) { transport=it }
        }
        if(category=="tor") {
            Text(L(fa,"استفاده از پل","Bridge preference"))
            ChoiceChips(listOf("auto" to "Auto","first" to L(fa,"اول پل","Bridge first"),
                "never" to L(fa,"بدون پل","No bridges")),bridges) { bridges=it }
        }
        if(!warp) {
            TextButton(onClick={expanded=!expanded}) {
                Text(L(fa,"تنظیمات پیشرفته","Advanced settings")+if(expanded) " −" else " +")
            }
            if(expanded && ps) {
                SettingSwitch(title=L(fa,"تلاش سریع‌تر برای اتصال (Beast)","Aggressive establishment (Beast)"),checked=fast,onCheckedChange={fast=it})
                SettingSwitch(title=L(fa,"مهلت بیشتر در شبکهٔ کند","Allow slower networks"),checked=slow,onCheckedChange={slow=it})
                SettingSwitch(title=L(fa,"دریافت فهرست تازه هنگام اتصال","Fetch server list on connect"),checked=online,onCheckedChange={online=it})
                SettingSwitch(title=L(fa,"DNS جایگزین","Alternate DNS"),checked=alternate,onCheckedChange={alternate=it})
                Text(L(fa,"راهبردهای سرور","Server tactics"))
                ChoiceChips(listOf("auto" to "Auto","on" to "On","off" to "Off"),tactics) { tactics=it }
                Text(L(fa,"مهلت اتصال به ثانیه","Connection timeout in seconds"))
                ChoiceChips(listOf("90","180","300").map { it to it },limit) { limit=it }
            }
            if(expanded && !ps && bridges!="never") {
                Text(L(fa,"منبع پل","Bridge source"))
                ChoiceChips(listOf("auto" to "Auto","only" to "Relays","off" to "BridgeDB"),relay) { relay=it }
            }
            if(expanded) Text(L(fa,"برای پروکسی بالادستی از منوی نود، زنجیره را انتخاب کنید.","Choose Chain in the node menu to add an upstream proxy."))
        }
        if(warp) {
            Row {
                Checkbox(agree,{agree=it},enabled=!busy)
                Text(L(fa,"شرایط استفادهٔ Cloudflare WARP را می‌پذیرم.","I accept the Cloudflare WARP terms."))
            }
            OutlinedButton(enabled=agree && !busy,onClick={
                busy=true
                scope.launch {
                    try {
                        message=when(PattRuntime.register(context,mode)) {
                            "ok" -> L(fa,"کلیدها ثبت و ذخیره شدند.","Keys registered and saved.")
                            "rate" -> L(fa,"درخواست زیاد است. بعداً امتحان کنید.","Rate limited. Retry later.")
                            "tls" -> L(fa,"گواهی معتبر نیست. ساعت گوشی را بررسی کنید.","Check certificate and device clock.")
                            "denied" -> L(fa,"سرویس درخواست را رد کرد.","Request denied.")
                            "timeout" -> L(fa,"مهلت پاسخ تمام شد.","Registration timed out.")
                            "missing" -> L(fa,"کلید ناقص است. کلید قبلی حفظ شد.","Incomplete keys. Previous keys kept.")
                            else -> L(fa,"ثبت ناموفق بود. اتصال را بررسی کنید.","Registration failed. Check connectivity.")
                        }
                    } finally { busy=false }
                }
            }) { Text(if(busy) "…" else L(fa,"ثبت کلید","Register keys")) }
        }
        Button(enabled=!busy && (!warp || agree), onClick={
            val flags=listOf(fast,slow,online).joinToString("/") { if(it) "1" else "0" }
            val extra="$flags/$tactics/${if(bridges=="never") "auto" else relay}/$limit/${if(alternate) "alternate" else "auto"}"
            val raw="patt://$mode/${region.ifBlank { "auto" }}/$transport/$bridges"+if(warp || extra=="0/0/0/auto/auto/180/auto") "" else "?$extra"
            val old=store.profiles.value.firstOrNull { it.rawConfig==raw }
            val id=old?.id ?: UUID.randomUUID().toString()
            if(old==null) store.addProfile(ProfileConfig(id,nextConfigName(saved,fa),"Built-in",preferredEngine=EngineType.PATT,rawConfig=raw))
            store.selectProfile(id)
            message=if(store.selectedProfileId.value==id) L(fa,"انتخاب شد. از خانه متصل شوید.","Selected. Connect from Home.")
                else L(fa,"ذخیره نشد.","Could not save.")
        }) { Text(L(fa,"ذخیره و انتخاب","Save and select")) }
        if(message.isNotBlank()) Text(message)
        saved.filter { it.rawConfig.startsWith("patt://$mode/") }.forEach { p ->
            TextButton(onClick={store.selectProfile(p.id)}) {
                val detail=if('?' in p.rawConfig && PattRuntime.valid(p.rawConfig)) {
                    val o=PattRuntime.options(p.rawConfig)
                    if(ps) " · ${o[5]}s · ${o[3]}"+if(o[0]=="1") " · Beast" else "" else " · ${o[4]}"
                } else ""
                val cc=p.rawConfig.substringBefore('?').split('/').getOrNull(3)?.takeUnless { it=="auto" }
                Text((if(chosen==p.id) "✓ " else "")+p.label+" · "+nodeDescriptor(p,fa)+(cc?.let { " · $it" } ?: "")+detail)
            }
        }
    }
}
