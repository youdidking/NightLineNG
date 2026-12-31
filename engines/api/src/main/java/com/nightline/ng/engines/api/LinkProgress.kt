// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng.engines.api

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

data class LinkStep(val percent:Int,val tor:Int?=null,val recovering:Boolean=false)
object LinkProgress {
    private val current=MutableStateFlow(LinkStep(0))
    val state=current.asStateFlow()
    fun begin(retry:Boolean=false) { current.value=LinkStep(5,recovering=retry) }
    fun reached(value:Int) { current.value=current.value.copy(percent=value,tor=null) }
    fun bootstrap(line:String) {
        if(current.value.percent !in 18..74) return
        val n=line.substringAfter("Bootstrapped ","").substringBefore('%').toIntOrNull() ?: return
        if(n in 0..100 && n>=(current.value.tor ?: 0))
            current.value=current.value.copy(percent=18+n*56/100,tor=n)
    }
}
