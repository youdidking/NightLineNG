// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng

import com.journeyapps.barcodescanner.CaptureActivity
import com.journeyapps.barcodescanner.DecoratedBarcodeView
import com.journeyapps.barcodescanner.Size

class PortraitScanner:CaptureActivity() {
    override fun initializeContent():DecoratedBarcodeView {
        val view=super.initializeContent()
        val metrics=resources.displayMetrics
        val edge=(minOf(metrics.widthPixels,metrics.heightPixels)*0.76f).toInt()
        view.barcodeView.framingRectSize=Size(edge,edge)
        return view
    }
}
