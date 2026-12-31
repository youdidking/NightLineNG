// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng.engines.manager

import android.content.Context
import android.os.Build
import java.io.File
import kotlinx.serialization.json.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/** Only explicit, bounded settings are accepted. No shell parsing or user-provided command lines. */
object PattRuntime {
    val modes = listOf("psiphon","tor","wg","masque","gool","gool-classic","mim")
    private val pattern = Regex("patt://(psiphon|tor|wg|masque|gool|gool-classic|mim)/(auto|[A-Z]{2})/(auto|direct|cdn|conduit|h2|h3)/(auto|first|never)")
    private val extras=Regex("([01])/([01])/([01])/(auto|on|off)/(auto|only|off)/(90|180|300)/(auto|alternate)")
    fun valid(raw:String):Boolean {
        val base=raw.substringBefore('?')
        val match=pattern.matchEntire(base) ?: return false
        if(base!=raw && !extras.matches(raw.substringAfter('?'))) return false
        val (mode,region,transport,bridge)=match.destructured
        return when(mode) {
            "psiphon" -> transport in setOf("auto","direct","cdn","conduit") && bridge=="auto"
            "tor" -> transport=="auto" && region=="auto"
            else -> bridge=="auto" && transport in setOf("auto","h2","h3") && base==raw
        }
    }
    fun options(raw:String):List<String> {
        require(valid(raw))
        return raw.substringAfter('?',"0/0/0/auto/auto/180/auto").split('/')
    }
    /**
     * Psiphon options for a built-in profile: the stored [stored] options win,
     * otherwise the legacy extras encoded in the raw URI are honoured so
     * profiles created before 1.2.7 keep behaving exactly as before.
     */
    fun psiphonOptions(raw:String,stored:com.nightline.ng.engines.api.PsiphonOptions?=null):
        com.nightline.ng.engines.api.PsiphonOptions {
        if(stored!=null) return stored.normalized()
        val o=options(raw)
        return com.nightline.ng.engines.api.PsiphonOptions(
            beastMode=o[0]=="1",
            disableTimeouts=o[1]=="1",
            fetchServerListOnConnect=o[2]=="1",
            tactics=o[3],
            establishTimeoutSeconds=o[5].toInt(),
            conduitTimeoutSeconds=o[5].toInt(),
            alternateDns=o[6]=="alternate"
        ).normalized()
    }

    fun overlay(raw:String,preferred:JsonObject?=null,
                stored:com.nightline.ng.engines.api.PsiphonOptions?=null):String {
        val method=raw.substringBefore('?').split('/').getOrNull(4) ?: "auto"
        val options=psiphonOptions(raw,stored)
        return buildJsonObject {
            if(method=="auto" || method=="cdn" || method=="direct" ||
                com.nightline.ng.engines.api.PsiphonProtocols.anyCdnFronting(options.customProtocols)) {
                put("FrontedMeekCDNScanUseBuiltInSpec",true)
                if(preferred!=null) put("FrontedMeekCDNScanSpec",preferred)
            }
            // Every Shir-o-Khorshid parameter the core consumes: protocol
            // limit (preset or custom list), tactics, Beast workers, slow
            // network lambda, establishment/conduit timeout, censored-country
            // relay rejection, custom CDN scan spec, alternate DNS and the
            // diagnostic notices the detailed log is built from.
            options.applyTo(this,method)
            if(preferred!=null) {
                // The catalog choice is more specific than the free-form lists.
                put("FrontedMeekCDNScanSpec",preferred)
                put("FrontedMeekDialOverridesProbability",1.0)
            }
        }.toString()
    }
    fun home(ctx:Context) = File(ctx.noBackupFilesDir,"patt").apply { mkdirs() }

