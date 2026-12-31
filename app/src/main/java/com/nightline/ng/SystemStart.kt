// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.net.VpnService
import androidx.core.content.ContextCompat
import com.nightline.ng.data.store.NightLineStore
import com.nightline.ng.engines.api.LogBus
import com.nightline.ng.network.vpn.NightLineVpnService

/** All callers use the same validated snapshot, including always-on and sticky starts. */
class NightLineAppVpnService : NightLineVpnService() {
    override fun notificationAccent()=launcherTint(NightLineStore.get(applicationContext).settings.value.themeName)
    override fun persianNotification()=NightLineStore.get(applicationContext).settings.value.isPersian
    override fun loadRequest(intent: Intent?): StartRequest {
        val store = NightLineStore.get(applicationContext)
        val id = if (intent == null) store.selectedProfileId.value else intent.getStringExtra(EXTRA_ID)
        if(intent?.getBooleanExtra(SessionLauncher.DNS_REQUEST,false)==true && id==SessionLauncher.dnsSession.id) {
            val opts=store.settings.value.toRuntimeOptions().copy(operatingMode=MODE_VPN,
                dnsOnly=true,dnsServer="192.0.2.53",enableIpv6=false,perAppMode="OFF",tunBridge="HEV",
                routingPreset="ALL_PROXY",enableFragment=false,chainProfileId="")
            return StartRequest(SessionLauncher.dnsSession,opts,null)
        }
        val profiles = store.profiles.value
        val profile = profiles.firstOrNull { it.id == id } ?: error("No profile selected.")
        store.chainError(profile.id)?.let { error(it) }
        val chain = profile.chainProfileId?.let { hopId ->
            profiles.find { it.id == hopId } ?: error("The chain node no longer exists.")
        }
        var options = store.settings.value.toRuntimeOptions(profile.chainProfileId)
        val proxy = options.operatingMode == MODE_PROXY_ONLY
        val guard=android.os.Build.VERSION.SDK_INT>=29 && isLockdownEnabled
        if(guard) {
            check(!proxy) { "Android lockdown requires VPN mode" }
        }
        if (intent == null) check(!proxy) { "Always-on needs VPN mode." }
        else {
            check(proxy == intent.getBooleanExtra(EXTRA_PROXY, false)) { "Mode changed. Please reconnect." }
            if (intent.getBooleanExtra(EXTRA_FRAGMENT, false)) options = options.copy(enableFragment = true)
        }
        return StartRequest(profile, options, chain)
    }
}

/**
 * Start on boot, only when the user turned it on. BOOT_COMPLETED is one of
 * the documented background foreground-service exemptions and the service
 * type is systemExempted (not in Android 15's boot-blocked list), but OEM
 * battery managers can still refuse; that is reported, not hidden. No
 * MY_PACKAGE_REPLACED: starting after an update was not asked for.
 */
class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent?) {
        if (intent?.action != Intent.ACTION_BOOT_COMPLETED) return
        // Boot can be the first thing in the process; the log and crash
        // handler come first, and a store that throws is a reported start
        // error, not a crash in a broadcast receiver.
        LogBus.init(context)
        runCatching { startOnBoot(context) }.onFailure { err ->
            NightLineVpnService.reportStartError(
                "Start on boot failed (${err.javaClass.simpleName}: ${err.message})."
            )
        }
    }

    private fun startOnBoot(context: Context) {
        val store = NightLineStore.get(context)
        if (!store.settings.value.startOnBoot) return
        val profile = store.profiles.value.find { it.id == store.selectedProfileId.value }
        if (profile == null) {
            NightLineVpnService.reportStartError("Start on boot: no profile is selected.")
            return
        }
        val prepared = SessionLauncher.prepare(context, store, profile).getOrElse { err ->
            NightLineVpnService.reportStartError(
                "Start on boot: ${err.message ?: "session refused."}"
            )
            return
        }
        if (!prepared.proxyOnly && VpnService.prepare(context) != null) {
            NightLineVpnService.reportStartError(
                "Start on boot: VPN consent is missing; open the app once and approve it."
            )
            return
        }
        runCatching { ContextCompat.startForegroundService(context, prepared.intent) }
            .onFailure { err ->
                NightLineVpnService.reportStartError(
                    "Start on boot was refused by the system (${err.javaClass.simpleName})."
                )
            }
    }
}


private val launcherColors=linkedMapOf(
    "CALM_DEFAULT" to 0xFF61F5CB.toInt(),
    "NEON_COAST" to 0xFFFF8EC1.toInt(),
    "FRONTIER_DUSK" to 0xFFFFD181.toInt(),
    "MIDNIGHT_EMERALD" to 0xFF53E4B8.toInt(),
    "NIGHTLINE_PANEL" to 0xFF254589.toInt(),
    "NIGHTLINE_VINTAGE" to 0xFFF0C993.toInt()
)
internal fun launcherTint(theme:String)=launcherColors[theme] ?: launcherColors.values.first()
internal fun applyLauncher(context:Context,theme:String) {
    val pm=context.packageManager
    val selected=theme.takeIf { it in launcherColors } ?: "CALM_DEFAULT"
    for(name in launcherColors.keys.sortedBy { it!=selected }) {
        val component=android.content.ComponentName(context,"com.nightline.ng"+".Launch"+name)
        val state=if(name==selected) 1 else 2
        if(pm.getComponentEnabledSetting(component)!=state) pm.setComponentEnabledSetting(component,state,android.content.pm.PackageManager.DONT_KILL_APP)
    }
}
