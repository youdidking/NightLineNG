// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng.engines.manager

import java.io.File
import org.junit.Assert.*
import org.junit.Test
import org.junit.Rule
import org.junit.rules.TemporaryFolder

class TorCountriesTest {
    @get:Rule val folder = TemporaryFolder()
    @Test fun shippedTableConvertsBothFamilies() {
        val table = File("../../app/src/main/assets/geoip/country.bin")
        val dir=folder.newFolder()
        val result=table.inputStream().use { TorCountries.prepare(it, dir) }
        assertTrue(result.first.useLines {it.first().matches(Regex("[0-9]+,[0-9]+,[A-Z]{2}"))})
        assertTrue(result.second.useLines {it.first().contains(":")})
        assertEquals(result,table.inputStream().use { TorCountries.prepare(it, dir) })
    }
}
