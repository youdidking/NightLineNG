// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.nightline.ng.core.design.components.NLCard
import com.nightline.ng.core.design.theme.MonoStyle
import com.nightline.ng.core.design.theme.NL
import com.nightline.ng.data.model.AppSettings
import com.nightline.ng.data.network.NodeAnalyzer
import com.nightline.ng.data.store.NightLineStore
import java.util.Locale

@Composable
internal fun ExitInfo(store: NightLineStore, settings: AppSettings, port: Int, directTun: Boolean) {
    val fa = settings.isPersian
    if (directTun) {
        Text(L(fa, "در AmneziaWG امکان بررسی IP از مسیر برنامه وجود ندارد.",
            "Exit IP lookup is unavailable on the direct AmneziaWG tunnel."),
            style = MaterialTheme.typography.bodySmall)
        return
    }
    val ctx=androidx.compose.ui.platform.LocalContext.current.applicationContext
    val physical=physicalNetwork(fa)
    var request by remember(physical,settings.autoSourceLookup) { mutableIntStateOf(if(settings.autoSourceLookup) 1 else 0) }
    var revealed by remember(physical,request) { mutableStateOf(false) }
    var origin by remember(physical,request) { mutableStateOf<SourceAddress?>(null) }
    var pending by remember(physical,request) { mutableStateOf(request>0) }
    LaunchedEffect(physical,request) {
        if(physical==null) pending=false
        if(request>0 && physical!=null) {
            origin=kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) { lookupSource(ctx,physical,fa) }
            pending=false
        }
    }
    var once by remember(physical,port,settings.onlineCountryLookup) { mutableStateOf(false) }
    var refresh by remember(physical,port) { mutableIntStateOf(0) }
    val enabled = settings.onlineCountryLookup || once
    var location by remember(physical, port, enabled, refresh) { mutableStateOf<NodeAnalyzer.ExitLocation?>(null) }
    var loading by remember(physical, port, enabled, refresh) { mutableStateOf(enabled) }
    LaunchedEffect(physical, port, enabled, refresh) {
        if (enabled) {
            location = kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
                try {
                    com.nightline.ng.data.network.ExitResolver.liveExit(port)
                } catch (e: kotlinx.coroutines.CancellationException) {
                    throw e
                } catch (_: Exception) { null }
            }
            loading = false
        }
    }
    val current = location
    NLCard {
        ExitMap(current?.countryCode,settings.reducedMotion,loading,origin?.location?.countryCode)
        Text(L(fa,"موقعیت تقریبی در سطح کشور","Approximate country locations"),style=MaterialTheme.typography.labelSmall)
        Spacer(Modifier.height(NL.space8))
        Row(Modifier.fillMaxWidth(),verticalAlignment=Alignment.CenterVertically) {
            CountryBadge(origin?.location?.countryCode ?: "--")
            NetworkBadge(physical?.carrier.orEmpty(),origin?.provider.orEmpty())
            Column(Modifier.weight(1f)) {
                Text(listOfNotNull(L(fa,"IP مبدأ","Source IP"),physical?.medium)
                    .filter { it.isNotBlank() }.distinct().joinToString(" · "),style=MaterialTheme.typography.titleSmall)
                val result=origin
                if(result!=null) {
                    Text(if(revealed) result.location.address else "••• · ••• · ••• · •••",style=MonoStyle.copy(textDirection=androidx.compose.ui.text.style.TextDirection.Ltr),
                        color=MaterialTheme.colorScheme.secondary)
                    Text(Locale("",result.location.countryCode).getDisplayCountry(if(fa) Locale("fa") else Locale.ENGLISH))
                } else Text(when {
                    physical==null -> L(fa,"شبکهٔ مستقیم در دسترس نیست","Direct network unavailable")
                    pending -> L(fa,"در حال بررسی…","Checking…")
                    request>0 -> L(fa,"پاسخی دریافت نشد","No response")
                    else -> L(fa,"استعلام مستقیم، IP واقعی را به سرویس مکان‌یابی می‌فرستد.","Direct lookup discloses your public IP to a location service.")
                },style=MaterialTheme.typography.bodySmall)
            }
            if(physical!=null) TextButton(enabled=!pending,onClick={ if(origin==null) request++ else revealed=!revealed }) {
                Text(if(revealed) L(fa,"پنهان","Hide") else if(origin==null) L(fa,"بررسی","Check") else L(fa,"نمایش","Show"))
            }
        }
        SettingSwitch(title=L(fa,"استعلام خودکار مبدأ","Auto-check source IP"),
            subtitle=L(fa,"سرویس مکان‌یابی IP واقعی شما را می‌بیند.","The location service sees your real IP."),
            checked=settings.autoSourceLookup,onCheckedChange={ enabledNow -> store.updateSettings { it.copy(autoSourceLookup=enabledNow) } })
        HorizontalDivider()
        Spacer(Modifier.height(NL.space8))
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            CountryBadge(current?.countryCode ?: "--")
            Column(Modifier.weight(1f)) {
                val country = current?.let {
                    Locale("", it.countryCode).getDisplayCountry(if (fa) Locale("fa") else Locale.ENGLISH)
                }
                Text(L(fa, "IP خروجی", "Exit IP") + (country?.let { " · $it" } ?: ""),
                    style = MaterialTheme.typography.titleMedium)
                when {
                    !enabled -> Text(L(fa, "بررسی آنلاین با اتصال فعلی", "Check online through this connection"),
                        style = MaterialTheme.typography.bodySmall)
                    loading -> Text(L(fa, "در حال بررسی…", "Checking…"), style = MaterialTheme.typography.bodySmall)
                    current != null -> Text(current.address, style = MonoStyle.copy(textDirection = androidx.compose.ui.text.style.TextDirection.Ltr), color = MaterialTheme.colorScheme.primary)
                    else -> Text(L(fa, "پاسخی دریافت نشد", "No response"), color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall)
                }
            }
            if (enabled) {
                IconButton(onClick = { refresh++ }, enabled = !loading) {
                    Icon(Icons.Rounded.Refresh, L(fa, "استعلام دوباره", "Refresh exit IP"))
                }
            } else {
                TextButton(onClick = { once = true }) { Text(L(fa, "نمایش", "Show")) }
            }
        }
        SettingSwitch(title = L(fa, "بررسی خودکار IP خروجی", "Auto-check exit IP"),
                checked = settings.onlineCountryLookup,
                onCheckedChange = { value ->
                    if (!value) once = false
                    store.updateSettings { it.copy(onlineCountryLookup = value) }
                })
    }
}
