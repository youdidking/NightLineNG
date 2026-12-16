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
    var once by remember { mutableStateOf(false) }
    var refresh by remember { mutableIntStateOf(0) }
    var trace by remember { mutableStateOf(false) }
    val app=androidx.compose.ui.platform.LocalContext.current.applicationContext
    var localCode by remember(port,refresh,trace,once,settings.onlineCountryLookup) { mutableStateOf<String?>(null) }
    val enabled = settings.onlineCountryLookup || once
    var location by remember(port, enabled, refresh, trace) { mutableStateOf<NodeAnalyzer.ExitLocation?>(null) }
    var loading by remember(port, enabled, refresh, trace) { mutableStateOf(enabled) }
    LaunchedEffect(port, enabled, refresh, trace) {
        if (enabled) {
            location = kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
                try {
                    NodeAnalyzer.lookupExit(port, true, trace)
                } catch (e: kotlinx.coroutines.CancellationException) {
                    throw e
                } catch (_: Exception) { null }
            }
            localCode=location?.let { exit ->
                kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
                    com.nightline.ng.data.network.OfflineCountry.compareExit(app,exit)
                }
            }
            loading = false
        }
    }
    val current = location
    NLCard {
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            CountryBadge(current?.countryCode ?: "--")
            Column(Modifier.weight(1f)) {
                val country = current?.let {
                    Locale("", it.countryCode).getDisplayCountry(if (fa) Locale("fa") else Locale.ENGLISH)
                }
                Text(L(fa, "IP خروجی", "Exit IP") + (country?.let { " · $it" } ?: ""),
                    style = MaterialTheme.typography.titleMedium)
                when {
                    !enabled -> Text(L(fa, "استعلام از ipwho.is با اتصال فعلی", "Check via ipwho.is on this connection"),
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
        if (enabled) {
            if (!loading && current!=null && localCode!=null && localCode!=current.countryCode) {
                Text(L(fa,"اختلاف در مکان IP خروجی","Exit IP location differs")+" · DB-IP $localCode / "+
                    (if(trace) "Cloudflare" else "ipwho.is")+" ${current.countryCode}",style=MaterialTheme.typography.bodySmall)
            }
            if (!loading) {
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Text(if (trace) "Cloudflare" else "ipwho.is",
                        modifier = Modifier.weight(1f), style = MaterialTheme.typography.labelSmall)
                    TextButton(onClick = { trace = !trace }) {
                        val other = if (trace) "ipwho.is" else "Cloudflare"
                        Text(L(fa, "بررسی با $other", "Check via $other"))
                    }
                }
            }
            SettingSwitch(title = L(fa, "بررسی خودکار با ipwho.is", "Auto-check with ipwho.is"),
                checked = settings.onlineCountryLookup,
                onCheckedChange = { value ->
                    trace = false
                    if (!value) once = false
                    store.updateSettings { it.copy(onlineCountryLookup = value) }
                })
        }
    }
}
