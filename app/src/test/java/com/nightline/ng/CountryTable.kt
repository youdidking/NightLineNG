// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng.data.network

import java.net.InetAddress

class CountryTable(private val bytes: ByteArray) {

    val month: Int
    private val v4Count: Int
    private val v6Count: Int

    init {
        require(bytes.size >= HEADER) { "country table is truncated" }
        require(String(bytes, 0, 4, Charsets.US_ASCII) == MAGIC) { "country table magic mismatch" }
        require(bytes[4].toInt() == VERSION) { "unsupported country table version" }
        month = u32(5)
        v4Count = u32(9)
        v6Count = u32(13)
        require(v4Count >= 0 && v6Count >= 0) { "country table count out of range" }
        val expected = HEADER.toLong() + v4Count.toLong() * V4_RECORD + v6Count.toLong() * V6_RECORD
        require(expected == bytes.size.toLong()) { "country table size does not match its header" }
    }

    fun lookup(address: InetAddress): String? {
        val raw = address.address ?: return null
        // An IPv4-mapped IPv6 address belongs in the IPv4 table.
        val ip = if (raw.size == 16 && isV4Mapped(raw)) raw.copyOfRange(12, 16) else raw
        return when (ip.size) {
            4 -> search(ip, HEADER, v4Count, V4_RECORD, 4)
            16 -> search(ip, HEADER + v4Count * V4_RECORD, v6Count, V6_RECORD, 16)
            else -> null
        }
    }

    /** Last record whose start is <= [ip], accepted only if [ip] <= its end. */
    private fun search(ip: ByteArray, base: Int, count: Int, record: Int, width: Int): String? {
        var low = 0
        var high = count - 1
        var found = -1
        while (low <= high) {
            val mid = (low + high) ushr 1
            if (compare(bytes, base + mid * record, ip, width) <= 0) {
                found = mid
                low = mid + 1
            } else {
                high = mid - 1
            }
        }
        if (found < 0) return null
        val at = base + found * record
        if (compare(bytes, at + width, ip, width) < 0) return null
        val code = String(bytes, at + width * 2, 2, Charsets.US_ASCII)
        return code.takeIf { it.all { c -> c in 'A'..'Z' } && it != "ZZ" }
    }

    private fun u32(at: Int): Int =
        ((bytes[at].toInt() and 0xFF) shl 24) or ((bytes[at + 1].toInt() and 0xFF) shl 16) or
            ((bytes[at + 2].toInt() and 0xFF) shl 8) or (bytes[at + 3].toInt() and 0xFF)

    private companion object {
        const val MAGIC = "NLGC"
        const val VERSION = 1
        const val HEADER = 17
        const val V4_RECORD = 10
        const val V6_RECORD = 34

        fun isV4Mapped(raw: ByteArray): Boolean =
            (0 until 10).all { raw[it].toInt() == 0 } &&
                raw[10].toInt() == -1 && raw[11].toInt() == -1

        /** Unsigned byte order is numeric order for fixed-width addresses. */
        fun compare(table: ByteArray, at: Int, ip: ByteArray, width: Int): Int {
            for (i in 0 until width) {
                val a = table[at + i].toInt() and 0xFF
                val b = ip[i].toInt() and 0xFF
                if (a != b) return if (a < b) -1 else 1
            }
            return 0
        }
    }
}
