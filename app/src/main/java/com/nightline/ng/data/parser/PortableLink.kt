package com.nightline.ng.data.parser

import com.nightline.ng.engines.api.NightLineBase64
import com.nightline.ng.engines.api.ProfileConfig
import java.net.URLEncoder
import kotlinx.serialization.json.*

/** Share only the original interoperable URI. Never include private engine state. */
internal fun ProfileConfig.portableLink():String? {
    val raw=rawConfig.trim()
    if(raw.any { it=='\r' || it=='\n' }) return null
    val title=name.replace('\n',' ').replace('\r',' ').trim()
    return when(raw.substringBefore("://","").lowercase()) {
        "vmess" -> runCatching {
            val bytes=requireNotNull(NightLineBase64.decode(raw.substringAfter("://").substringBefore('#')))
            val fields=Json.parseToJsonElement(String(bytes,Charsets.UTF_8)).jsonObject
            val json=JsonObject(fields+("ps" to JsonPrimitive(title)))
            "vmess://"+NightLineBase64.encode(json.toString().toByteArray())
        }.getOrNull()
        "vless","trojan","ss","hysteria","hysteria2","hy2","tuic","socks","socks5","anytls" ->
            raw.substringBefore('#')+"#"+URLEncoder.encode(title,"UTF-8").replace("+","%20")
        else -> null
    }
}
