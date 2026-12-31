// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng.ui.screens

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.PowerManager
import androidx.compose.runtime.*
import androidx.compose.material3.*
import androidx.compose.ui.platform.LocalContext
import com.nightline.ng.core.design.components.NLCard
import com.nightline.ng.data.network.NodeAnalyzer
import com.nightline.ng.data.store.NightLineStore
import com.nightline.ng.engines.api.*
import com.nightline.ng.network.vpn.NightLineVpnService

internal fun testWorkers(ctx: Context, normal:Int):Int {
    val power=ctx.getSystemService(PowerManager::class.java) ?: return 1
    return when {
        Build.VERSION.SDK_INT>=29 && power.currentThermalStatus>=PowerManager.THERMAL_STATUS_SEVERE -> 1
        power.isPowerSaveMode -> minOf(2,normal)
        else -> normal
    }
}

internal fun warpShortlist(nodes:List<ProfileConfig>,now:Long):List<ProfileConfig> =
    nodes.asSequence().filter { p ->
        val kind=p.kind in setOf(ProfileKind.MASQUE, ProfileKind.WIREGUARD,ProfileKind.AMNEZIAWG,ProfileKind.AETHER)
        val patt=p.rawConfig.startsWith("patt://") && p.rawConfig.split('/').getOrNull(2) in
            setOf("wg","masque","mim","gool","gool-classic")
        (kind || patt || p.rawConfig.startsWith("masque://")) && p.lastTestType=="HTTP" &&
            (p.lastPingMs ?: -1)>0 && now-(p.lastTestedMillis ?: 0L) in 0L..86_400_000L
    }.sortedWith(compareByDescending<ProfileConfig> {
        (it.successCount+1.0)/(it.successCount+it.failureCount+2.0)
    }.thenBy { it.lastPingMs }).distinctBy {
        NodeAnalyzer.extractHostPort(it)?.let { (host,port) -> host.lowercase()+":"+port }
            ?: it.aether?.manualEndpoint?.takeIf { value -> value.isNotBlank() } ?: it.rawConfig
    }.take(3).toList()

@Composable
internal fun WarpFavorites(store:NightLineStore,fa:Boolean) {
    val nodes by store.profiles.collectAsState()
    val selected by store.selectedProfileId.collectAsState()
    val best=remember(nodes) { warpShortlist(nodes,System.currentTimeMillis()) }
    NLCard(title=L(fa,"سه مسیر برتر WARP و WG","WARP and WG shortlist")) {
        Text(L(fa,"نتایج موفق HTTP در ۲۴ ساعت گذشته، بر اساس پایداری و تأخیر. برای ثبت نتیجه بعد از اتصال از خانه تست بگیر.",
            "Successful HTTP tests in the last 24 hours, ranked by reliability and delay. Test the active connection from Home."))
        best.forEach { p ->
            TextButton(onClick={store.selectProfile(p.id)}) {
                Text((if(p.id==selected) "✓ " else "")+p.label+" · "+nodeDescriptor(p)+" · ${p.lastPingMs} ms")
            }
        }
    }
}

@Composable
internal fun TelegramProxy(fa:Boolean,port:Int) {
    val ctx=LocalContext.current
    var missing by remember(port) { mutableStateOf(false) }
    TextButton(onClick={
        if(NightLineVpnService.runningPort.value==port &&
            NightLineVpnService.serviceState.value==ConnectionState.CONNECTED &&
            NightLineVpnService.sessionMode.value=="PROXY_ONLY") {
            missing=runCatching {
                ctx.startActivity(Intent(Intent.ACTION_VIEW,Uri.parse("tg://socks?server=127.0.0.1&port=$port")))
            }.isFailure
        }
    }) { Text(L(fa,"باز کردن پروکسی در تلگرام","Open proxy in Telegram")) }
    if(missing) Text("SOCKS5 · 127.0.0.1 · $port")
}
