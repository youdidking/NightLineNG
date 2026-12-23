package com.nightline.ng.data.parser

import com.nightline.ng.engines.api.NightLineBase64
import com.nightline.ng.engines.api.ProfileConfig
import java.net.URLEncoder
import kotlinx.serialization.json.*

/** Share only the original interoperable URI. Never include private engine state. */
internal fun ProfileConfig.portableLink():String? {
    val raw=rawConfig.trim()
    fun enc(s:String)=URLEncoder.encode(s,"UTF-8").replace("+","%20")
    wireGuard?.let { wg ->
        if(amneziaWg!=null || wg.privateKey.isBlank() || wg.publicKey.isBlank() || wg.endpoint.isBlank()) return null
        val args=linkedMapOf("publickey" to wg.publicKey,"address" to wg.addresses.ifBlank { wg.address },
            "allowedips" to wg.allowedIps,"mtu" to wg.mtu.toString(),"dns" to wg.dns,"reserved" to wg.reserved,
            "presharedkey" to wg.presharedKey,"persistentkeepalive" to wg.persistentKeepalive.toString())
        val query=args.filterValues { it.isNotBlank() }.entries.joinToString("&") { it.key+"="+enc(it.value) }
        return "wireguard://"+enc(wg.privateKey)+"@"+wg.endpoint+"/?"+query+"#"+enc(name.trim())
    }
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

internal fun ProfileConfig.warpWireGuard() =
    (preferredEngine==com.nightline.ng.engines.api.EngineType.AETHER && aether?.protocol in setOf("WG","WIREGUARD")) ||
        (preferredEngine==com.nightline.ng.engines.api.EngineType.PATT && rawConfig.startsWith("patt://wg/"))

/** Called on IO only after the user explicitly chooses to export keys. */
internal fun ProfileConfig.warpLink(ctx:android.content.Context):String?=runCatching {
    if(!warpWireGuard()) return null
    val cli=rawConfig.startsWith("patt://wg/")
    val file=if(cli) java.io.File(ctx.noBackupFilesDir,"patt/aether-wg.toml") else java.io.File(ctx.filesDir,"aether/aether.toml")
    if(file.length() !in 1L..131072L) return null
    val fields=file.readLines().mapNotNull { line ->
        val key=line.substringBefore('=').trim()
        if(key !in setOf("wg_private_key","wg_peer_public_key","ipv4","ipv6","client_id")) null
        else key to line.substringAfter('=').trim().removeSurrounding("\"").removeSurrounding("'")
    }.toMap()
    fun bytes(key:String,size:Int):ByteArray {
        val value=requireNotNull(NightLineBase64.decode(fields.getValue(key)))
        require(value.size==size && value.any { it.toInt()!=0 })
        return value
    }
    val privateKey=NightLineBase64.encode(bytes("wg_private_key",32))
    val publicKey=NightLineBase64.encode(bytes("wg_peer_public_key",32))
    val addr=listOfNotNull(fields["ipv4"]?.takeIf { it.isNotBlank() }?.substringBefore('/')?.plus("/32"),
        fields["ipv6"]?.takeIf { it.isNotBlank() }?.substringBefore('/')?.plus("/128"))
    val peer=(if(cli) routeOptions?.peer else aether?.manualEndpoint).orEmpty().ifBlank { "engage.cloudflareclient.com:2408" }
    val wg=com.nightline.ng.engines.api.WireGuardParams(privateKey,publicKey,addr.first(),peer,
        addresses=addr.joinToString(","),allowedIps="0.0.0.0/0,::/0",
        reserved=if(fields["client_id"].isNullOrEmpty()) "" else bytes("client_id",3).joinToString(",") { (it.toInt() and 255).toString() })
    copy(wireGuard=wg).portableLink()?.takeIf { UniversalConfigParser.parsePayload(it).singleOrNull()?.wireGuard!=null }
}.getOrNull()
