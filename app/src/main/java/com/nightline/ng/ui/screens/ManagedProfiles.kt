// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng.ui.screens

import android.os.Build
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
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
                OutlinedTextField(q,{q=it},label={Text(L(fa,"نام یا کد کشور","Name or code"))}, singleLine=true,
                    modifier=Modifier.fillMaxWidth())
                OptionTiles(listOf("" to auto),selected,columns=1) { choose(it); show=false }
                LazyVerticalGrid(
                    columns=GridCells.Fixed(2),
                    modifier=Modifier.heightIn(max=380.dp),
                    horizontalArrangement=Arrangement.spacedBy(8.dp),
                    verticalArrangement=Arrangement.spacedBy(8.dp)
                ) {
                    items(names.keys.filter { code ->
                        "$code ${names[code]} ${Locale("",code).getDisplayCountry(Locale.ENGLISH)}".contains(q.trim(),true)
                    }.sortedBy { names[it] },key={it}) { code ->
                        val active=selected==code
                        Surface(onClick={choose(code);show=false},
                            shape=MaterialTheme.shapes.large,
                            color=if(active) MaterialTheme.colorScheme.primaryContainer
                                else MaterialTheme.colorScheme.surfaceVariant.copy(alpha=.4f),
                            border=androidx.compose.foundation.BorderStroke(
                                if(active) 2.dp else 1.dp,
                                if(active) MaterialTheme.colorScheme.primary
                                else MaterialTheme.colorScheme.outline.copy(alpha=.25f))) {
                            Column(Modifier.padding(8.dp),
                                horizontalAlignment=androidx.compose.ui.Alignment.CenterHorizontally) {
                                CountryBadge(code)
                                Text(names[code].orEmpty(),style=MaterialTheme.typography.titleSmall,
                                    maxLines=1,overflow=androidx.compose.ui.text.style.TextOverflow.Ellipsis)
                                Text(code,style=MaterialTheme.typography.labelSmall,
                                    color=MaterialTheme.colorScheme.onSurfaceVariant)
                            }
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
    var relay by androidx.compose.runtime.saveable.rememberSaveable(mode) { mutableStateOf("auto") }
    var psOptions by remember(mode) { mutableStateOf(PsiphonOptions()) }
    var custom by remember(mode) { mutableStateOf(RouteOptions()) }
    var fragment by remember(mode) { mutableStateOf(false) }
    val saved by store.profiles.collectAsState()
    val chosen by store.selectedProfileId.collectAsState()
    var agree by remember { mutableStateOf(false) }
    var busy by remember { mutableStateOf(false) }
    var message by remember(mode,region,transport,bridges) { mutableStateOf("") }
    val regions=remember(ps) {
        // Full Shir region catalogue always offered; build-generated and
        // core-reported codes are unioned in, never replacing it.
        if(ps) PsiphonSettings.pickerRegions(
            runCatching { context.assets.open("patt/regions.txt").bufferedReader().use { it.readLines() } }.getOrDefault(emptyList())
        ) else null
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
                PsiphonOptionsEditor(fa,transport,psOptions,builtIn=true) { psOptions=it }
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
                custom=RouteOptions();fragment=false;psOptions=PsiphonOptions();relay="auto"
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
            val normalizedPs=psOptions.normalized()
            val flags=listOf(normalizedPs.beastMode,normalizedPs.disableTimeouts,normalizedPs.fetchServerListOnConnect)
                .joinToString("/") { if(it) "1" else "0" }
            val extra="$flags/${normalizedPs.tactics}/${if(bridges=="never") "auto" else relay}/${normalizedPs.establishTimeoutSeconds}/${if(normalizedPs.alternateDns) "alternate" else "auto"}"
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
            val savedPsOptions=if(ps) normalizedPs.takeUnless { it==PsiphonOptions() } else null
            val old=store.profiles.value.firstOrNull { it.rawConfig==raw && it.routeOptions==extraOptions && it.psiphonOptions==savedPsOptions }
            val id=old?.id ?: UUID.randomUUID().toString()
            if(old==null) store.addProfile(ProfileConfig(id,mode.uppercase()+(extraOptions?.cdnGroup?.takeIf { it.isNotEmpty() }?.let { " · "+it } ?: "")+" · "+region.ifBlank { "Auto" }+" · "+(if(mode=="tor") bridges else transport).uppercase(),"Built-in",preferredEngine=EngineType.PATT,rawConfig=raw,routeOptions=extraOptions,psiphonOptions=savedPsOptions))
            store.selectProfile(id)
            message=if(store.selectedProfileId.value==id) L(fa,"انتخاب شد. از خانه متصل شوید.","Selected. Connect from Home.")
                else L(fa,"ذخیره نشد.","Could not save.")
        }) { Text(L(fa,"ذخیره و انتخاب","Save and select")) }
        if(message.isNotBlank()) SignalNote(message) { message="" }
        saved.filter { it.rawConfig.startsWith("patt://$mode/") }.forEach { p ->
            val detail=if('?' in p.rawConfig && PattRuntime.valid(p.rawConfig)) {
                val o=PattRuntime.options(p.rawConfig)
                if(ps) "${o[5]}s · ${o[3]}"+if(o[0]=="1") " · Beast" else "" else o[4]
            } else ""
            val cc=p.rawConfig.substringBefore('?').split('/').getOrNull(3)?.takeUnless { it=="auto" }
            ProfileRow(
                title=p.label,
                detail=listOf(nodeDescriptor(p,fa),cc.orEmpty(),detail)
                    .filter { it.isNotBlank() }.joinToString(" · "),
                selected=chosen==p.id,
                leading={ if(cc!=null) CountryBadge(cc) }
            ) { store.selectProfile(p.id) }
        }
    }
}
