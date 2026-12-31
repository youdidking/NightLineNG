// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng.engines.manager

import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.contentOrNull
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive

/**
 * Turns tunnel-core diagnostic notices and the built-in engine's log lines
 * into the detailed Psiphon log the user reads: which stage it is in, which
 * protocol it is trying, which destination IP/port it is dialling or
 * scanning, and what failed. Only facts the core itself reported are shown;
 * nothing is guessed, and credentials or config values are never included.
 *
 * Notice shapes follow shirokhorshid-android TunnelManager.onDiagnosticMessage
 * (v2026.12.28-9a55795) and the Aether engine's psiphon notice handling.
 */
object PsiphonLog {

    data class Event(val text: String, val level: String = "INFO", val ready: Boolean = false)

    private val ipPort = Regex("""\b(\d{1,3}(?:\.\d{1,3}){3})(?::(\d{1,5}))?\b""")
    private val secretKeys = listOf(
        "sponsorid", "propagationchannelid", "compartment", "authorization",
        "password", "token", "secret", "privatekey", "exchangeobfuscationkey",
        "signaturepublickey", "embeddedserverentries"
    )

    /** Removes anything credential-shaped from a core line before logging. */
    fun redact(line: String): String {
        var out = line
        for (key in secretKeys) {
            out = Regex("(?i)($key\"?\\s*[:=]\\s*)\"?[^\",}\\s]+\"?")
                .replace(out) { it.groupValues[1] + "***" }
        }
        // Long base64-looking blobs are server entries or keys, not diagnostics.
        out = Regex("""[A-Za-z0-9+/=_-]{80,}""").replace(out, "***")
        return out.take(600)
    }

    /**
     * Formats one raw line from the built-in engine process, or null when the
     * line carries no Psiphon fact worth showing.
     */
    fun fromEngineLine(line: String): Event? {
        val text = line.trim()
        if (text.isEmpty()) return null
        // Core notices arrive as "[psiphon] <NoticeType> {json}" at debug level.
        val noticeStart = text.indexOf("[psiphon] ")
        if (noticeStart >= 0) {
            val rest = text.substring(noticeStart + "[psiphon] ".length)
            val brace = rest.indexOf('{')
            if (brace > 0) {
                val kind = rest.substring(0, brace).trim()
                val data = runCatching { Json.parseToJsonElement(rest.substring(brace)).jsonObject }
                    .getOrNull()
                if (data != null) return fromNotice(kind, data)
            }
            return fromMessage(rest)
        }
        return fromMessage(text)
    }

    /** Formats one diagnostic message from the in-process Psiphon core. */
    fun fromDiagnosticMessage(message: String): Event? {
        val text = message.trim()
        if (text.isEmpty()) return null
        val colon = text.indexOf(": {")
        if (colon > 0) {
            val kind = text.substring(0, colon).trim()
            val data = runCatching { Json.parseToJsonElement(text.substring(colon + 2)).jsonObject }
                .getOrNull()
            if (data != null) return fromNotice(kind, data)
        }
        return fromMessage(text)
    }

