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
    var mode by remember(category) { mutableStateOf(if(warp) "wg" else category) }
    var region by remember(mode) { mutableStateOf("") }
    var transport by remember(mode) { mutableStateOf("auto") }
    var bridges by remember(mode) { mutableStateOf("auto") }
    var agree by remember { mutableStateOf(false) }
    var busy by remember { mutableStateOf(false) }
    var message by remember(mode,region,transport,bridges) { mutableStateOf("") }
    val regions=remember(ps) {
        if(ps) runCatching { context.assets.open("patt/regions.txt").bufferedReader().use { it.readLines() } }.getOrDefault(emptyList()) else null
    }
    NLCard(title=when { ps->"Psiphon · PattNG"; warp->"WARP · PattNG"; else->"Tor · PattNG" }) {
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
        if(warp) {
            Row {
                Checkbox(agree,{agree=it},enabled=!busy)
                Text(L(fa,"شرایط استفادهٔ Cloudflare WARP را می‌پذیرم.","I accept the Cloudflare WARP terms."))
            }
            OutlinedButton(enabled=agree && !busy,onClick={
                busy=true
                scope.launch {
                    try {
                        message=if(PattRuntime.register(context,mode)) L(fa,"ثبت شد.","Registered.")
                        else L(fa,"ثبت نشد. اتصال و وضعیت سرویس را بررسی کنید.","Registration failed. Check connectivity and service availability.")
                    } finally { busy=false }
                }
            }) { Text(if(busy) "…" else L(fa,"ثبت کلید","Register keys")) }
        }
        Button(enabled=!busy && (!warp || agree), onClick={
            val raw="patt://$mode/${region.ifBlank { "auto" }}/$transport/$bridges"
            val old=store.profiles.value.firstOrNull { it.rawConfig==raw }
            val id=old?.id ?: UUID.randomUUID().toString()
            if(old==null) store.addProfile(ProfileConfig(id,listOf(mode.uppercase(),region,transport,bridges)
                .filter { it.isNotEmpty() && it!="auto" }.joinToString(" · "),"PattNG",preferredEngine=EngineType.PATT,rawConfig=raw))
            store.selectProfile(id)
            message=if(store.selectedProfileId.value==id) L(fa,"انتخاب شد. از خانه متصل شوید.","Selected. Connect from Home.")
                else L(fa,"ذخیره نشد.","Could not save.")
        }) { Text(L(fa,"ذخیره و انتخاب","Save and select")) }
        if(message.isNotBlank()) Text(message)
    }
}
