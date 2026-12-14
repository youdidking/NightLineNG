package com.nightline.ng

import com.nightline.ng.data.network.NodeAnalyzer
import com.nightline.ng.engines.api.ProfileConfig
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.ByteArrayInputStream
import java.io.InputStream
import java.net.ServerSocket
import java.util.concurrent.atomic.AtomicInteger
import kotlin.concurrent.thread

/**
 * The delay measurement against a real socket: a hand-written SOCKS5 server
 * on loopback that answers HTTP 204 with keep-alive, so the test can prove
 * the warm request reuses the cold connection (the reference clients' method)
 * instead of opening a second one. No external network, no credentials.
 */
class TunnelPingUnitTests {

    private fun readExact(input: InputStream, n: Int): ByteArray {
        val bytes = ByteArray(n)
        var got = 0
        while (got < n) {
            val read = input.read(bytes, got, n - got)
            if (read < 0) break
            got += read
        }
        return bytes
    }

    private fun readHeaders(input: InputStream): Boolean {
        var matched = 0
        var count = 0
        while (matched < 4 && count < 8192) {
            val b = input.read()
            if (b < 0) return false
            count++
            matched = when {
                b == '\r'.code && (matched == 0 || matched == 2) -> matched + 1
                b == '\n'.code && (matched == 1 || matched == 3) -> matched + 1
                b == '\r'.code -> 1
                else -> 0
            }
        }
        return matched == 4
    }

    /** SOCKS5 + HTTP on loopback; returns port to (connections, requests). */
    private fun fakeSocks(status: Int): Triple<Int, AtomicInteger, AtomicInteger> {
        val server = ServerSocket(0)
        val connections = AtomicInteger(0)
        val requests = AtomicInteger(0)
        thread(isDaemon = true) {
            runCatching {
                while (true) {
                    val socket = server.accept()
                    connections.incrementAndGet()
                    thread(isDaemon = true) {
                        runCatching {
                            socket.soTimeout = 15000
                            val input = socket.getInputStream()
                            val out = socket.getOutputStream()
                            readExact(input, 3)
                            out.write(byteArrayOf(5, 0)); out.flush()
                            val head = readExact(input, 4)
                            if ((head[3].toInt() and 0xFF) == 3) {
                                val len = readExact(input, 1)[0].toInt() and 0xFF
                                readExact(input, len + 2)
                            }
                            out.write(byteArrayOf(5, 0, 0, 1, 127, 0, 0, 1, 0, 80)); out.flush()
                            while (readHeaders(input)) {
                                requests.incrementAndGet()
                                out.write(
                                    "HTTP/1.1 $status X\r\nContent-Length: 0\r\nConnection: keep-alive\r\n\r\n"
                                        .toByteArray(Charsets.US_ASCII)
                                )
                                out.flush()
                            }
                        }
                        runCatching { socket.close() }
                    }
                }
            }
        }
        return Triple(server.localPort, connections, requests)
    }

    @Test
    fun realDelaySendsTwoRequestsOnOneConnection() = runBlocking {
        val (port, connections, requests) = fakeSocks(204)
        val result = NodeAnalyzer.measureRealHttp204Detailed(
            port, "http://example.com/generate_204", 5000
        )
        assertTrue("cold=${result.coldMs} error=${result.error}", result.coldMs > 0)
        assertTrue("warm=${result.warmMs}", result.warmMs > 0)
        assertEquals(minOf(result.coldMs, result.warmMs), result.bestMs)
        assertEquals(1, connections.get())
        assertEquals(2, requests.get())
    }

    @Test
    fun realDelayRefusesABadStatusWithTheStage() = runBlocking {
        val (port, _, _) = fakeSocks(403)
        val result = NodeAnalyzer.measureRealHttp204Detailed(
            port, "http://example.com/generate_204", 5000
        )
        assertEquals(-1, result.bestMs)
        assertEquals("http 403", result.error)
    }

    @Test
    fun responseParserDrainsBodiesAndKnowsReuse() {
        val deadline = System.nanoTime() + 5_000_000_000L
        val two = ByteArrayInputStream(
            ("HTTP/1.1 204 No Content\r\nConnection: keep-alive\r\n\r\n" +
                "HTTP/1.1 204 No Content\r\nConnection: close\r\n\r\n")
                .toByteArray(Charsets.US_ASCII)
        )
        assertEquals(NodeAnalyzer.HttpResponseHead(204, true), NodeAnalyzer.readHttpResponse(two, deadline))
        assertEquals(NodeAnalyzer.HttpResponseHead(204, false), NodeAnalyzer.readHttpResponse(two, deadline))

        val chunked = ByteArrayInputStream(
            ("HTTP/1.1 200 OK\r\nTransfer-Encoding: chunked\r\n\r\n" +
                "5\r\nhello\r\n0\r\n\r\n" +
                "HTTP/1.1 204 No Content\r\n\r\n").toByteArray(Charsets.US_ASCII)
        )
        assertEquals(NodeAnalyzer.HttpResponseHead(200, true), NodeAnalyzer.readHttpResponse(chunked, deadline))
        assertEquals(204, NodeAnalyzer.readHttpResponse(chunked, deadline).code)

        val sized = ByteArrayInputStream(
            "HTTP/1.1 200 OK\r\nContent-Length: 3\r\n\r\nabc".toByteArray(Charsets.US_ASCII)
        )
        assertEquals(NodeAnalyzer.HttpResponseHead(200, true), NodeAnalyzer.readHttpResponse(sized, deadline))
        assertEquals(
            -1,
            NodeAnalyzer.readHttpResponse(ByteArrayInputStream(ByteArray(0)), deadline).code
        )
    }

