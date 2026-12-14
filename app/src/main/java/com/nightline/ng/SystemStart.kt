package com.nightline.ng

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.net.VpnService
import androidx.core.content.ContextCompat
import com.nightline.ng.data.store.NightLineStore
import com.nightline.ng.engines.api.LogBus
import com.nightline.ng.network.vpn.NightLineVpnService

/**
 * The manifest VPN service. All session logic stays in :network:vpn; this
 * subclass only answers a system start (always-on after reboot/upgrade, or
 * a sticky restart, neither of which carries app extras) by rebuilding the
 * session from the stored selected profile and current settings through the
 * same [SessionLauncher] Home uses. No stored snapshot, so changed settings
 * or a deleted chain node are honoured instead of resurrected.
 *
 * Always-on itself is the user's system setting: a normal app cannot turn
 * it on, and DevicePolicyManager.setAlwaysOnVpnPackage is device/profile
 * owner only. Proxy-only is refused here because the system started a VPN;
 * a session with no TUN would silently not be one (and lockdown would block
 * everything). Consent is never bypassed: the system only always-on starts
 * a VPN the user already approved, and boot checks VpnService.prepare.
 */
class NightLineAppVpnService : NightLineVpnService() {
    override fun systemStartIntent(): Result<Intent> = runCatching { systemStartInternal() }
        .getOrElse { err ->
            Result.failure(IllegalStateException("System start failed (${err.javaClass.simpleName}: ${err.message})."))
        }

    private fun systemStartInternal(): Result<Intent> {
        val store = NightLineStore.get(applicationContext)
        val profile = store.profiles.value.find { it.id == store.selectedProfileId.value }
            ?: return Result.failure(
                IllegalStateException("System start: no profile is selected.")
            )
        return SessionLauncher.prepare(this, store, profile).mapCatching { prepared ->
            check(!prepared.proxyOnly) {
                "System start: proxy-only mode has no TUN; switch to VPN mode for always-on."
            }
            prepared.intent
        }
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
