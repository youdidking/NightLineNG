// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng.ui.screens

import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import com.nightline.ng.core.design.components.NLCard
import com.nightline.ng.data.store.*
import kotlinx.coroutines.*
import java.io.InputStream

@Composable
internal fun DavBackup(store:NightLineStore,fa:Boolean,enabled:Boolean,preview:(ValidatedBackup)->Unit) {
    if (Build.VERSION.SDK_INT < 26) return
    var expanded by remember { mutableStateOf(false) }
    NLCard(title="WebDAV · AES-256-GCM") {
        TextButton(onClick={expanded=!expanded}) {Text(L(fa,if(expanded)"بستن" else "بکاپ رمزگذاری‌شده",if(expanded)"Close" else "Encrypted backup"))}
        if (!expanded) return@NLCard
        var url by remember { mutableStateOf("") }
        var user by remember { mutableStateOf("") }
        var password by remember { mutableStateOf("") }
        var key by remember { mutableStateOf("") }
        var result by remember { mutableStateOf("") }
        var busy by remember { mutableStateOf(false) }
        val scope=rememberCoroutineScope()
        Text(L(fa,"یک فایل جدید با پسوند nldav. روی سرور HTTPS خودت انتخاب کن. کلید بازیابی را جداگانه نگه دار.",
            "Use a new .nldav file on your HTTPS server. Keep the recovery passphrase separately."))
        ToolField("https://…/backup.nldav",url) {url=it}
        ToolField(L(fa,"نام کاربری","Username"),user) {user=it}
        ToolField(L(fa,"رمز WebDAV","DAV password"),password,true) {password=it}
        ToolField(L(fa,"کلید بازیابی جداگانه، حداقل ۱۲ نویسه","Separate passphrase, 12+ characters"),key,true) {key=it}
        fun transfer(upload:Boolean) {
            val dest=url
            val username=user
            val secret=password
            val pass=key
            busy=true
            result=""
            scope.launch {
                try {
                    val validated=withContext(Dispatchers.IO) {
                        val data=if(upload) store.exportBackupJson().toByteArray() else null
                        SecureDav.transfer(dest,username,secret,pass,data)?.let { store.decodeBackup(it.toString(Charsets.UTF_8)) }
                    }
                    if(validated!=null) preview(validated)
                    else result=L(fa,"بکاپ رمزگذاری‌شده ذخیره شد.","Encrypted backup saved.")
                    password=""
                    key=""
                } catch(e:CancellationException){throw e}
                catch(_:Exception){result=L(fa,"انتقال ناموفق بود. آدرس، کلید و نام فایل را بررسی کن.","Transfer failed. Check URL, credentials, file name and passphrase.")}
                finally {busy=false}
            }
        }
        val ready=enabled && !busy && user.isNotBlank() && password.isNotBlank() && key.length >=12 &&
            key != password && runCatching { SecureDav.destination(url) }.isSuccess
        Row {
            Button(onClick={transfer(true)},enabled=ready){Text(L(fa,"ارسال بکاپ","Upload"))}
            TextButton(onClick={transfer(false)},enabled=ready){Text(L(fa,"دریافت و بررسی","Preview restore"))}
        }
        if (busy) LinearProgressIndicator()
        if(result.isNotEmpty()) Text(result)
    }
}

internal fun readRules(stream:InputStream):List<String> {
    val data=java.io.ByteArrayOutputStream()
    val buf=ByteArray(4096)
    while(true) {
        val n=stream.read(buf)
        if(n<0) break
        require(data.size()+n<=100000)
        data.write(buf,0,n)
    }
    val lines=data.toString("UTF-8").removePrefix("\uFEFF").lineSequence()
        .map { it.substringBefore('#').trim() }.filter { it.isNotBlank() && !it.startsWith("//") }
        .distinct().toList()
    require(lines.size in 1..3000 && lines.all { it.length<=255 && Regex("[a-zA-Z0-9.*:_/-]+").matches(it) &&
        !it.contains("://") && ('.' in it || ':' in it) })
    return lines
}

@Composable
internal fun ImportRules(store:NightLineStore,fa:Boolean) {
    val ctx=LocalContext.current
    val scope=rememberCoroutineScope()
    var target by remember { mutableStateOf("proxy") }
    var draft by remember { mutableStateOf(listOf<String>()) }
    var message by remember { mutableStateOf("") }
    val picker=rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if(uri!=null) scope.launch {
            draft=withContext(Dispatchers.IO) {runCatching {
                ctx.contentResolver.openInputStream(uri)?.use(::readRules).orEmpty()
            }.getOrDefault(emptyList())}
            message=if(draft.isEmpty()) L(fa,"فایل معتبر نیست یا بیش از حد بزرگ است.","Invalid or oversized list.") else ""
        }
    }
    NLCard(title=L(fa,"افزودن قواعد از فایل متنی","Append rules from text")) {
        ChoiceChips(listOf("proxy" to L(fa,"پروکسی","Proxy"),"direct" to L(fa,"مستقیم","Direct"),"block" to L(fa,"مسدود","Block")),target){target=it}
        OutlinedButton(onClick={runCatching {picker.launch(arrayOf("text/plain","application/octet-stream"))}.onFailure {message=L(fa,"انتخاب‌گر در دسترس نیست.","Picker unavailable.")}}) {
            Text(L(fa,"انتخاب TXT","Choose TXT"))
        }
        if(draft.isNotEmpty()) {
            draft.take(4).forEachIndexed { index,rule ->
                androidx.compose.material3.ListItem(headlineContent={ Text(rule) },leadingContent={
                    Text((index+1).toString(),color=androidx.compose.material3.MaterialTheme.colorScheme.primary)
                })
            }
            Button(onClick={
                val current=store.settings.value
                val old=when(target) {"proxy"->current.customProxy; "direct"->current.customDirect; else->current.customBlock}
                val merged=(old.lines()+draft).filter(String::isNotBlank).distinct().joinToString("\n")
                if(merged.length>100000) message=L(fa,"فهرست طولانی است.","Too many rules.")
                else {
                    store.updateSettings { when(target) { "proxy"->it.copy(customProxy=merged)
                        "direct"->it.copy(customDirect=merged); else->it.copy(customBlock=merged) } }
                    draft=emptyList()
                    message=L(fa,"فهرست به‌روز شد.","List updated.")
                }
            }) {Text(L(fa,"افزودن","Append")+" · "+draft.size)}
        }
        if(message.isNotEmpty()) SignalNote(message) { message="" }
    }
}
