package com.nightline.ng.engines.manager

import android.content.Context
import com.nightline.ng.engines.api.LogBus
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
    internal class Failure(detail:String):IllegalStateException("Firefox VPN · $detail")
    private fun reason(code:String)=when(code) {
        "no_network" -> "Network unavailable"
        "unreachable" -> "Mozilla server unreachable"
        "inside_vpn" -> "Check for another active VPN"
        "upstream_proxy" -> "Entry proxy unavailable"
        "warp" -> "Relay unavailable"
        "location_refused","region" -> "Location unavailable. Try Recommended"
        "sign_in","no_account" -> "Sign in again in Firefox VPN settings"
        "not_entitled" -> "Account lacks VPN access"
        "quota" -> "Account quota exhausted"
        "refused" -> "Server refused connection"
        "server" -> "Mozilla service error"
        "test_site" -> "Connection check unreachable"
        "other","timeout" -> "Mozilla connection timed out"
        "relay_missing" -> "Android relay unavailable"
        "chain_changed" -> "Entry proxy not applied"
        "relay_timeout" -> "WARP could not establish a route to Mozilla"
        else -> "Mozilla connection failed"
    }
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
            if(!it.isSuccessful) throw Failure("Local API · ${path.substringBefore('/')} · HTTP ${it.code}")
            val json=it.body?.string().orEmpty()
            if(json.isBlank()) JSONObject() else if(json.trimStart().startsWith("[")) JSONObject().put("locations",org.json.JSONArray(json)) else JSONObject(json)
        }
    }
    private fun network(cfg:JSONObject,hop:Int?,relay:Boolean=false) {
        val net=cfg.optJSONObject("network") ?: JSONObject()
        net.put("upstream_proxy_enabled",hop!=null).put("upstream_proxy_type","socks5")
            .put("upstream_proxy",hop?.let { "127.0.0.1:$it" }.orEmpty())
            .put("warp_enabled",hop==null).put("warp_only",false).put("warp_always",relay && hop==null)
        cfg.put("network",net)
        // The app owns direct/blocked destinations, not the nested proxy.
        val routing=cfg.optJSONObject("routing") ?: JSONObject()
        routing.put("region","").put("direct",org.json.JSONArray()).put("warp_services",org.json.JSONArray())
            .put("warp_other_ports",false).put("warp",org.json.JSONArray())
        cfg.put("routing",routing)
    }
    private suspend fun ensure(context:Context,hop:Int?=null) {
        if(alive() && token.isNotBlank()) return
        shutdown()
        val dir=File(context.noBackupFilesDir,"firefox").apply { mkdirs() }
        val config=File(dir,"config.json")
        val cfg=if(config.isFile) JSONObject(config.readText()) else JSONObject()
        network(cfg,hop)
        panel=freePort()
        var local=freePort()
        while(local==panel) local=freePort()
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
        pb.environment()["TMPDIR"]=dir.path
        pb.environment()["LD_LIBRARY_PATH"]=bin.parentFile!!.absolutePath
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
            throw Failure("Local service unavailable")
        } catch(t:Throwable) { shutdown();throw t }
    }
    data class Account(val id:String,val email:String,val active:Boolean,val ready:Boolean,val remaining:Long,val limit:Long=0,val unlimited:Boolean=false)
    private fun accounts():List<Account> {
        val rows=call("accounts").optJSONArray("accounts") ?: return emptyList()
        return List(rows.length()) { index ->
            val row=rows.getJSONObject(index)
            val usage=row.optJSONObject("usage")
            val limit=usage?.optLong("limit_bytes",0L) ?: 0L
            Account(row.getString("id"),row.optString("email",row.optString("name")),row.optBoolean("active"),
                row.optString("status")=="ready" || (row.optBoolean("active") && row.optString("status").isBlank()),
                usage?.optLong("remaining_bytes",if(limit>0) 0L else -1L) ?: -1L,limit,usage?.optBoolean("unlimited")==true)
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
        ensure(context,hop)
        require(port!=panel)
        val rows=accounts()
        val account=rows.firstOrNull { it.active && it.ready } ?: rows.firstOrNull { it.ready }
            ?: throw Failure("Open Firefox VPN settings to sign in or renew your account")
        if(!account.active) call("accounts/"+key(account.id)+"/activate",JSONObject())
        currentCoroutineContext().ensureActive()
        if(hop!=null && route.mode in setOf("h3","relay"))
            throw Failure("A custom entry requires Auto, HTTP/2 or HTTP/1.1")
        val methods=FirefoxPlan.methods(route.mode,hop!=null)
        val deadline=SystemClock.elapsedRealtime()+if(hop==null) 195000L else 130000L
        var last="timeout"
        for(transport in methods) {
            currentCoroutineContext().ensureActive()
            if(deadline-SystemClock.elapsedRealtime()<5000L) break
            LogBus.log("Firefox","Starting ${transport.uppercase()} · "+when {
                hop!=null -> "custom entry"
                route.mode=="relay" -> "WARP entry"
                else -> "automatic route"
            })
            last=attempt(route,port,hop,transport,deadline)
            if(last=="ok") {
                serving=true
                return@withLock
            }
            LogBus.log("Firefox","${transport.uppercase()} · ${reason(last)}","WARN")
            if(!FirefoxPlan.retry(last)) break
        }
        throw Failure(reason(last))
    }

    private suspend fun attempt(route:ExtraRoute,port:Int,hop:Int?,transport:String,deadline:Long):String {
        call("power",JSONObject().put("on",false))
        val cfg=call("settings").getJSONObject("config")
        cfg.getJSONObject("proxy").put("listen","127.0.0.1:$port").put("transport",transport)
            .put("ip_version",route.param).put("server","").put("username","").put("password","")
            .put("country",if(route.choice=="auto") "" else route.choice)
        val forceRelay=route.mode=="relay"
        network(cfg,hop,forceRelay)
        call("settings",JSONObject().put("config",cfg),"PUT")
        call("power",JSONObject().put("on",true))
        // Connect clears last_test and schedules the core's own wake and test.
        // A listening socket alone may still belong to a sleeping proxy.
        var stage=""
        var last="timeout"
        var readyAt=0L
        var checked=false
        while(alive() && SystemClock.elapsedRealtime()<deadline) {
            currentCoroutineContext().ensureActive()
            val status=call("status")
            if(status.optBoolean("no_network")) return "no_network"
            val failure=status.optString("connect_failure")
            val warp=status.optJSONObject("warp")
            val starting=warp?.optBoolean("starting")==true
            if(failure.isNotBlank()) return if(failure=="other" && last!="timeout") last else failure
            if(hop==null && warp?.optBoolean("available")!=true) return "relay_missing"
            if(forceRelay && warp?.optBoolean("on")!=true) return "relay_missing"
            if(hop!=null && status.optString("upstream_proxy")!="127.0.0.1:$hop") return "chain_changed"
            val proxy=status.optJSONObject("proxy")
            val wake=proxy?.optString("wake_error_code").orEmpty()
            if(wake.isNotEmpty()) last=wake
            val pending=status.optBoolean("connect_pending")
            val next=when {
                starting -> "Searching for WARP entry"
                pending && warp?.optBoolean("active")==true -> "Connecting via WARP"
                pending -> "Waiting for Mozilla"
                else -> "Checking tunnel"
            }
            if(stage!=next) { stage=next; LogBus.log("Firefox",stage) }
            if(starting) last="relay_timeout"
            else if(last=="relay_timeout" && warp?.optBoolean("ready")==true) last="timeout"
            if(!pending && proxy!=null && proxy.optString("listen")=="127.0.0.1:$port" &&
                status.optJSONObject("state")?.optString("phase")=="running" &&
                (!forceRelay || (warp?.optBoolean("active")==true && warp?.optBoolean("ready")==true))) {
                val now=SystemClock.elapsedRealtime()
                if(readyAt==0L) readyAt=now
                val test=status.optJSONObject("last_test")
                val code=test?.optString("error_code").orEmpty()
                if(code.isNotEmpty()) last=code
                if(!FirefoxPlan.retry(last)) return last
                if(wake.isEmpty() && !proxy.has("sleeping_since") && localSocksReady(port)) {
                    if(test?.optBoolean("ok")==true) return "ok"
                    if(!checked && (code=="test_site" || now-readyAt>=18000L)) {
                        checked=true
                        if(TunnelProbe.socks204Delay(port,"https://cp.cloudflare.com/generate_204",6000)>0) return "ok"
                    }
                }
                if(now-readyAt>=30000L) return last
            }
            delay(if(starting) 1000L else 500L)
        }
        if(!alive()) throw Failure("Local service stopped")
        return last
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

internal object FirefoxPlan {
    fun methods(mode:String, chained:Boolean):List<String> = when {
        mode=="relay" -> listOf("h2")
        mode!="auto" -> listOf(mode)
        chained -> listOf("h2","h1")
        else -> listOf("h2","h3","h1")
    }
    fun retry(code:String)=code !in setOf("sign_in","no_account","not_entitled","quota","region",
        "location_refused","no_network","chain_changed","relay_missing")
}
