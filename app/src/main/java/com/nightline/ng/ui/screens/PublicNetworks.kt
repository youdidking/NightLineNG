package com.nightline.ng.ui.screens

import androidx.compose.material3.*
import androidx.compose.runtime.*
import com.nightline.ng.core.design.components.NLCard
import com.nightline.ng.data.store.NightLineStore
import com.nightline.ng.engines.api.*
import java.util.UUID
import androidx.compose.ui.platform.LocalContext
import kotlinx.coroutines.*
import com.nightline.ng.engines.manager.PublicLocations

@Composable
internal fun PublicNetworks(store:NightLineStore,fa:Boolean) {
    val saved by store.profiles.collectAsState()
    var provider by remember { mutableStateOf("vpngate") }
    var code by remember(provider) { mutableStateOf("") }
    var patient by remember(provider) { mutableStateOf(false) }
    val context=LocalContext.current.applicationContext
    var regions by remember(provider) { mutableStateOf(emptyList<Pair<String,String>>()) }
    var loading by remember(provider) { mutableStateOf(false) }
    var refresh by remember(provider) { mutableStateOf(0) }
    var message by remember(provider,code,patient) { mutableStateOf("") }
    LaunchedEffect(provider,refresh) {
        if(refresh==0) return@LaunchedEffect
        loading=true
        try {
            regions=PublicLocations.load(context,provider)
            if(regions.isEmpty()) message=L(fa,"فهرست خالی است. حالت خودکار در دسترس است.","No regions returned. Auto is available.")
        } catch(c:CancellationException) { throw c } catch(e:Exception) {
            message=L(fa,"فهرست دریافت نشد. دوباره تلاش کنید.","Locations unavailable. Try again.")
        } finally { loading=false }
    }
    NLCard(title=L(fa,"انتخاب سرویس","Choose a service")) {
        ChoiceChips(listOf("riseup" to "Riseup","vpngate" to "VPN Gate","opera" to "Opera","veepn" to "VeePN"),provider) { provider=it }
        if(provider!="opera") {
            TextButton(enabled=!loading,onClick={refresh++}) { Text(L(fa,"دریافت مناطق سرویس","Load service locations")) }
            if(loading) LinearProgressIndicator()
        }
        when(provider) {
            "vpngate","riseup" -> if(regions.isNotEmpty()) CountryMenu(fa,code,regions.map { it.first }) { code=it }
                else Text(L(fa,"انتخاب خودکار کشور","Automatic location"))
            "opera" -> ChoiceChips(listOf("" to L(fa,"خودکار","Auto"),"EU" to L(fa,"اروپا","Europe"),
                "AS" to L(fa,"آسیا","Asia"),"AM" to L(fa,"آمریکا","Americas")),code) { code=it }
            else -> if(regions.isNotEmpty()) {
                var show by remember { mutableStateOf(false) }
                OutlinedButton(onClick={show=true}) { Text(regions.find { it.first==code }?.second ?: L(fa,"خودکار","Auto")) }
                DropdownMenu(expanded=show,onDismissRequest={show=false}) {
                    (listOf("" to L(fa,"خودکار","Auto"))+regions).forEach { (id,title) ->
                        DropdownMenuItem(text={Text(title)},onClick={code=id;show=false})
                    }
                }
            } else ToolField(L(fa,"کد منطقهٔ سرویس (اختیاری)","Service region code (optional)"),code) { code=it.trim().take(32) }
        }
        if(provider in setOf("opera","veepn")) SettingSwitch(title=L(fa,"انتظار برای سرور آزاد","Wait for a free server"),checked=patient,onCheckedChange={patient=it})
        Text(L(fa,"سرورهای عمومی می‌توانند نشانی شما و مقصدها را ببینند. برای کار حساس از آن‌ها استفاده نکنید. سرویس‌های پروکسی هنگام اتصال حساب مهمان می‌سازند.",
            "Public servers can see your IP and destinations. Avoid sensitive traffic. Proxy services create a guest identity when connecting."))
        val route=PublicRoute(provider,code,patient)
        Button(enabled=PublicRoute.parse(route.uri)==route,onClick={
            val old=saved.find { it.rawConfig==route.uri }
            val id=old?.id ?: UUID.randomUUID().toString()
            if(old==null) store.addProfile(ProfileConfig(id,route.name+" · "+code.ifEmpty { "Auto" },"Built-in",preferredEngine=EngineType.PUBLIC,rawConfig=route.uri))
            store.selectProfile(id)
            message=if(store.selectedProfileId.value==id) L(fa,"انتخاب شد. از خانه متصل شوید.","Selected. Connect from Home.") else L(fa,"ذخیره نشد","Save failed")
        }) { Text(L(fa,"ذخیره و انتخاب","Save and select")) }
        if(message.isNotEmpty()) Text(message)
    }
}
