// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng.ui.screens

import android.content.Intent
import android.graphics.Bitmap
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.window.DialogProperties
import androidx.compose.ui.window.SecureFlagPolicy
import androidx.core.content.FileProvider
import com.google.zxing.BarcodeFormat
import com.google.zxing.EncodeHintType
import com.google.zxing.qrcode.QRCodeWriter
import com.nightline.ng.data.parser.*
import com.nightline.ng.engines.api.ProfileConfig
import java.io.File
import kotlinx.coroutines.*

@Composable
internal fun ShareNodeQr(node:ProfileConfig,fa:Boolean,close:()->Unit) {
    val ctx=LocalContext.current
    val scope=rememberCoroutineScope()
    var code by remember(node) { mutableStateOf<Bitmap?>(null) }
    var busy by remember { mutableStateOf(true) }
    var failed by remember { mutableStateOf(false) }
    LaunchedEffect(node) {
        code=withContext(Dispatchers.IO) {
            runCatching {
                val value=requireNotNull(if(node.warpWireGuard()) node.warpLink(ctx) else node.portableLink())
                require(value.isNotBlank() && value.toByteArray().size<=2953)
                val width=900
                val bits=QRCodeWriter().encode(value,BarcodeFormat.QR_CODE,width,width,
                    mapOf(EncodeHintType.CHARACTER_SET to "UTF-8",EncodeHintType.MARGIN to 4))
                val colors=IntArray(width*width) { if(bits[it%width,it/width]) android.graphics.Color.BLACK else android.graphics.Color.WHITE }
                Bitmap.createBitmap(colors,width,width,Bitmap.Config.RGB_565)
            }.getOrNull()
        }
        busy=false
    }
    AlertDialog(onDismissRequest=close,properties=DialogProperties(securePolicy=SecureFlagPolicy.SecureOn),
        title={Text(node.name,maxLines=2)},text={Column(Modifier.verticalScroll(rememberScrollState())) {
            val bmp=code
            if(bmp!=null) {
                Image(bmp.asImageBitmap(),"QR",Modifier.fillMaxWidth().aspectRatio(1f))
                Text(L(fa,"این تصویر اطلاعات اتصال را در اختیار گیرنده می‌گذارد.","This image contains connection credentials."))
            } else if(!busy) Text(L(fa,"لینک موجود نیست یا در یک QR جا نمی‌گیرد. از کپی استفاده کنید.","No portable link or too large for one QR. Try copying instead."))
            if(busy) LinearProgressIndicator(Modifier.fillMaxWidth())
            if(failed) Text(L(fa,"ارسال انجام نشد","Could not share"),color=MaterialTheme.colorScheme.error)
        }},confirmButton={Button(enabled=code!=null && !busy,onClick={
            val bmp=code ?: return@Button
            busy=true
            scope.launch {
                try {
                    val uri=withContext(Dispatchers.IO) {
                        val dir=File(ctx.cacheDir,"shareqr").apply { mkdirs() }
                        dir.listFiles()?.filter { it.lastModified()<System.currentTimeMillis()-3600000L }?.forEach { it.delete() }
                        val file=File.createTempFile("node-", ".png",dir)
                        file.outputStream().use { check(bmp.compress(Bitmap.CompressFormat.PNG,100,it)) }
                        FileProvider.getUriForFile(ctx,ctx.packageName+".updates",file)
                    }
                    val intent=Intent(Intent.ACTION_SEND).setType("image/png").putExtra(Intent.EXTRA_STREAM,uri)
                        .addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                    ctx.startActivity(Intent.createChooser(intent,null))
                } catch(c:CancellationException) { throw c } catch(_:Exception) { failed=true }
                finally { busy=false }
            }
        }) { Text(L(fa,"ارسال تصویر","Share image")) }},dismissButton={TextButton(onClick=close) { Text(L(fa,"بستن","Close")) }})
}
