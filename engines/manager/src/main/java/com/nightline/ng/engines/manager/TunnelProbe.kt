// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng.engines.manager

import java.net.Socket
import java.net.URI
import java.net.InetSocketAddress
import javax.net.ssl.SSLSocket
import javax.net.ssl.SSLSocketFactory

object TunnelProbe {
    fun socks204Delay(socksPort: Int, url: String, timeoutMs: Long): Int = runCatching {
        val uri = URI(url)
        val host = uri.host?.removeSurrounding("[","]") ?: return -1
        val https = uri.scheme == "https"
        val port = if (uri.port > 0) uri.port else if (https) 443 else 80
        val hostBytes = host.toByteArray(Charsets.US_ASCII)
        if (hostBytes.isEmpty() || hostBytes.size > 255) return -1
        val deadline = System.nanoTime() + timeoutMs.coerceIn(500L, 30000L) * 1_000_000L
        fun remainingMs(): Int = ((deadline - System.nanoTime()) / 1_000_000L).toInt()
        // Time the request only after the SOCKS and optional TLS handshakes.
        Socket().use { plain ->
            plain.tcpNoDelay = true
            plain.connect(InetSocketAddress("127.0.0.1", socksPort), remainingMs().coerceAtLeast(1))
            plain.soTimeout = remainingMs().coerceAtLeast(1)
            val out = plain.getOutputStream()
            val input = plain.getInputStream()
            fun readExact(n: Int): ByteArray {
                val bytes = ByteArray(n); var got = 0
                while (got < n) {
                    if (remainingMs() <= 0) error("deadline")
                    plain.soTimeout = remainingMs().coerceAtLeast(1)
                    val read = input.read(bytes, got, n - got)
                    if (read < 0) error("closed")
                    got += read
                }
                return bytes
            }
            out.write(byteArrayOf(5, 1, 0)); out.flush()
            val greeting = readExact(2)
            if (greeting[0].toInt() != 5 || greeting[1].toInt() != 0) return -1
            out.write(byteArrayOf(5, 1, 0, 3, hostBytes.size.toByte()))
            out.write(hostBytes)
            out.write(byteArrayOf((port shr 8).toByte(), port.toByte())); out.flush()
            val head = readExact(4)
            if (head[0].toInt() != 5 || head[1].toInt() != 0) return -1
            val bound = when (head[3].toInt()) {
                1 -> 4; 4 -> 16; 3 -> readExact(1)[0].toInt() and 0xFF; else -> return -1
            }
            readExact(bound + 2)
            val socket: Socket = if (!https) plain else {
                val tls = (SSLSocketFactory.getDefault() as SSLSocketFactory)
                    .createSocket(plain, host, port, true) as SSLSocket
                tls.sslParameters = tls.sslParameters.apply {
                    endpointIdentificationAlgorithm = "HTTPS"
                }
                tls.soTimeout = remainingMs().coerceAtLeast(1)
                tls.startHandshake()
                tls
            }
            val path = (uri.rawPath?.takeIf { it.isNotBlank() } ?: "/") +
                (uri.rawQuery?.let { "?$it" } ?: "")
            val hostHeader = (if (host.contains(':')) "[$host]" else host)+
                (if(port==(if(https) 443 else 80)) "" else ":$port")
            socket.soTimeout = remainingMs().coerceAtLeast(1)
            val start=System.nanoTime()
            socket.getOutputStream().apply {
                write(("GET $path HTTP/1.1\r\nHost: $hostHeader\r\n" +
                    "Cache-Control: no-cache\r\nConnection: close\r\n\r\n")
                    .toByteArray(Charsets.US_ASCII))
                flush()
            }
            val line = StringBuilder()
            val stream = socket.getInputStream()
            var firstByte=0L
            while (line.length < 256) {
                if (remainingMs() <= 0) return -1
                socket.soTimeout=remainingMs().coerceAtLeast(1)
                val b = stream.read()
                if(firstByte==0L) firstByte=System.nanoTime()
                if (b < 0) return -1
                if (b == '\n'.code) break
                if (b != '\r'.code) line.append(b.toChar())
            }
            if(line.length>=256 || !line.startsWith("HTTP/1.")) return -1
            val code = line.toString().split(' ').getOrNull(1)?.toIntOrNull()
            if (code == 204) ((firstByte-start)/1_000_000L).toInt().coerceAtLeast(1) else -1
        }
    }.getOrDefault(-1)

}