    /**
     * SOCKS5 on loopback answering a script: one raw HTTP response per
     * request, in order, across connections, and the CONNECT hosts recorded
     * so a test can prove the domain name went into the tunnel unresolved.
     */
    private class ScriptedSocks(
        val port: Int,
        val connections: AtomicInteger,
        val requests: AtomicInteger,
        val hosts: MutableList<String>
    )

    private fun scriptedSocks(responses: List<String>): ScriptedSocks {
        val server = ServerSocket(0)
        val connections = AtomicInteger(0)
        val requests = AtomicInteger(0)
        val hosts = java.util.Collections.synchronizedList(mutableListOf<String>())
        thread(isDaemon = true) {
            runCatching {
                while (true) {
                    val socket = server.accept()
                    connections.incrementAndGet()
                    thread(isDaemon = true) {
                        runCatching {
                            socket.soTimeout = 15000
                            val input = socket.getInputStream()
                            val out = socket.getOutputStream()
                            readExact(input, 3)
                            out.write(byteArrayOf(5, 0)); out.flush()
                            val head = readExact(input, 4)
                            if ((head[3].toInt() and 0xFF) == 3) {
                                val len = readExact(input, 1)[0].toInt() and 0xFF
                                hosts += String(readExact(input, len), Charsets.US_ASCII)
                                readExact(input, 2)
                            }
                            out.write(byteArrayOf(5, 0, 0, 1, 127, 0, 0, 1, 0, 80)); out.flush()
                            while (readHeaders(input)) {
                                val index = requests.getAndIncrement()
                                val response = responses.getOrElse(index) { responses.last() }
                                out.write(response.toByteArray(Charsets.US_ASCII))
                                out.flush()
                            }
                        }
                        runCatching { socket.close() }
                    }
                }
            }
        }
        return ScriptedSocks(server.localPort, connections, requests, hosts)
    }

    private fun http204(): String =
        "HTTP/1.1 204 No Content\r\nContent-Length: 0\r\nConnection: keep-alive\r\n\r\n"

    @Test
    fun realDelayAccepts200AndRetriesAfterABadStatus() = runBlocking {
        // v2rayNG counts 200 or 204, and the second attempt runs whatever
        // the first one did, on a fresh connection after a bad status.
        val ok = scriptedSocks(
            listOf("HTTP/1.1 200 OK\r\nContent-Length: 2\r\nConnection: keep-alive\r\n\r\nok")
        )
        assertTrue(
            NodeAnalyzer.measureRealHttp204Detailed(ok.port, "http://example.com/", 5000).bestMs > 0
        )
        assertEquals(1, ok.connections.get())
        assertEquals(2, ok.requests.get())

        val flaky = scriptedSocks(
            listOf(
                "HTTP/1.1 403 Forbidden\r\nContent-Length: 0\r\nConnection: keep-alive\r\n\r\n",
                http204()
            )
        )
        val result = NodeAnalyzer.measureRealHttp204Detailed(
            flaky.port, "http://example.com/generate_204", 5000
        )
        assertEquals(-1, result.coldMs)
        assertTrue("warm=${result.warmMs} error=${result.error}", result.warmMs > 0)
        assertEquals(result.warmMs, result.bestMs)
        assertEquals(2, flaky.connections.get())
    }

    @Test
    fun realDelayFollowsRedirectsInsideTheTiming() = runBlocking {
        val fake = scriptedSocks(
            listOf(
                "HTTP/1.1 302 Found\r\nLocation: /generate_204\r\nContent-Length: 0\r\n" +
                    "Connection: keep-alive\r\n\r\n",
                http204(),
                http204()
            )
        )
        val result = NodeAnalyzer.measureRealHttp204Detailed(
            fake.port, "http://example.com/old", 5000
        )
        assertTrue("best=${result.bestMs} error=${result.error}", result.bestMs > 0)
        // Attempt one is redirect plus 204; attempt two reuses the connection
        // and is answered by the script's last response.
        assertEquals(1, fake.connections.get())
        assertTrue(fake.requests.get() >= 3)
    }

