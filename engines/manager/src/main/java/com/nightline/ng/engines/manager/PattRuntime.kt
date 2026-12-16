package com.nightline.ng.engines.manager

import android.content.Context
import android.os.Build
import java.io.File
import java.util.concurrent.TimeUnit
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/** Only explicit, bounded settings are accepted. No shell parsing or user-provided command lines. */
object PattRuntime {
    val modes = listOf("psiphon","tor","wg","masque","gool","gool-classic","mim")
    private val pattern = Regex("patt://(psiphon|tor|wg|masque|gool|gool-classic|mim)/(auto|[A-Z]{2})/(auto|direct|cdn|h2|h3)/(auto|first|never)")
    fun valid(raw:String) = pattern.matches(raw)
    fun home(ctx:Context) = File(ctx.noBackupFilesDir,"patt").apply { mkdirs() }

    fun prepare(context:Context, raw:String, port:Int):List<String> {
        require(Build.VERSION.SDK_INT>=29) { "PattNG requires Android 10+" }
        val (mode,region,transport,bridges)=requireNotNull(pattern.matchEntire(raw)).destructured
        val args=mutableListOf(File(context.applicationInfo.nativeLibraryDir,"libpatt.so").absolutePath,
            "--bind","127.0.0.1:$port","--log-level","info")
        when(mode) {
            "psiphon" -> {
                require(transport in listOf("auto","direct","cdn"))
                val entries=File(home(context),"servers.txt")
                val tmp=File(home(context),"entries.tmp")
                context.assets.open("patt/entries.txt").use { src -> tmp.outputStream().use { dest -> src.copyTo(dest) } }
                check(tmp.length()>0 && tmp.renameTo(entries))
                args.addAll(listOf("--psiphon-only","--psiphon-mode",transport,"--psiphon-server-entries",entries.absolutePath))
                if(region!="auto") args.addAll(listOf("--psiphon-region",region))
            }
            "tor" -> {
                args.add("--tor-only")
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

    fun environment(ctx:Context,pb:ProcessBuilder) {
        val dir=home(ctx)
        val native=ctx.applicationInfo.nativeLibraryDir
        pb.directory(dir)
        pb.environment().apply {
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
    suspend fun register(ctx:Context,mode:String):Boolean=withContext(Dispatchers.IO) {
        if(Build.VERSION.SDK_INT<29 || mode !in modes.drop(2) || !registering.compareAndSet(false,true)) return@withContext false
        var process:Process?=null
        try {
            val pb=ProcessBuilder(File(ctx.applicationInfo.nativeLibraryDir,"libpatt.so").absolutePath,"--register",mode)
            environment(ctx,pb)
            val p=pb.redirectErrorStream(true).redirectOutput(File("/dev/null")).start()
            process=p
            p.waitFor(90,TimeUnit.SECONDS) && p.exitValue()==0
        } catch (_:Exception) { false }
        finally {
            runCatching { process?.destroyForcibly() }
            registering.set(false)
        }
    }
}