    fun fromNotice(kind: String, data: JsonObject): Event? {
        fun field(name: String): String? =
            data[name]?.let { runCatching { it.jsonPrimitive.contentOrNull }.getOrNull() }
                ?.takeIf { it.isNotBlank() }
        val message = field("message").orEmpty()
        return when (kind) {
            "ConnectingServer" -> {
                val ip = field("ipAddress") ?: ipPort.find(message)?.groupValues?.get(1)
                val protocol = field("tunnelProtocol") ?: field("protocol")
                val region = field("region")
                Event(
                    "Dialling server" +
                        (ip?.let { " $it" } ?: "") +
                        (protocol?.let { " · protocol $it" } ?: "") +
                        (region?.let { " · region $it" } ?: "")
                )
            }
            "ConnectedServer" -> {
                val ip = field("ipAddress") ?: ipPort.find(message)?.groupValues?.get(1)
                val protocol = field("tunnelProtocol") ?: field("protocol")
                val region = field("region")
                Event(
                    "Server reached" +
                        (ip?.let { " $it" } ?: "") +
                        (protocol?.let { " · protocol $it" } ?: "") +
                        (region?.let { " · region $it" } ?: "")
                )
            }
            "ActiveTunnel" -> {
                val protocol = field("tunnelProtocol") ?: field("protocol")
                Event("Tunnel active" + (protocol?.let { " · protocol $it" } ?: ""), ready = true)
            }
            "AvailableEgressRegions" -> {
                val regions = Regex("[A-Za-z]{2}")
                    .findAll(data["regions"]?.toString().orEmpty())
                    .map { it.value.uppercase() }.toList()
                exitRegionsEvent(regions)
            }
            "Tunnels" -> field("count")?.let { Event("Active tunnels: $it") }
            "Warning", "Alert" -> message.takeIf { it.isNotEmpty() }
                ?.let { fromMessage(it) ?: Event(redact(it), "WARN") }
            "Error", "InternalError" -> message.takeIf { it.isNotEmpty() }
                ?.let { Event(redact(it), "ERROR") }
            "Info" -> message.takeIf { it.isNotEmpty() }?.let {
                // Keep the diagnostic fields (duration, attempt, NAT, error)
                // that sit beside the message in the notice data.
                if ("inproxy-dial:" in it) inproxyEvent(it + " " + data.toString())
                else fromMessage(it)
            }
            "Homepage", "ClientRegion", "ClientPlatform", "BytesTransferred",
            "ConnectedServerHash", "ServerPreferenceStatus" -> null
            else -> message.takeIf { it.isNotEmpty() }?.let { fromMessage(it) }
        }
    }

    /** Formats the human-readable diagnostic messages the core emits. */
    fun fromMessage(raw: String): Event? {
        val text = raw.trim()
        val lower = text.lowercase()
        fun group(pattern: Regex): String? = pattern.find(text)?.groupValues?.getOrNull(1)

        return when {
            "psiphon is ready" in lower ->
                Event("Tunnel ready", ready = true)
            "cdn fronting scan active" in lower -> {
                val mode = group(Regex("""\(mode: ([^,]+)"""))
                val workers = group(Regex("""workers: (\d+)"""))
                val candidates = group(Regex("""candidates: (\d+)"""))
                val sni = group(Regex("""sni: (\d+)"""))
                Event(
                    "CDN scan started" +
                        (mode?.let { " · mode $it" } ?: "") +
                        (workers?.let { " · workers $it" } ?: "") +
                        (candidates?.let { " · candidates $it" } ?: "") +
                        (sni?.let { " · SNI names $it" } ?: "")
                )
            }
            "cdn fronting scan progress" in lower -> {
                val tried = group(Regex("""\((?:attempts|tried): (\d+)"""))
                val candidates = group(Regex("""candidates: (\d+)"""))
                val working = group(Regex("""working: (\d+)"""))
                Event(
                    "CDN scan in progress" +
                        (tried?.let { " · tried $it" } ?: "") +
                        (candidates?.let { "/$it" } ?: "") +
                        (working?.let { " · working $it" } ?: "")
                )
            }
            "cdn fronting scan exhausted" in lower -> {
                val tried = group(Regex("""\((?:attempts|tried): (\d+)"""))
                val working = group(Regex("""working: (\d+)"""))
                Event(
                    "CDN scan finished · no route found" +
                        (tried?.let { " · tried $it" } ?: "") +
                        (working?.let { " · working $it" } ?: ""),
                    "WARN"
                )
            }
            "cdn fronting scan found" in lower -> {
                val ip = group(Regex("""\(ip: ([^,]+)"""))?.replace("\\.", ".")?.replace("\\:", ":")
                val sni = group(Regex("""sni: ([^)]+)"""))
                Event(
                    "CDN route found" +
                        (ip?.let { " · IP $it" } ?: "") +
                        (sni?.takeIf { it != "none" }?.let { " · SNI $it" } ?: "")
                )
            }
            "trying conduit relay" in lower -> {
                val country = group(Regex("""\(country: ([A-Z]{2})\)"""))
                Event("Trying Conduit relay" + (country?.let { " · country $it" } ?: ""))
            }
            "tunnel connected via conduit" in lower -> {
                val protocol = group(Regex("""\(protocol: ([^,)]+)"""))
                val country = group(Regex("""country: ([A-Z]{2})"""))
                Event(
                    "Connected via Conduit" +
                        (protocol?.let { " · protocol $it" } ?: "") +
                        (country?.let { " · country $it" } ?: ""),
                    ready = true
                )
            }
            "tunnel connected (protocol:" in lower -> {
                val protocol = group(Regex("""\(protocol: ([^)]+)"""))
                Event("Tunnel connected" + (protocol?.let { " · protocol $it" } ?: ""), ready = true)
            }
            "beast mode active" in lower -> {
                val workers = group(Regex("""\(workers: (\d+)"""))
                Event("Beast mode active" + (workers?.let { " · workers $it" } ?: ""))
            }
            "beast mode connected" in lower -> {
                val attempts = group(Regex("""\(attempts: (\d+)"""))
                val servers = group(Regex("""servers: (\d+)"""))
                Event(
                    "Beast mode connected" +
                        (attempts?.let { " · attempts $it" } ?: "") +
                        (servers?.let { " · servers $it" } ?: ""),
                    ready = true
                )
            }
            "inproxy-dial:" in lower -> inproxyEvent(text)
            "psiphon reached a server at" in lower -> {
                val ip = ipPort.find(text)?.value
                Event("Server reached" + (ip?.let { " $it" } ?: ""))
            }
            "psiphon can leave from:" in lower ->
                exitRegionsEvent(
                    Regex("[A-Za-z]{2}")
                        .findAll(text.substringAfter("can leave from:", text))
                        .map { it.value.uppercase() }.toList()
                )
            "psiphon shape:" in lower ->
                Event("Method: " + redact(text.substringAfter("psiphon shape:").trim()))
            "psiphon is asked to leave from" in lower ->
                Event("Requested exit region: " + text.substringAfter("leave from").trim())
            "psiphon lost its tunnel" in lower ->
                Event("Tunnel lost · reconnecting", "WARN")
            "starting psiphon" in lower -> Event("Starting Psiphon core")
            // Dial and failure facts the core reports with a destination.
            ("dial" in lower || "connecting" in lower || "trying" in lower) &&
                ipPort.containsMatchIn(text) ->
                Event(redact(text.substringAfterLast("] ").trim()))
            ("failed" in lower || "error" in lower || "timeout" in lower) &&
                ("psiphon" in lower || "tunnel" in lower || "dial" in lower ||
                    "inproxy" in lower || "cdn" in lower || "meek" in lower) ->
                Event(redact(text.substringAfterLast("] ").trim()), "WARN")
            else -> null
        }
    }

