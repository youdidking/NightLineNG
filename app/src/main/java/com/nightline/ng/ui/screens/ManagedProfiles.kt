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
internal fun ManagedProfiles(store:NightLineStore,fa:Boolean,category:String,easyConnect:(ProfileConfig)->Unit={}) {
    val warp=category=="warp"
    val ps=category=="psiphon"
    val context=LocalContext.current.applicationContext
    val scope=rememberCoroutineScope()
    var mode by androidx.compose.runtime.saveable.rememberSaveable(category) { mutableStateOf(if(warp) "wg" else category) }
    var region by androidx.compose.runtime.saveable.rememberSaveable(mode) { mutableStateOf("") }
    var transport by androidx.compose.runtime.saveable.rememberSaveable(mode) { mutableStateOf("auto") }
    var bridges by androidx.compose.runtime.saveable.rememberSaveable(mode) { mutableStateOf(if(category=="tor") "first" else "auto") }
    var expanded by androidx.compose.runtime.saveable.rememberSaveable(mode) { mutableStateOf(false) }
    var fast by androidx.compose.runtime.saveable.rememberSaveable(mode) { mutableStateOf(false) }
    var slow by androidx.compose.runtime.saveable.rememberSaveable(mode) { mutableStateOf(false) }
    var online by androidx.compose.runtime.saveable.rememberSaveable(mode) { mutableStateOf(false) }
    var alternate by androidx.compose.runtime.saveable.rememberSaveable(mode) { mutableStateOf(false) }
    var tactics by androidx.compose.runtime.saveable.rememberSaveable(mode) { mutableStateOf("auto") }
    var relay by androidx.compose.runtime.saveable.rememberSaveable(mode) { mutableStateOf("auto") }
    var limit by androidx.compose.runtime.saveable.rememberSaveable(mode) { mutableStateOf("180") }
    var custom by remember(mode) { mutableStateOf(RouteOptions()) }
    var fragment by remember(mode) { mutableStateOf(false) }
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
        if(ps || warp) CountryMenu(fa,region,regions) { if(!busy) region=it }
        if(ps || mode in listOf("masque","gool","mim")) {
            val choices=if(ps) listOf("auto","direct","cdn","conduit") else listOf("auto","h2","h3")
            ChoiceChips(choices.map { it to it.uppercase() },transport,!busy) { transport=it }
        }
        if(category=="tor") {
            BridgePicker(fa,custom.bridges,custom.bridgeSource) { lines,source ->
                custom=custom.copy(bridges=lines,bridgeSource=source)
            }
            OutlinedTextField(custom.bridges,{custom=custom.copy(bridges=it.take(4096),bridgeSource="")},
                label={Text(L(fa,"پل دستی، یک پل در هر خط","Custom bridges, one per line"))},
                modifier=Modifier.fillMaxWidth(),maxLines=5)
            if(custom.bridges.isNotEmpty() || custom.bridgeSource.isNotEmpty())
                TextButton(onClick={custom=RouteOptions()}) { Text(L(fa,"انتخاب خودکار پل","Automatic bridge selection")) }
        }
        Column {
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
            if(expanded && category=="tor" && bridges!="never") {
                Text(L(fa,"منبع پل","Bridge source"))
                ChoiceChips(listOf("auto" to "Auto","only" to "Relays","off" to "BridgeDB"),relay) { relay=it }
            }
            if(expanded && ps && transport in setOf("auto","cdn")) {
                SectionLabel(L(fa,"پیشنهادهای CDN · نیازمند تست","CDN candidates · untested"))
                CdnCatalog(fa,custom) { custom=it }
                ToolField("CDN IPv4",custom.cdnIp) { custom=custom.copy(cdnIp=it.trim()) }
                if(custom.cdnIp.isNotBlank() || custom.cdnGroup.isNotEmpty()) ToolField("CDN SNI",custom.sni) { custom=custom.copy(sni=it.trim()) }
            }
            if(expanded && warp) {
                Text(L(fa,"روش انتخاب مسیر","Route selection"))
                ChoiceChips(listOf("auto","turbo","balanced","thorough","verified","ironclad").map { it to it },custom.scan) { custom=custom.copy(scan=it) }
                Text(L(fa,"نسخهٔ IP","IP version"))
                ChoiceChips(listOf("auto","v4","v6","both").map { it to it },custom.family) { custom=custom.copy(family=it) }
                if(mode=="wg" || mode=="masque") ToolField(L(fa,"مقصد دستی IP:Port","Manual IP:Port"),custom.peer) { custom=custom.copy(peer=it.trim()) }
                if(mode in setOf("masque","gool","mim")) ToolField("MASQUE SNI",custom.sni) { custom=custom.copy(sni=it.trim()) }
                if(transport=="h2") {
                    SettingSwitch(title="TLS Fragment",checked=fragment,onCheckedChange={
                        fragment=it
                        if(it) custom=custom.copy(fragmentSize=custom.fragmentSize.ifEmpty { "16-32" },fragmentDelay=custom.fragmentDelay.ifEmpty { "2-10" })
                    })
                    if(fragment) {
                        ToolField(L(fa,"اندازه به بایت","Size in bytes"),custom.fragmentSize) { custom=custom.copy(fragmentSize=it.trim()) }
                        ToolField(L(fa,"تأخیر به میلی‌ثانیه","Delay in ms"),custom.fragmentDelay) { custom=custom.copy(fragmentDelay=it.trim()) }
                    }
                } else {
                    Text("Noise")
                    ChoiceChips(listOf("auto","off","light","firewall","balanced","gfw","aggressive").map { it to it },custom.noise) { custom=custom.copy(noise=it) }
                }
                SettingSwitch(title=L(fa,"اتصال مجدد سریع","Quick reconnect"),checked=custom.quick,onCheckedChange={ custom=custom.copy(quick=it) })
            }
            if(expanded) TextButton(onClick={
                custom=RouteOptions();fragment=false;fast=false;slow=false;online=false;alternate=false
                tactics="auto";relay="auto";limit="180"
            }) { Text(L(fa,"بازنشانی تنظیمات پیشرفته","Reset advanced settings")) }
            if(expanded && !warp) Text(L(fa,"برای پروکسی بالادستی از منوی نود، زنجیره را انتخاب کنید.","Choose Chain in the node menu to add an upstream proxy."))
        }
        if(warp) {
            Row {
                Checkbox(agree,{agree=it},enabled=!busy)
                Text(L(fa,"شرایط استفادهٔ Cloudflare WARP را می‌پذیرم.","I accept the Cloudflare WARP terms."))
            }
            if(mode=="wg" || mode=="masque") {
                WarpTest(fa,mode,transport,agree,region,busy,{busy=it}) { node,connect ->
                    val old=store.profiles.value.firstOrNull { it.rawConfig==node.rawConfig && it.routeOptions==node.routeOptions }
                    val picked=old ?: node
                    if(old==null) store.addProfile(picked)
                    store.selectProfile(picked.id)
                    if(store.selectedProfileId.value==picked.id) {
                        if(connect) easyConnect(picked) else message=L(fa,"مقصد ذخیره و انتخاب شد.","Endpoint saved and selected.")
                    } else message=L(fa,"ذخیره نشد.","Save failed.")
                }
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
            val extraOptions=when {
                warp -> custom.copy(
                    noise=if(transport=="h2") "auto" else custom.noise,
                    fragmentSize=if(transport=="h2" && fragment) custom.fragmentSize.ifEmpty { "16-32" } else "",
                    fragmentDelay=if(transport=="h2" && fragment) custom.fragmentDelay.ifEmpty { "2-10" } else "")
                ps && transport in setOf("auto","cdn") && (custom.cdnIp.isNotBlank() || custom.cdnGroup.isNotEmpty()) -> custom
                !ps && bridges!="never" -> custom.copy(bridges=custom.bridges.trim())
                else -> RouteOptions()
            }.takeUnless { it==RouteOptions() }
            if(runCatching { extraOptions?.arguments(mode,transport,bridges) }.isFailure) {
                message=L(fa,"آدرس، نام سرور، پل یا بازهٔ واردشده معتبر نیست.","Invalid address, server name, bridge or range.")
                return@Button
            }
            val old=store.profiles.value.firstOrNull { it.rawConfig==raw && it.routeOptions==extraOptions }
            val id=old?.id ?: UUID.randomUUID().toString()
            if(old==null) store.addProfile(ProfileConfig(id,mode.uppercase()+(extraOptions?.cdnGroup?.takeIf { it.isNotEmpty() }?.let { " · "+it } ?: "")+" · "+region.ifBlank { "Auto" }+" · "+(if(mode=="tor") bridges else transport).uppercase(),"Built-in",preferredEngine=EngineType.PATT,rawConfig=raw,routeOptions=extraOptions))
            store.selectProfile(id)
            message=if(store.selectedProfileId.value==id) L(fa,"انتخاب شد. از خانه متصل شوید.","Selected. Connect from Home.")
                else L(fa,"ذخیره نشد.","Could not save.")
        }) { Text(L(fa,"ذخیره و انتخاب","Save and select")) }
        if(message.isNotBlank()) SignalNote(message) { message="" }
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
