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
    @Volatile private var serving=false
    private fun freePort()=ServerSocket(0,1,InetAddress.getByName("127.0.0.1")).use { it.localPort }
    fun alive()=process?.let { runCatching { it.exitValue() }.isFailure }==true
    private fun call(path:String, body:JSONObject?=null,method:String=if(body==null) "GET" else "POST"):JSONObject {
        check(alive() && token.isNotEmpty())
        val req=Request.Builder().url("http://127.0.0.1:$panel/api/$path").header("X-Local-Token",token)
            .method(method,body?.toString()?.toRequestBody("application/json".toMediaType())).build()
        return http.newCall(req).execute().use {
            check(it.isSuccessful)
            val json=it.body?.string().orEmpty()
            if(json.isBlank()) JSONObject() else if(json.trimStart().startsWith("[")) JSONObject().put("locations",org.json.JSONArray(json)) else JSONObject(json)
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
    data class Account(val id:String,val email:String,val active:Boolean,val ready:Boolean,val remaining:Long)
    private fun accounts():List<Account> {
        val rows=call("accounts").getJSONArray("accounts")
        return List(rows.length()) { index ->
            val row=rows.getJSONObject(index)
            Account(row.getString("id"),row.optString("email",row.optString("name")),row.optBoolean("active"),
                row.optString("status")=="ready" || (row.optBoolean("active") && row.optString("status").isBlank()),
                row.optJSONObject("usage")?.optLong("remaining_bytes",-1L) ?: -1L)
        }
    }
    private fun key(id:String):String {
        require(id.isNotBlank() && id!="." && id!="..")
        return android.net.Uri.encode(id)
    }
    private suspend fun <T> access(ctx:Context,block:()->T):T=withContext(Dispatchers.IO) {
        gate.withLock { ensure(ctx);block() }
    }
    suspend fun list(ctx:Context)=access(ctx) { accounts() }
    suspend fun activate(ctx:Context,id:String)=access(ctx) {
        check(!serving)
        call("accounts/"+key(id)+"/activate",JSONObject())
        accounts()
    }
    suspend fun remove(ctx:Context,id:String)=access(ctx) {
        check(!serving)
        call("accounts/"+key(id),null,"DELETE")
        accounts()
    }
    suspend fun countries(ctx:Context)=access(ctx) {
        val rows=call("locations").getJSONArray("locations")
        List(rows.length()) { rows.getJSONObject(it).optString("code").uppercase() }
            .filter { it in java.util.Locale.getISOCountries() }.distinct()
    }
    suspend fun login(ctx:Context,email:String,password:String)=access(ctx) {
        check(!serving)
        call("signin",JSONObject().put("email",email).put("password",password))
    }
    suspend fun step(ctx:Context,id:String,answer:String?=null)=access(ctx) {
        call("signin/"+key(id),answer?.let { JSONObject().put("value",it) })
    }
    suspend fun cancel(ctx:Context,id:String)=access(ctx) {
        call("signin/"+key(id),null,"DELETE")
        Unit
    }
    suspend fun releasePage()=withContext(Dispatchers.IO) { gate.withLock { if(!serving) shutdown() } }
    internal suspend fun connect(context:Context,route:ExtraRoute,port:Int,hop:Int?)=gate.withLock {
        ensure(context)
        require(port!=panel)
        val rows=accounts()
        val account=rows.firstOrNull { it.active && it.ready } ?: rows.firstOrNull { it.ready }
            ?: error("Sign in to Firefox VPN first")
        if(!account.active) call("accounts/"+key(account.id)+"/activate",JSONObject())
        currentCoroutineContext().ensureActive()
        val methods=when {
            route.mode!="auto" -> listOf(route.mode)
            hop!=null -> listOf("h2","h1")
            else -> listOf("h2","h3","h1")
        }
        for(transport in methods) {
            currentCoroutineContext().ensureActive()
            val ok=try { attempt(route,port,hop,transport,if(methods.size>1) 16000L else 45000L) }
            catch(c:CancellationException) { throw c } catch(e:Exception) { false }
            if(ok) return@withLock
        }
        error("Firefox VPN unavailable")
    }
    private suspend fun attempt(route:ExtraRoute,port:Int,hop:Int?,transport:String,budget:Long):Boolean {
        call("power",JSONObject().put("on",false))
        val cfg=call("settings").getJSONObject("config")
        cfg.getJSONObject("proxy").put("listen","127.0.0.1:$port").put("transport",transport)
            .put("ip_version",route.param).put("server","")
        val network=cfg.getJSONObject("network")
        network.put("upstream_proxy_enabled",hop!=null).put("upstream_proxy",hop?.let { "127.0.0.1:$it" }.orEmpty())
        call("settings",JSONObject().put("config",cfg),"PUT")
        call("location",JSONObject().put("country",if(route.choice=="auto") "" else route.choice))
        call("power",JSONObject().put("on",true))
        val until=SystemClock.elapsedRealtime()+budget
        while(alive() && SystemClock.elapsedRealtime()<until) {
            val status=call("status")
            val failure=status.opt("connect_failure")
            if(failure!=null && failure!=JSONObject.NULL && failure.toString().isNotBlank()) return false
            if(status.optJSONObject("proxy")?.optString("listen")=="127.0.0.1:$port" &&
                localSocksReady(port) && (TunnelProbe.socks204Delay(port,"https://www.gstatic.com/generate_204",4500)>0 ||
                TunnelProbe.socks204Delay(port,"https://cp.cloudflare.com/generate_204",4500)>0)) {
                serving=true
                return true
            }
            delay(600)
        }
        return false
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