    /**
     * The complete, untruncated list the core announced, sorted and deduped
     * with its count, so a partial announcement is visible as partial.
     */
    fun exitRegionsEvent(codes: Collection<String>): Event? {
        val regions = codes.map { it.trim().uppercase() }
            .filter { it.length == 2 && it.all { c -> c in 'A'..'Z' } }
            .distinct().sorted()
        if (regions.isEmpty()) return null
        return Event(
            "Exit regions available (" + regions.size + "): " +
                regions.joinToString(" ")
        )
    }

    private fun inproxyEvent(text: String): Event? {
        // "inproxy-dial: ICE gathering OK" plus duration/timeout/NAT/error fields.
        val phase = text.substringAfter("inproxy-dial:").trim()
            .substringBefore('"').substringBefore('{').trim().trimEnd(',', '}')
        if (phase.isEmpty()) return null
        fun field(name: String): String? =
            Regex(""""$name"\s*:\s*"?([^",}]+)"?""").find(text)?.groupValues?.getOrNull(1)?.trim()
        val attempt = field("attempt")
        val duration = field("duration")
        val timeout = field("timeout")
        val nat = field("natType")
        val error = field("error")
        return Event(
            "Conduit " + (attempt?.let { "#$it " } ?: "") + phase +
                (duration?.let { " ($it)" } ?: "") +
                (timeout?.let { " [timeout=$it]" } ?: "") +
                (nat?.let { " [NAT=$it]" } ?: "") +
                (error?.let { " | " + redact(it).take(160) } ?: ""),
            if (error != null) "WARN" else "INFO"
        )
    }
}