    @Test
    fun connectionTestShowsDelayFirstThenTheExitFromInsideTheTunnel() = runBlocking {
        val json = """{"ip":"203.0.113.7","country_code":"FR","country":"France"}"""
        val fake = scriptedSocks(
            listOf(
                http204(),
                http204(),
                "HTTP/1.1 200 OK\r\nContent-Type: application/json\r\n" +
                    "Content-Length: ${json.length}\r\nConnection: close\r\n\r\n" + json
            )
        )
        var initial: NodeAnalyzer.ConnectionTestResult? = null
        val result = NodeAnalyzer.testActiveConnection(
            socksPort = fake.port,
            delayUrl = "http://example.com/generate_204",
            ipApiUrl = "http://api.ip.sb/geoip",
            offlineCountry = { ip -> if (ip == "203.0.113.7") "DE" else null },
            onDelay = { initial = it }
        )
        assertTrue(result.delayMs > 0)
        assertEquals(result.delayMs, initial?.delayMs)
        assertEquals(null, initial?.exitIp)
        assertEquals("203.0.113.7", result.exitIp)
        // The offline table wins over the service's own country.
        assertEquals("DE", result.exitCountryCode)
        assertEquals(NodeAnalyzer.CountrySource.OFFLINE_DBIP, result.countrySource)
        // Domain names in the CONNECT: nothing was resolved locally.
        assertEquals(listOf("example.com", "api.ip.sb"), fake.hosts.toList())
    }

    @Test
    fun connectionTestNeverAsksForTheIpWhenTheDelayFailed() = runBlocking {
        val fake = scriptedSocks(
            listOf("HTTP/1.1 403 Forbidden\r\nContent-Length: 0\r\nConnection: close\r\n\r\n")
        )
        val result = NodeAnalyzer.testActiveConnection(
            socksPort = fake.port,
            delayUrl = "http://example.com/generate_204",
            delayFallbackUrl = "http://fallback.example/generate_204",
            ipApiUrl = "http://api.ip.sb/geoip",
            delayTimeoutMs = 1500
        )
        assertEquals(-1, result.delayMs)
        assertEquals(null, result.exitIp)
        assertTrue(result.usedFallbackUrl)
        // Primary and fallback delay hosts only; the IP service was not asked.
        assertTrue(fake.hosts.none { it == "api.ip.sb" })
    }

    @Test
    fun exitIpParsingKeepsUpstreamFieldsAndRefusesHostnames() {
        val info = NodeAnalyzer.parseExitIpInfo(
            """{"query":"2001:db8::1","location":{"country_code":"nl"}}"""
        )
        assertEquals("2001:db8::1", info.ip)
        assertEquals("NL", info.serviceCountryCode)
        assertEquals(null, NodeAnalyzer.parseExitIpInfo("""{"ip":"exit.example.com"}""").ip)
        assertEquals(null, NodeAnalyzer.parseExitIpInfo("not json").ip)
        assertTrue(NodeAnalyzer.parseIpLiteral("::ffff:203.0.113.7") != null)
        assertTrue(NodeAnalyzer.parseIpLiteral("1:2:3:4:5:6:7:8") != null)
        assertEquals(null, NodeAnalyzer.parseIpLiteral("1:2:3"))
        assertEquals(null, NodeAnalyzer.parseIpLiteral("1::2::3"))
        assertEquals(null, NodeAnalyzer.parseIpLiteral("203.0.113.256"))
        assertEquals(null, NodeAnalyzer.parseIpLiteral("fe80::1%wlan0"))
    }

    @Test
    fun tcpPingEligibilityIsV2rayNgs() {
        fun profile(raw: String, chain: String? = null) = ProfileConfig(
            id = "x", name = "X", rawConfig = raw, chainProfileId = chain
        )
        val vless = "vless://11111111-1111-1111-1111-111111111111@127.0.0.1:443?security=tls#x"
        assertTrue(NodeAnalyzer.isTcpPingEligible(profile(vless)))
        assertEquals(false, NodeAnalyzer.isTcpPingEligible(profile(vless, chain = "hop")))
        assertEquals(
            false,
            NodeAnalyzer.isTcpPingEligible(profile(vless.replace("security=tls", "security=tls&alpn=h3")))
        )
        assertTrue(
            NodeAnalyzer.isTcpPingEligible(
                profile(vless.replace("security=tls", "security=tls&alpn=h3%2Ch2"))
            )
        )
        assertEquals(false, NodeAnalyzer.isTcpPingEligible(profile("hysteria2://pw@127.0.0.1:443#x")))
        assertEquals(false, NodeAnalyzer.isTcpPingEligible(profile("""{"outbounds":[]}""")))
    }

    @Test
    fun tcpPingMeasuresLoopbackAndRefusesDeadPort() = runBlocking {
        ServerSocket(0).use { server ->
            val profile = ProfileConfig(
                id = "t", name = "Local",
                rawConfig = "vless://11111111-1111-1111-1111-111111111111@127.0.0.1:${server.localPort}?security=none#x"
            )
            assertTrue(NodeAnalyzer.measureTcpPing(profile, 2000) > 0)
        }
        val deadPort = ServerSocket(0).use { it.localPort }
        val dead = ProfileConfig(
            id = "d", name = "Dead",
            rawConfig = "vless://11111111-1111-1111-1111-111111111111@127.0.0.1:$deadPort?security=none#x"
        )
        assertEquals(-1, NodeAnalyzer.measureTcpPing(dead, 1000))
    }
}
