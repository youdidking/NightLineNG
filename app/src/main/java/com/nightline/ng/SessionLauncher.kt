// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng

import android.content.Context
import android.content.Intent
import com.nightline.ng.data.store.NightLineStore
import com.nightline.ng.engines.api.ProfileConfig
import com.nightline.ng.network.vpn.NightLineVpnService

/** Pass only a small reference through Binder. Large profiles, subscription
 * secrets and routing rules remain in app storage until the service starts. */
object SessionLauncher {
    // This in-memory action cannot be selected by an imported profile, boot or a subscription.
    val dnsSession=ProfileConfig("nightline:dns","DNS only · DoH","DNS",
        preferredEngine=com.nightline.ng.engines.api.EngineType.SINGBOX,rawConfig="nightline:dns")
    const val DNS_REQUEST="com.nightline.ng.DNS_ONLY"
    data class Prepared(val intent: Intent, val proxyOnly: Boolean)

    fun prepare(
        context: Context,
        store: NightLineStore,
        profile: ProfileConfig,
        forceFragment: Boolean = false
    ): Result<Prepared> = runCatching {
        val onlyDns=profile===dnsSession
        if(!onlyDns) store.chainError(profile.id)?.let { error(it) }
        val proxy = !onlyDns && store.settings.value.operatingMode == NightLineVpnService.MODE_PROXY_ONLY
        val intent = Intent(context, NightLineAppVpnService::class.java).apply {
            action = NightLineVpnService.ACTION_START
            putExtra(DNS_REQUEST,onlyDns)
            putExtra(NightLineVpnService.EXTRA_ID, profile.id)
            putExtra(NightLineVpnService.EXTRA_FRAGMENT, forceFragment)
            putExtra(NightLineVpnService.EXTRA_PROXY, proxy)
        }
        Prepared(intent, proxy)
    }
}