    fun prepare(context:Context, raw:String, port:Int,
                stored:com.nightline.ng.engines.api.PsiphonOptions?=null):List<String> {
        require(Build.VERSION.SDK_INT>=29) { "This mode requires Android 10+" }
        val o=options(raw)
        val (mode,region,transport,bridges)=requireNotNull(pattern.matchEntire(raw.substringBefore('?'))).destructured
        val psiphon=if(mode=="psiphon") psiphonOptions(raw,stored) else null
        val args=mutableListOf(File(context.applicationInfo.nativeLibraryDir,"libpatt.so").absolutePath,
            "--bind","127.0.0.1:$port","--log-level",
            // The detailed Psiphon log is built from the core's diagnostic
            // notices, which the engine only prints at debug level.
            if(psiphon?.diagnosticLog==true) "debug" else "info")
        when(mode) {
            "psiphon" -> {
                require(transport in listOf("auto","direct","cdn","conduit"))
                args.addAll(listOf("--psiphon-only","--psiphon-mode",if(transport=="conduit") "auto" else transport))
                val tactics=psiphon?.tactics ?: o[3]
                if(tactics!="auto") args.addAll(listOf("--psiphon-tactics",if(tactics=="on") "1" else "0"))
                if(psiphon?.fetchServerListOnConnect!=true) {
                val entries=File(home(context),"servers.txt")
                val tmp=File(home(context),"entries.tmp")
                context.assets.open("patt/entries.txt").use { src -> tmp.outputStream().use { dest -> src.copyTo(dest) } }
                check(tmp.length()>0 && tmp.renameTo(entries))
                args.addAll(listOf("--psiphon-server-entries",entries.absolutePath))
                }
                if(region!="auto") args.addAll(listOf("--psiphon-region",region))
                val cdnIps=com.nightline.ng.engines.api.PsiphonOptions.parseCdnIps(psiphon?.cdnIps.orEmpty())
                val cdnSnis=com.nightline.ng.engines.api.PsiphonOptions.parseCdnSnis(psiphon?.cdnSnis.orEmpty())
                if(cdnIps.isNotEmpty()) args.addAll(listOf("--psiphon-cdn-ips",cdnIps.joinToString(",")))
                if(cdnIps.isNotEmpty() && cdnSnis.isNotEmpty())
                    args.addAll(listOf("--psiphon-cdn-sni",cdnSnis.joinToString(",")))
            }
            "tor" -> {
                args.add("--tor-only")
                if(bridges!="never" && o[4]!="auto") args.addAll(listOf("--tor-relays",o[4]))
                if(bridges=="first") args.add("--tor-bridges")
                if(bridges=="never") args.add("--no-tor-bridges")
            }
            else -> {
                args.addAll(listOf("--protocol",if(mode=="gool-classic") "gool" else mode))
                if(mode=="gool-classic") args.add("--gool-classic")
                if(transport=="h2") args.add("--h2")
                if(transport=="h3") args.add("--h3")
                if(region!="auto") args.addAll(listOf("--exit-loc",region))
            }
        }
        return args
    }

    fun environment(ctx:Context,pb:ProcessBuilder,raw:String?=null,dir:File=home(ctx),route:com.nightline.ng.engines.api.RouteOptions?=null,
                    stored:com.nightline.ng.engines.api.PsiphonOptions?=null) {
        val native=ctx.applicationInfo.nativeLibraryDir
        pb.directory(dir)
        pb.environment().apply {
            put("PATTNG_AETHER_OWNER",android.os.Process.myPid().toString())
            if(raw!=null) put("PATTNG_AETHER_SESSION","1")
            if(raw!=null && raw.startsWith("patt://psiphon/")) {
                val file=File(dir,"psiphon-overlay.json")
                val preferred=route?.takeIf { it.cdnGroup.isNotBlank() }?.let { selection ->
                    val catalog=ctx.assets.open("cdn_catalog.json").bufferedReader().use { Json.parseToJsonElement(it.readText()).jsonObject }
                    val group=catalog.getValue(selection.cdnGroup).jsonObject
                    buildJsonObject {
                        put("IPCandidates",if(selection.cdnIp.isEmpty()) group.getValue("IPCandidates") else
                            JsonArray(listOf(JsonPrimitive(selection.cdnIp))))
                        put("SNIServerNames",if(selection.sni.isEmpty()) group.getValue("SNIServerNames") else
                            JsonArray(listOf(JsonPrimitive(selection.sni))))
                    }
                }
                file.writeText(overlay(raw,preferred,stored))
                val parts=raw.substringBefore('?').split('/')
                val options=psiphonOptions(raw,stored)
                com.nightline.ng.engines.api.LogBus.log("Psiphon",
                    "Starting · "+options.logSummary(parts[4],parts.getOrElse(3){""}.takeIf { it!="auto" }.orEmpty())+
                    " · cdnGroup="+(route?.cdnGroup?.takeIf { it.isNotBlank() } ?: "auto"))
                put("AETHER_PSIPHON_CONFIG",file.absolutePath)
            }
            put("HOME",dir.absolutePath)
            put("TMPDIR",ctx.cacheDir.absolutePath)
            put("AETHER_CONFIG",File(dir,"aether.toml").absolutePath)
            put("AETHER_MASQUE_CONFIG",File(dir,"aether-masque.toml").absolutePath)
            put("AETHER_WG_CONFIG",File(dir,"aether-wg.toml").absolutePath)
            put("AETHER_PSIPHON_BIN",File(native,"libpsiphon-tunnel-core.so").absolutePath)
            put("AETHER_PSIPHON_DIR",File(dir,"psiphon").apply { mkdirs() }.absolutePath)
            put("LD_LIBRARY_PATH",native)
            put("AETHER_TOR_PT",listOf("obfs4","snowflake","webtunnel","meek_lite","obfs3","scramblesuit")
                .joinToString(";") { "$it="+File(native,"liblyrebird.so").absolutePath })
            put("SSL_CERT_DIR","/apex/com.android.conscrypt/cacerts:/system/etc/security/cacerts")
        }
    }

