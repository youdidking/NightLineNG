// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng.engines.manager

import com.nightline.ng.engines.api.EngineType
import com.nightline.ng.engines.api.ProfileConfig
import com.nightline.ng.engines.api.RuntimeOptions
import java.net.URI

object RouteRecovery {
    data class Attempt(val options: RuntimeOptions, val method: String)
    data class Sample(val attempt: Attempt, val first: Int, val second: Int) {
        // Penalize jitter. The score is never shown as latency.
        val score get() = maxOf(first, second)
        val mean get() = (first + second) / 2
    }

    fun applies(p: ProfileConfig, o: RuntimeOptions) =
        !o.dnsOnly && p.rawConfig != "nightline:dns" &&
            p.preferredEngine in setOf(EngineType.XRAY, EngineType.SINGBOX)

    fun candidates(p: ProfileConfig, o: RuntimeOptions): List<Attempt> {
        if (!applies(p,o)) return emptyList()
        val retry = Attempt(o,"Retry")
        val raw = p.rawConfig.trim()
        // Never rewrite user JSON, change a chain or replace the chosen engine.
        if (raw.startsWith("{")) return listOf(retry)
        val choices = mutableListOf(retry)
        val backup = o.fallbackDoh.trim()
        if (backup != o.dnsUrl.trim() && runCatching {
                val u = URI(backup)
                u.scheme == "https" && u.host != null && u.userInfo == null
            }.getOrDefault(false)) {
            choices += Attempt(o.copy(dnsUrl=backup, fallbackDoh=""), "DoH 2")
        }
        val scheme = raw.substringBefore("://").lowercase()
        if (scheme in setOf("vless","trojan","vmess","nlx") && p.wireGuard == null) {
            if (p.preferredEngine == EngineType.XRAY && (o.enableMux || o.enableFragment || o.enableNoise))
                choices += Attempt(o.copy(enableMux=false,enableFragment=false,enableNoise=false),"TCP · default")
            val fields = ConfigCompiler.recoveryFields(raw)
            val transport = (if (scheme=="vmess") fields["net"] else fields["type"]).orEmpty().lowercase()
            val ed = fields["path"]?.substringAfter('?', "")?.split('&')
                ?.firstOrNull { it.startsWith("ed=") }?.substringAfter('=')
            if (!o.wsNoEarlyData && transport in setOf("ws","websocket") &&
                ((ed ?: fields["ed"])?.toIntOrNull() ?: 0) > 0) {
                choices += Attempt(o.copy(wsNoEarlyData=true), "WS · Early Data off")
            }
            val tls = scheme=="trojan" || fields["security"]?.lowercase() in setOf("tls","reality") ||
                (scheme=="vmess" && fields["tls"]=="tls")
            if (tls) {
                val current = o.fingerprintOverride.ifBlank { fields["fp"].orEmpty() }
                val fp = if (current.equals("firefox",true)) "chrome" else "firefox"
                choices += Attempt(o.copy(fingerprintOverride=fp),"TLS · $fp")
                if (p.preferredEngine == EngineType.XRAY && !o.enableFragment &&
                    p.chainProfileId == null && p.dpiRoute == null && fields["fm"].isNullOrBlank() &&
                    transport in setOf("","tcp","raw","ws","websocket","httpupgrade","grpc")) {
                    choices += Attempt(o.copy(enableFragment=true),"TLS · Fragment")
                }
            }
        }
        return choices
    }

    fun targets(url: String): List<String> {
        val google = "https://www.gstatic.com/generate_204"
        val primary = url.trim().takeIf { it.startsWith("https://") || it.startsWith("http://") } ?: google
        return listOf(primary, if (primary.contains("cp.cloudflare.com",true)) google else
            "https://cp.cloudflare.com/generate_204")
    }

    suspend fun select(
        attempts: List<Attempt>,
        start: suspend (Attempt) -> Boolean,
        probe: suspend (String) -> Int
    ): Sample? {
        val ranked = mutableListOf<Sample>()
        var current: Attempt? = null
        for (attempt in attempts) {
            current = null
            if (!start(attempt)) continue
            current = attempt
            for (url in targets(attempt.options.realDelayUrl)) {
                val first = probe(url)
                if (first <= 0) continue
                val second = probe(url)
                if (second > 0) ranked += Sample(attempt,first,second)
                break
            }
        }
        for (sample in ranked.sortedWith(compareBy<Sample> { it.score }.thenBy { it.mean })) {
            if (current == sample.attempt) return sample
            current = null
            if (start(sample.attempt) && targets(sample.attempt.options.realDelayUrl).any { probe(it)>0 })
                return sample
        }
        return null
    }
}
