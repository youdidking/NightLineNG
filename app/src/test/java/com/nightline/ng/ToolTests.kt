// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng

import com.nightline.ng.data.store.SecureDav
import com.nightline.ng.ui.screens.readRules
import org.junit.Assert.*
import org.junit.Test

class ToolTests {
    @Test fun authenticatedBackup() {
        val pass = "demo passphrase for local test"
        val bytes = "بازیابی".toByteArray()
        val data = SecureDav.seal(bytes,pass)
        assertArrayEquals(bytes,SecureDav.open(data,pass))
        assertFalse(data.contentEquals(SecureDav.seal(bytes,pass)))
        data[data.lastIndex] = (data.last().toInt() xor 1).toByte()
        assertTrue(runCatching {SecureDav.open(data,pass)}.isFailure)
    }
    @Test fun restrictBackupTargets() {
        assertEquals("example.org", SecureDav.destination("https://example.org/a.nldav").host)
        listOf("http://example.org/a.nldav","https://user:pass@example.org/a.nldav",
            "https://example.org/data.json").forEach { assertTrue(runCatching {SecureDav.destination(it)}.isFailure) }
    }
    @Test fun jsonDnsRequiresRelevantAnswer() {
        val doc="""{"Status":0,"Answer":[{"name":"example.com.","type":1,"data":"192.0.2.5"}]}"""
        val analyzer=com.nightline.ng.data.network.NodeAnalyzer
        assertTrue(analyzer.validJsonDns(doc))
        assertFalse(analyzer.validJsonDns(doc.replace("example.com","example.net")))
        assertFalse(analyzer.validJsonDns(doc.replace("192.","300.")))
        assertFalse(analyzer.validJsonDns("not JSON"))
    }
    @Test fun textList() {
        assertEquals(listOf("example.org","192.0.2.0/24"),readRules("\uFEFFexample.org # test\nexample.org\n192.0.2.0/24".byteInputStream()))
        assertTrue(runCatching{readRules("https://example.org".byteInputStream())}.isFailure)
        assertTrue(runCatching{readRules("a".repeat(100001).byteInputStream())}.isFailure)
    }
}
