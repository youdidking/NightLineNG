package com.nightline.ng.ui.screens

import androidx.compose.material3.*
import androidx.compose.runtime.*
import com.nightline.ng.core.design.components.NLCard
import com.nightline.ng.data.store.NightLineStore
import com.nightline.ng.engines.api.*
import java.util.UUID

@Composable
internal fun PublicNetworks(store:NightLineStore,fa:Boolean) {
    val saved by store.profiles.collectAsState()
    var provider by remember { mutableStateOf("vpngate") }
    var code by remember(provider) { mutableStateOf("") }
    var patient by remember(provider) { mutableStateOf(false) }
    var message by remember(provider,code,patient) { mutableStateOf("") }
    NLCard(title=L(fa,"انتخاب سرویس","Choose a service")) {
        ChoiceChips(listOf("vpngate" to "VPN Gate","opera" to "Opera","veepn" to "VeePN"),provider) { provider=it }
        when(provider) {
            "vpngate" -> CountryMenu(fa,code) { code=it }
            "opera" -> ChoiceChips(listOf("" to L(fa,"خودکار","Auto"),"EU" to L(fa,"اروپا","Europe"),
                "AS" to L(fa,"آسیا","Asia"),"AM" to L(fa,"آمریکا","Americas")),code) { code=it }
            else -> ToolField(L(fa,"کد منطقهٔ سرویس (اختیاری)","Service region code (optional)"),code) { code=it.trim().take(32) }
        }
        if(provider!="vpngate") SettingSwitch(title=L(fa,"انتظار برای سرور آزاد","Wait for a free server"),checked=patient,onCheckedChange={patient=it})
        Text(L(fa,"سرورهای عمومی می‌توانند نشانی شما و مقصدها را ببینند. برای کار حساس از آن‌ها استفاده نکنید. سرویس‌های پروکسی هنگام اتصال حساب مهمان می‌سازند.",
            "Public servers can see your IP and destinations. Avoid sensitive traffic. Proxy services create a guest identity when connecting."))
        val route=PublicRoute(provider,code,patient)
        Button(enabled=PublicRoute.parse(route.uri)==route,onClick={
            val old=saved.find { it.rawConfig==route.uri }
            val id=old?.id ?: UUID.randomUUID().toString()
            if(old==null) store.addProfile(ProfileConfig(id,nextConfigName(saved,fa),"Built-in",preferredEngine=EngineType.PUBLIC,rawConfig=route.uri))
            store.selectProfile(id)
            message=if(store.selectedProfileId.value==id) L(fa,"انتخاب شد. از خانه متصل شوید.","Selected. Connect from Home.") else L(fa,"ذخیره نشد","Save failed")
        }) { Text(L(fa,"ذخیره و انتخاب","Save and select")) }
        if(message.isNotEmpty()) Text(message)
    }
}
