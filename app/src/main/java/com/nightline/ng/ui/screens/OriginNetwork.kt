// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng.ui.screens

import android.content.Context
import android.net.ConnectivityManager
import android.net.Network
import android.net.NetworkCapabilities
import android.telephony.TelephonyManager
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import com.nightline.ng.data.network.NodeAnalyzer
import java.net.Proxy
import java.net.URL
import javax.net.ssl.HttpsURLConnection
import org.json.JSONObject

internal data class SourceNetwork(val net:Network,val medium:String,val carrier:String)
internal data class SourceAddress(val location:NodeAnalyzer.ExitLocation,val provider:String)

private fun current(ctx:Context,fa:Boolean):SourceNetwork? {
    val cm=ctx.getSystemService(ConnectivityManager::class.java) ?: return null
    val net=cm.activeNetwork ?: return null
    val caps=cm.getNetworkCapabilities(net) ?: return null
    if(!caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_NOT_VPN) ||
        caps.hasTransport(NetworkCapabilities.TRANSPORT_VPN)) return null
    val mobile=caps.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR)
    val kind=when {
        mobile -> L(fa,"دادهٔ همراه","Mobile")
        caps.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) -> "Wi-Fi"
        caps.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET) -> "Ethernet"
        else -> return null
    }
    val carrier=if(mobile) runCatching {
        ctx.getSystemService(TelephonyManager::class.java)?.networkOperatorName.orEmpty()
    }.getOrDefault("") else ""
    return SourceNetwork(net,kind,carrier)
}

@Composable
internal fun physicalNetwork(fa:Boolean):SourceNetwork? {
    val ctx=LocalContext.current.applicationContext
    var source by remember(ctx,fa) { mutableStateOf(runCatching { current(ctx,fa) }.getOrNull()) }
    DisposableEffect(ctx,fa) {
        val cm=ctx.getSystemService(ConnectivityManager::class.java)
        val callback=object:ConnectivityManager.NetworkCallback() {
            private fun update() { source=runCatching { current(ctx,fa) }.getOrNull() }
            override fun onAvailable(network:Network)=update()
            override fun onLost(network:Network)=update()
            override fun onCapabilitiesChanged(network:Network,caps:NetworkCapabilities)=update()
        }
        runCatching { cm?.registerDefaultNetworkCallback(callback) }
        onDispose { runCatching { cm?.unregisterNetworkCallback(callback) } }
    }
    return source
}

// Explicit one-shot lookup. No process-wide network binding or persistent history.
internal fun lookupSource(ctx:Context,source:SourceNetwork,fa:Boolean):SourceAddress? = runCatching {
    if(current(ctx,fa)!=source) return null
    val conn=source.net.openConnection(URL("https://ipwho.is/"),Proxy.NO_PROXY) as HttpsURLConnection
    try {
        conn.instanceFollowRedirects=false
        conn.useCaches=false
        conn.connectTimeout=4500
        conn.readTimeout=4500
        if(conn.responseCode!=200) return null
        val body=conn.inputStream.bufferedReader().use { reader ->
            val buf=CharArray(16384)
            var size=0
            while(size<buf.size) {
                val count=reader.read(buf,size,buf.size-size)
                if(count<0) break
                size+=count
            }
            require(size<buf.size)
            JSONObject(String(buf,0,size))
        }
        if(!body.optBoolean("success") || current(ctx,fa)!=source) return null
        val location=NodeAnalyzer.validExit(body.getString("ip"),body.getString("country_code")) ?: return null
        val provider=body.optJSONObject("connection")?.optString("isp").orEmpty()
            .filter { it.isLetterOrDigit() || it in " .-+&()" }.take(70)
        SourceAddress(location,provider)
    } finally { conn.disconnect() }
}.getOrNull()
