// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng

import com.nightline.ng.data.network.NodeAnalyzer
import java.net.ServerSocket
import java.net.InetAddress
import kotlinx.coroutines.*
import org.junit.Assert.*
import org.junit.Test

class ExitRouteTest {
    @Test fun bothProvidersRespectProxyRefusal() = runBlocking {
        // Reject authentication on loopback before a destination can be contacted.
        ServerSocket(0, 2, InetAddress.getByName("127.0.0.1")).use { server ->
            server.soTimeout = 5000
            assertNull(NodeAnalyzer.lookupExit(server.localPort, false))
            for (trace in listOf(false, true)) {
                val request = async(Dispatchers.IO) {
                    NodeAnalyzer.lookupExit(server.localPort, true, trace)
                }
                server.accept().use { client ->
                    client.soTimeout = 3000
                    val input = client.getInputStream()
                    assertEquals(5, input.read())
                    val count = input.read()
                    assertTrue(count > 0)
                    repeat(count) { assertTrue(input.read() >= 0) }
                    client.getOutputStream().write(byteArrayOf(5, -1))
                }
                assertNull(withTimeout(5000) { request.await() })
            }
        }
    }
}
