// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng.data.network

import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope

// Keep this path for in-place upgrades. No stored profile or local address table is consulted.
internal object ExitResolver {
    suspend fun liveExit(port:Int):NodeAnalyzer.ExitLocation? = coroutineScope {
        val first=async { NodeAnalyzer.lookupExit(port,true,true) }
        val second=async { kotlinx.coroutines.delay(650); NodeAnalyzer.lookupExit(port,true) }
        val result=kotlinx.coroutines.selects.select<NodeAnalyzer.ExitLocation?> {
            first.onAwait { it }
            second.onAwait { it }
        }
        if(result!=null) { first.cancel();second.cancel();result }
        else first.await() ?: second.await()
    }
}