    private val registering=java.util.concurrent.atomic.AtomicBoolean(false)
    fun keys(mode:String):List<String> = when(mode) {
        "wg" -> listOf("aether-wg.toml")
        "masque" -> listOf("aether-masque.toml")
        "gool" -> keys("masque")+"aether-masque-gool.toml"
        "gool-classic" -> keys("wg")+"aether-wg-secondary.toml"
        "mim" -> keys("masque")+"aether-masque-secondary.toml"
        else -> error("Invalid mode")
    }
    suspend fun register(ctx:Context,mode:String):String=withContext(Dispatchers.IO) {
        if(Build.VERSION.SDK_INT<29 || mode !in modes.drop(2) || !registering.compareAndSet(false,true)) return@withContext "busy"
        var process:Process?=null
        val tmp=File(ctx.noBackupFilesDir,"renew-"+java.util.UUID.randomUUID())
        try {
            check(tmp.mkdirs())
            val pb=ProcessBuilder(File(ctx.applicationInfo.nativeLibraryDir,"libpatt.so").absolutePath,
                "--register",mode,"--log-level","info")
            environment(ctx,pb,dir=tmp)
            val p=pb.redirectErrorStream(true).start()
            process=p
            p.outputStream.close()
            val status=java.util.concurrent.atomic.AtomicReference("failed")
            val reader=kotlin.concurrent.thread(isDaemon=true) {
                runCatching { p.inputStream.bufferedReader().useLines { lines -> lines.forEach { line ->
                    when {
                        line.contains("429") -> status.set("rate")
                        line.contains("403") -> status.set("denied")
                        line.contains("certificate",true) -> status.set("tls")
                        line.contains("timeout",true) -> status.set("timeout")
                    }
                } } }
            }
            val deadline=android.os.SystemClock.elapsedRealtime()+240000
            while(p.isAlive) {
                if(android.os.SystemClock.elapsedRealtime()>=deadline) return@withContext "timeout"
                delay(200)
            }
            reader.join(500)
            if(p.exitValue()!=0) return@withContext status.get()
            val names=keys(mode)
            if(names.any { File(tmp,it).length()==0L }) return@withContext "missing"
            val dest=home(ctx)
            val done=mutableListOf<String>()
            try {
                for(name in names) {
                    val old=File(dest,name)
                    if(old.exists()) old.copyTo(File(tmp,"backup-"+name))
                    check(File(tmp,name).renameTo(old))
                    done.add(name)
                }
            } catch(ex:Exception) {
                for(name in done) {
                    val backup=File(tmp,"backup-"+name)
                    if(backup.exists()) backup.renameTo(File(dest,name)) else File(dest,name).delete()
                }
                throw ex
            }
            "ok"
        } catch (cancel:kotlinx.coroutines.CancellationException) { throw cancel } catch (_: Exception) { "failed" } finally {
            runCatching { process?.destroyForcibly() }
            runCatching { tmp.deleteRecursively() }
            registering.set(false)
        }
    }
}
