// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng.engines.api

/** One instance per connection. Only repeated failures on an available network trigger recovery. */
class PathHealth {
    private var misses=0
    private var retries=0
    private var nextAttempt=0L
    fun observe(delayMs:Int, online:Boolean, now:Long):Boolean {
        if (delayMs>0) { misses=0; retries=0; nextAttempt=0; return false }
        if (!online) { misses=0; return false }
        if (++misses<3 || now<nextAttempt) return false
        misses=0
        nextAttempt=now+(120_000L shl retries)
        retries=(retries+1).coerceAtMost(3)
        return true
    }
}
