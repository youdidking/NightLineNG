package com.nightline.ng.engines.manager

import android.content.Context
import android.os.SystemClock
import java.io.File
import java.net.InetAddress
import java.net.Proxy
import java.net.ServerSocket
import java.util.concurrent.TimeUnit
import kotlinx.coroutines.*
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import okhttp3.MediaType.Companion.toMediaType
import org.json.JSONObject
import kotlin.concurrent.thread

/** Private, authenticated loopback API of the bundled Arman VPN core. No personal data in logs. */
object FirefoxCore {
    private val gate=Mutex()
    private val http=OkHttpClient.Builder().proxy(Proxy.NO_PROXY).followRedirects(false)
        .followSslRedirects(false).retryOnConnectionFailure(false).callTimeout(12,TimeUnit.SECONDS).build()
    @Volatile private var process:Process?=null
    private var token=""
    private var panel=0
    private var serving=false
    private fun freePort()=ServerSocket(0,1,InetAddress.getByName("127.0.0.1")).use { it.localPort }
    fun alive()=process?.let { runCatching { it.exitValue() }.isFailure }==true
    private fun call(path:String, body:JSONObject?=null,method:String=if(body==null) "GET" else "POST"):JSONObject {
        check(alive() && token.isNotEmpty())
        val req=Request.Builder().url("http://127.0.0.1:$panel/api/$path").header("X-Local-Token",token)
            .method(method,body?.toString()?.toRequestBody("application/json".toMediaType())).build()
        return http.newCall(req).execute().use {
            check(it.isSuccessful)
            val json=it.body?.string().orEmpty()
            if(json.isBlank()) JSONObject() else JSONObject(json)
        }
    }
    private suspend fun ensure(context:Context) {
        if(alive() && token.isNotBlank()) return
        shutdown()
        val dir=File(context.noBackupFilesDir,"firefox").apply { mkdirs() }
        val config=File(dir,"config.json")
        val cfg=if(config.isFile) JSONObject(config.readText()) else JSONObject()
        panel=freePort()
        val local=freePort()
        check(local!=panel)
        val secret=java.util.UUID.randomUUID().toString()
        val hash=org.mindrot.jbcrypt.BCrypt.hashpw(secret,org.mindrot.jbcrypt.BCrypt.gensalt(10))
        cfg.put("dashboard",JSONObject().put("enabled",true).put("listen","127.0.0.1:$panel")
            .put("username","nightline").put("password_hash",hash))
        cfg.put("proxy",(cfg.optJSONObject("proxy") ?: JSONObject()).put("listen","127.0.0.1:$local"))
        val tmp=File(dir,"config.new")
        tmp.writeText(cfg.toString())
        check(tmp.renameTo(config))
        val key=File(dir,"local-api.token")
        if(key.exists()) check(key.delete())
        val bin=File(context.applicationInfo.nativeLibraryDir,"libfox.so")
        val pb=ProcessBuilder(bin.path,"-app","-data-dir",dir.path).directory(dir).redirectErrorStream(true)
        pb.environment()["SSL_CERT_DIR"]="/apex/com.android.conscrypt/cacerts:/system/etc/security/cacerts"
        pb.environment()["HOME"]=dir.path
        val child=pb.start()
        process=child
        thread(isDaemon=true,name="Firefox-output") {
            runCatching { child.inputStream.use { stream -> val buf=ByteArray(4096);while(stream.read(buf)>=0) Unit } }
        }
        try {
            val until=SystemClock.elapsedRealtime()+15000
            while(alive() && SystemClock.elapsedRealtime()<until) {
                if(key.isFile) {
                    token=key.readText().trim()
                    if(token.isNotEmpty() && runCatching { call("settings").getBoolean("dashboard_login_required") }.getOrDefault(false)) return
                }
                delay(150)
            }
            error("Local API unavailable")
        } catch(t:Throwable) { shutdown();throw t }
    }
    suspend fun accountPage(context:Context):String=withContext(Dispatchers.IO) {
        gate.withLock {
            ensure(context)
            val link=call("session/link",JSONObject()).getString("path")
            require(Regex("/app/login/[a-f0-9]{64}").matches(link))
            "http://127.0.0.1:$panel$link#accounts"
        }
    }
    suspend fun releasePage()=withContext(Dispatchers.IO) { gate.withLock { if(!serving) shutdown() } }
    internal suspend fun connect(context:Context,route:ExtraRoute,port:Int,hop:Int?)=gate.withLock {
        ensure(context)
        require(port!=panel)
        val accounts=call("accounts").getJSONArray("accounts")
        check((0 until accounts.length()).any {
            val account=accounts.getJSONObject(it)
            account.optBoolean("active") || account.optString("status")=="ready"
        })
        call("power",JSONObject().put("on",false))
        val cfg=call("settings").getJSONObject("config")
        cfg.getJSONObject("proxy").put("listen","127.0.0.1:$port").put("transport",route.mode)
            .put("ip_version",route.param).put("server","")
        val network=cfg.getJSONObject("network")
        network.put("upstream_proxy_enabled",hop!=null).put("upstream_proxy",hop?.let { "127.0.0.1:$it" }.orEmpty())
        call("settings",JSONObject().put("config",cfg),"PUT")
        call("location",JSONObject().put("country",if(route.choice=="auto") "" else route.choice))
        call("power",JSONObject().put("on",true))
        val until=SystemClock.elapsedRealtime()+65000
        while(alive() && SystemClock.elapsedRealtime()<until) {
            val status=call("status")
            if(status.optJSONObject("proxy")?.optString("listen")=="127.0.0.1:$port" &&
                localSocksReady(port) && (TunnelProbe.socks204Delay(port,"https://www.gstatic.com/generate_204",4500)>0 ||
                TunnelProbe.socks204Delay(port,"https://cp.cloudflare.com/generate_204",4500)>0)) {
                serving=true
                return@withLock
            }
            delay(600)
        }
        error("Firefox VPN timeout")
    }
    @Synchronized internal fun shutdown() {
        val p=process
        process=null
        serving=false
        token=""
        runCatching { p?.outputStream?.close() }
        runCatching { p?.destroy() }
    }
}
