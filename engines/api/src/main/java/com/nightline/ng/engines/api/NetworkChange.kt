// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
package com.nightline.ng.engines.api

/** Each watchdog owns one tracker. A transient loss never triggers a restart. */
class NetworkChange {
    private var previous: Long? = null
    private var pending: Long? = null

    fun accept(handle: Long?): Boolean {
        if (handle == null || handle == previous) {
            pending = null
            return false
        }
        if (previous == null) {
            previous = handle
            return false
        }
        if (pending != handle) {
            pending = handle
            return false
        }
        pending = null
        previous = handle
        return true
    }
}
