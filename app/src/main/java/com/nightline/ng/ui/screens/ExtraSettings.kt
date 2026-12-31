// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng.ui.screens

import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.compose.ui.window.SecureFlagPolicy
import com.nightline.ng.engines.vec.model.VectorCatalog
import com.nightline.ng.core.design.components.NLCard
import com.nightline.ng.data.store.NightLineStore
import com.nightline.ng.engines.api.*
import com.nightline.ng.engines.manager.ExtraRoute
import com.nightline.ng.engines.manager.FirefoxCore
import java.util.UUID
import kotlinx.coroutines.*

// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
internal const val NIGHTLINE_CREDIT="NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit."

@Composable
internal fun ExtraSettings(store:NightLineStore,fa:Boolean,fox:Boolean,targetId:String?=null,done:()->Unit={}) {
    val saved by store.profiles.collectAsState()
    val selected by store.selectedProfileId.collectAsState()
    val vectors=VectorCatalog.VECTOR_REGISTRY
    var choice by remember(fox) { mutableStateOf(if(fox) "auto" else vectors.first().vectorId) }
    var split by remember(fox) { mutableStateOf("auto") }
    var expanded by remember(fox) { mutableStateOf(false) }
    var mode by remember(fox) { mutableStateOf("auto") }
    var param by remember(fox) { mutableStateOf(if(fox) "auto" else "400") }
    var mask by remember(fox) { mutableStateOf("off") }
    var jitter by remember(fox) { mutableStateOf("20") }
    var tls by remember(fox) { mutableStateOf("normal") }
    val target=saved.find { it.id==(targetId ?: selected) }
    LaunchedEffect(target?.id,fox) {
        val existing=if(fox) target?.rawConfig else target?.dpiRoute
        val r=existing?.let { ExtraRoute.parse(it) } ?: return@LaunchedEffect
        if(r.kind!=(if(fox) "firefox" else "vec")) return@LaunchedEffect
        if(r.choice in ExtraRoute.masks) mask=r.choice else {
            mask="off"
            choice=r.choice
            split=r.hello
            mode=r.mode
            param=if(fox) r.param else r.param.substringBefore('_')
            jitter=r.param.split('_').getOrNull(1) ?: "20"
            tls=r.param.split('_').getOrNull(2) ?: "normal"
        }
    }
    var pick by remember { mutableStateOf(false) }
    val ctx=LocalContext.current.applicationContext
    var accounts by remember { mutableStateOf(false) }
    var reload by remember { mutableStateOf(0) }
    var rows by remember { mutableStateOf(emptyList<FirefoxCore.Account>()) }
    var remove by remember { mutableStateOf<FirefoxCore.Account?>(null) }
    var countries by remember { mutableStateOf(emptyList<String>()) }
    var loading by remember { mutableStateOf(false) }
    var problem by remember { mutableStateOf(false) }
    val scope=rememberCoroutineScope()
    if(fox) {
        LaunchedEffect(reload) {
            loading=true
            problem=false

            try {
                rows=FirefoxCore.list(ctx)
                countries=if(rows.any { it.ready }) FirefoxCore.countries(ctx) else emptyList()
            } catch(c:CancellationException) { throw c } catch(e:Exception) { problem=true }
            finally { loading=false }
        }
        LaunchedEffect(Unit) {
            try { awaitCancellation() } finally { withContext(NonCancellable) { FirefoxCore.releasePage() } }
        }
    }
    var status by remember(choice,mode,param,mask,jitter,tls,if(fox) null else target?.id) { mutableStateOf("") }
    val route=when {
        fox -> ExtraRoute("firefox",choice,mode,param,split)
        mask!="off" -> ExtraRoute("vec",mask,"fixed","preset")
        else -> ExtraRoute("vec",choice,mode,if(jitter=="20" && tls=="normal") param else "${param}_${jitter}_$tls")
    }
    NLCard {
        if(fox) {
            val active=rows.firstOrNull { it.active } ?: rows.firstOrNull { it.ready }
            val exact=saved.firstOrNull { it.rawConfig==route.uri && it.id==selected }
                ?: saved.firstOrNull { it.rawConfig==route.uri }
            val via=exact?.chainProfileId?.let { id -> saved.find { it.id==id } }
            FirefoxHeader(fa,choice,mode,active,via?.name ?: exact?.dpiRoute?.let { "TCP" })
            if(via!=null || exact?.dpiRoute!=null) {
                OutlinedButton(onClick={
                    val node=exact ?: return@OutlinedButton
                    val direct=saved.firstOrNull { it.rawConfig==route.uri && it.chainProfileId==null && it.dpiRoute==null }
                    if(direct!=null) store.selectProfile(direct.id)
                    else {
                        val copy=node.copy(id=UUID.randomUUID().toString(),name=node.name+" · "+L(fa,"مستقیم","Direct"),
                            group="Built-in",chainProfileId=null,dpiRoute=null,lastPingMs=null,lastTestedMillis=null,
                            lastTestType=null,successCount=0,failureCount=0)
                        store.addProfile(copy)
                        store.selectProfile(copy.id)
                    }
                }) { Text(L(fa,"انتخاب نسخهٔ مستقیم","Select direct profile")) }
            }
            NLCard(title=L(fa,"حساب Mozilla","Mozilla account")) {
            if(loading) LinearProgressIndicator(Modifier.fillMaxWidth())
            rows.forEach { row ->
                val title=(if(row.active) "✓ " else "")+row.email+
                    (if(!row.ready) L(fa," · ورود مجدد"," · Sign in again") else if(row.unlimited) L(fa," · نامحدود"," · Unlimited") else if(row.limit<=0 && row.remaining>=0) " · "+(row.remaining/1048576)+" MB" else "")
                Surface(color=if(row.active) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant,shape=MaterialTheme.shapes.large) {
                Column(Modifier.fillMaxWidth().padding(10.dp)) {
                TextButton(enabled=!loading && row.ready && !row.active,onClick={
                    loading=true
                    scope.launch {
                        try { rows=FirefoxCore.activate(ctx,row.id);reload++ }
                        catch(c:CancellationException) { throw c } catch(e:Exception) { problem=true }
                        finally { loading=false }
                    }
                }) { Text(title) }
                if(row.limit>0L && row.remaining>=0L) {
                    LinearProgressIndicator(progress={ (row.remaining.toFloat()/row.limit).coerceIn(0f,1f) },modifier=Modifier.fillMaxWidth())
                    Text("${row.remaining/1048576} / ${row.limit/1048576} MB",style=MaterialTheme.typography.labelSmall)
                }
                TextButton(enabled=!loading,onClick={remove=row}) { Text(L(fa,"حذف از دستگاه","Remove from device")) }
            } } }
            if(problem) Text(L(fa,"دریافت اطلاعات کامل نشد. شبکه را بررسی کنید.","Could not fetch all details. Check the network."))
            Row {
                OutlinedButton(onClick={accounts=true},enabled=!loading) { Text(L(fa,"ورود با Mozilla","Mozilla sign-in")) }
                TextButton(onClick={reload++},enabled=!loading) { Text(L(fa,"تازه‌سازی","Refresh")) }
            }
            }
            NLCard(title=L(fa,"موقعیت خروجی","Exit location")+" · "+countries.size) {
            if(choice.length==2) CountryBadge(choice)
            ChoiceChips(listOf("auto" to L(fa,"پیشنهادی","Recommended"),"fastest" to L(fa,"سریع‌ترین","Fastest")),choice) { choice=it }
            if(choice.length==2 && choice !in countries) Text(L(fa,"کشور ذخیره‌شده","Saved region")+" · "+choice)
            if(countries.isNotEmpty()) CountryMenu(fa,choice.takeIf { it.length==2 }.orEmpty(),countries) { choice=it.ifEmpty { "auto" } }
            }
            NLCard(title=L(fa,"پروتکل انتقال","Transport")) {
            ChoiceChips(listOf("auto" to L(fa,"خودکار","Auto"),"h2" to "HTTP/2","h3" to "HTTP/3","h1" to "HTTP/1.1"),mode) { mode=it }
            if(mode=="relay") Text(L(fa,"ورودی قدیمی است. یک پروتکل انتخاب و ذخیره کنید.","Legacy route. Select and save a transport."),color=MaterialTheme.colorScheme.error)
            TextButton(onClick={expanded=!expanded},modifier=Modifier.fillMaxWidth()) {
                Text(L(fa,"تنظیمات پیشرفته","Advanced settings") + if(expanded) "  −" else "  +")
            }
            androidx.compose.animation.AnimatedVisibility(visible=expanded) {
                Column(verticalArrangement=Arrangement.spacedBy(8.dp)) {
            SectionLabel("TLS · ClientHello")
            ChoiceChips(listOf("auto" to "Auto","off" to "Off","sni" to "SNI","record" to "Record","first-byte" to "First byte"),split) { split=it }
            SectionLabel(L(fa,"نسخهٔ IP سرور","Upstream IP version"))
            ChoiceChips(listOf("auto" to "Auto","dual" to "Dual","ipv4" to "IPv4","ipv6" to "IPv6",
                "ipv6_first" to L(fa,"اول IPv6","Prefer IPv6")),param) { param=it }
            Text(L(fa,"برای استفاده از مسیر ورودی، پس از ذخیره از منوی نود «زنجیره» را بزنید.",
                "To add an entry proxy, save first and choose Chain in the node menu."))
                }
            }
            }
        } else {
            Text(target?.label ?: L(fa,"ابتدا یک نود TCP انتخاب کنید","Select a TCP node first"))
            if(target?.supportsDpi!=true) Text(L(fa,"برای نودهای TCP بدون زنجیره در دسترس است.","Requires an unchained TCP node."))
            SubSection(L(fa,"روش پردازش TCP","TCP handling")) {
            OptionTiles(listOf("off" to "VEC / OOB","FM-TLS" to "FinalMask TLS","FM-STRICT" to "FinalMask Strict",
                "FM-TCP" to "FinalMask TCP"),mask,columns=2) { mask=it }
            if(mask=="off") {
            val active=VectorCatalog.findVector(choice)
            ProfileRow(active.vectorId,active.codeName,selected=true) { pick=true }
            Text(L(fa,"انتخاب روش","Method selection"),style=MaterialTheme.typography.titleSmall)
            OptionTiles(listOf("fixed" to L(fa,"فقط روش منتخب","Selected only"),"auto" to L(fa,"با جایگزین","Allow alternatives")),mode,columns=2) { mode=it }
            Text(L(fa,"اندازهٔ گام (بایت)","Stride in bytes"),style=MaterialTheme.typography.titleSmall)
            OptionTiles(listOf("128","256","400","512","768").map { it to it },param,columns=3) { param=it }
            Text(L(fa,"تغییر تصادفی گام (بایت)","Stride jitter in bytes"),style=MaterialTheme.typography.titleSmall)
            OptionTiles(listOf("0","10","20","40").map { it to it },jitter,columns=4) { jitter=it }
            OptionTiles(listOf("normal" to L(fa,"TLS عادی","Default TLS"),"single" to L(fa,"یک رکورد TLS","Single TLS record")),tls,columns=2) { tls=it }
            }
            }
        }
        if(!fox) {
            fun applyToNode(value:String?) {
                if(target==null) return
                val ok=store.updateProfile(target.copy(dpiRoute=value,lastPingMs=null,lastTestType=null,lastTestedMillis=null))
                status=if(ok) L(fa,"ذخیره شد، در اتصال بعدی اعمال می‌شود.","Saved for the next connection.") else L(fa,"خطا در ذخیره","Save failed")
                if(ok) done()
            }
            Button(enabled=target?.supportsDpi==true && saved.none { it.chainProfileId==target?.id && target!=null },
                onClick={applyToNode(route.uri)}) { Text(L(fa,"اعمال روی نود","Apply to node")) }
            if(target?.dpiRoute!=null) TextButton(onClick={applyToNode(null)}) { Text(L(fa,"غیرفعال کردن","Disable")) }
        } else {
        Button(enabled=mode!="relay" && rows.any { it.ready } && !loading,modifier=Modifier.fillMaxWidth(),onClick={
            val id=saved.find { it.rawConfig==route.uri && it.id==selected }?.id
                ?: saved.find { it.rawConfig==route.uri && it.chainProfileId==null && it.dpiRoute==null }?.id
                ?: UUID.randomUUID().toString()
            if(saved.none { it.id==id }) store.addProfile(ProfileConfig(id,"Firefox VPN · "+choice.uppercase(),"Built-in",
                preferredEngine=route.engine,rawConfig=route.uri))
            store.selectProfile(id)
            status=if(store.selectedProfileId.value==id) L(fa,"انتخاب شد. از خانه متصل شوید.","Selected. Connect from Home.")
                else L(fa,"ذخیره نشد","Save failed")
        }) { Text(L(fa,"ذخیره و انتخاب","Save and select")) }
        }
        if(status.isNotEmpty()) SignalNote(status) { status="" }
    }
    if(fox) saved.filter { it.preferredEngine==route.engine }.forEach { p ->
        ProfileRow(
            title=p.label,
            detail=nodeDescriptor(p,fa)+(ExtraRoute.parse(p.rawConfig)?.let { " · "+it.param+" · TLS "+it.hello }.orEmpty()),
            selected=selected==p.id,
            onClick={
            ExtraRoute.parse(p.rawConfig)?.let {
                mask=it.choice.takeIf { key -> key in ExtraRoute.masks } ?: "off"
                if(mask=="off") {
                    choice=it.choice
                    split=it.hello
                    mode=it.mode
                    val parts=it.param.split('_')
                    param=if(fox) it.param else parts.first()
                    jitter=parts.getOrNull(1) ?: "20"
                    tls=parts.getOrNull(2) ?: "normal"
                }
             }
            store.selectProfile(p.id)
        })
    }
    if(pick) {
        var query by remember { mutableStateOf("") }
        AlertDialog(onDismissRequest={pick=false},confirmButton={TextButton(onClick={pick=false}) { Text(L(fa,"بستن","Close")) }},
            text={Column {
                OutlinedTextField(query,{query=it},singleLine=true,label={Text(L(fa,"نام یا شمارهٔ روش","Name or number"))})
                LazyColumn(Modifier.heightIn(max=380.dp)) {
                    items(vectors.filter { "${it.vectorId} ${it.family} ${it.codeName}".contains(query.trim(),true) },key={it.vectorId}) { v ->
                        ProfileRow(v.vectorId,v.codeName+" · "+v.family,selected=choice==v.vectorId) {
                            choice=v.vectorId;pick=false
                        }
                    }
                }
            }})
    }
    remove?.let { row ->
        AlertDialog(onDismissRequest={remove=null},title={Text(L(fa,"حذف حساب از دستگاه؟","Remove account from device?"))},
            text={Text(row.email)},dismissButton={TextButton(onClick={remove=null}) { Text(L(fa,"لغو","Cancel")) }},
            confirmButton={TextButton(onClick={
                remove=null
                loading=true
                scope.launch {
                    try { rows=FirefoxCore.remove(ctx,row.id);reload++ }
                    catch(c:CancellationException) { throw c } catch(e:Exception) { problem=true }
                    finally { loading=false }
                }
            }) { Text(L(fa,"حذف","Remove")) }})
    }
    if(accounts) FirefoxAccounts(fa) { accounts=false;reload++ }
}

@Composable
private fun FirefoxAccounts(fa:Boolean,close:()->Unit) {
    val ctx=LocalContext.current.applicationContext
    val scope=rememberCoroutineScope()
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var answer by remember { mutableStateOf("") }
    var session by remember { mutableStateOf("") }
    var step by remember { mutableStateOf("") }
    var stamp by remember { mutableStateOf("") }
    var captcha by remember { mutableStateOf("") }
    var busy by remember { mutableStateOf(false) }
    var failed by remember { mutableStateOf(false) }
    var problemCode by remember { mutableStateOf("") }
    fun submit() {
        if(busy) return
        busy=true
        failed=false
        problemCode=""
        scope.launch {
            try {
                val answering=session.isNotEmpty()
                var result=if(session.isEmpty()) FirefoxCore.login(ctx,email.trim(),password)
                    else FirefoxCore.step(ctx,session,if(step=="need_email_link") "continue" else answer.trim())
                password=""
                answer=""
                session=result.getString("id")
                // The POST may return the same snapshot until the core consumes the answer.
                withTimeout(120000) {
                    while(result.optString("step")=="working" ||
                        (answering && result.optString("updated")==stamp && result.optString("step")==step)) {
                        delay(650)
                        result=FirefoxCore.step(ctx,session)
                    }
                }
                stamp=result.optString("updated")
                step=result.getString("step")
                captcha=result.optString("captcha")
                problemCode=result.optString("error_code")
                failed=problemCode.isNotBlank() || result.optString("error").isNotBlank()
                when(step) {
                    "done" -> {
                        val added=result.getString("account_id")
                        val account=FirefoxCore.list(ctx).firstOrNull { it.id==added }
                        require(account!=null && account.ready)
                        if(!account.active) require(FirefoxCore.activate(ctx,added).any { it.id==added && it.active })
                        session=""
                        close()
                    }
                    "need_email_link","need_captcha","need_email_code","need_totp","need_unblock_code" -> Unit
                    else -> { failed=true;session="";step="" }
                }
            } catch(t:TimeoutCancellationException) {
                problemCode="timed_out"
                failed=true
                runCatching { if(session.isNotEmpty()) FirefoxCore.cancel(ctx,session) }
                session="";step=""
            } catch(c:CancellationException) { throw c } catch(e:Exception) {
                failed=true
                runCatching { if(session.isNotEmpty()) FirefoxCore.cancel(ctx,session) }
                session=""
                step=""
                captcha=""
            } finally { password="";busy=false }
        }
    }
    LaunchedEffect(Unit) {
        try { awaitCancellation() } finally {
            if(session.isNotEmpty()) withContext(NonCancellable) { runCatching { FirefoxCore.cancel(ctx,session) } }
        }
    }
    AlertDialog(onDismissRequest=close,properties=DialogProperties(securePolicy=SecureFlagPolicy.SecureOn),
        title={Text("Firefox VPN")},text={
            Column(Modifier.verticalScroll(rememberScrollState()),verticalArrangement=Arrangement.spacedBy(10.dp)) {
                val phase=when(step) { "need_captcha" -> 2; "" -> 1; else -> 3 }
                LinearProgressIndicator(progress={phase/4f},modifier=Modifier.fillMaxWidth())
                Text(when(phase) {
                    1 -> L(fa,"حساب Mozilla","Mozilla account")
                    2 -> L(fa,"تأیید تصویر","Image verification")
                    else -> L(fa,"تأیید حساب","Account verification")
                },style=MaterialTheme.typography.titleSmall,color=MaterialTheme.colorScheme.primary)
                if(session.isEmpty()) {
                    Text(L(fa,"هستهٔ محلی ورود به Mozilla را انجام می‌دهد و اطلاعات حساب را روی دستگاه نگه می‌دارد.",
                        "The local core signs in to Mozilla and stores account data on this device."))
                    OutlinedTextField(email,{email=it},singleLine=true,enabled=!busy,label={Text(L(fa,"ایمیل","Email"))})
                    OutlinedTextField(password,{password=it},singleLine=true,enabled=!busy,
                        keyboardOptions=androidx.compose.foundation.text.KeyboardOptions(keyboardType=androidx.compose.ui.text.input.KeyboardType.Password),
                        visualTransformation=androidx.compose.ui.text.input.PasswordVisualTransformation(),
                        label={Text(L(fa,"رمز عبور","Password"))})
                } else if(step=="need_email_link") Text(L(fa,"پیوند ایمیل را تأیید کنید و ادامه دهید.","Confirm the link in your email, then continue."))
                else if(step.isNotEmpty()) {
                    if(step=="need_captcha") {
                        val bmp=remember(captcha) {
                            runCatching {
                                require(captcha.startsWith("data:image/") && captcha.length<1000000)
                                val bytes=android.util.Base64.decode(captcha.substringAfter(','),0)
                                android.graphics.BitmapFactory.decodeByteArray(bytes,0,bytes.size)?.asImageBitmap()
                            }.getOrNull()
                        }
                        if(bmp!=null) androidx.compose.foundation.Image(bmp,"CAPTCHA",Modifier.fillMaxWidth().heightIn(max=150.dp))
                        else Text(L(fa,"تصویر بارگذاری نشد. ورود را دوباره شروع کنید.","Image unavailable. Restart sign-in."),color=MaterialTheme.colorScheme.error)
                    }
                    val prompt=when(step) {
                        "need_totp" -> L(fa,"کد برنامهٔ تأیید","Authenticator code")
                        "need_captcha" -> L(fa,"متن تصویر","Image text")
                        "need_unblock_code" -> L(fa,"کد رفع محدودیت","Unblock code")
                        else -> L(fa,"کد ایمیل","Email code")
                    }
                    OutlinedTextField(answer,{answer=it},singleLine=true,enabled=!busy,label={Text(prompt)})
                }
                if(busy) {
                    LinearProgressIndicator(Modifier.fillMaxWidth())
                    Text(L(fa,"منتظر تأیید Mozilla…","Waiting for Mozilla…"),style=MaterialTheme.typography.labelMedium)
                }
                if(failed) Surface(shape=MaterialTheme.shapes.medium,color=MaterialTheme.colorScheme.errorContainer) {
                    Text(when(problemCode) {
                        "wrong_password","no_account" -> L(fa,"ایمیل یا رمز عبور نادرست است.","Check email and password.")
                        "no_password" -> L(fa,"حساب به رمز Mozilla نیاز دارد.","A Mozilla password is required.")
                        "too_many_codes","too_many_attempts" -> L(fa,"محدودیت تلاش ورود. بعداً تلاش کنید.","Sign-in rate limited. Try later.")
                        "wrong_code","wrong_totp","unblock_code_rejected" -> L(fa,"آخرین کد تأیید را وارد کنید.","Enter the latest verification code.")
                        "blocked","token_blocked" -> L(fa,"Mozilla تأیید امنیتی را نپذیرفت. بعداً دوباره وارد شوید.","Mozilla declined verification. Retry later.")
                        "timed_out" -> L(fa,"زمان تأیید تمام شد. دوباره وارد شوید.","Verification expired. Sign in again.")
                        "dns","network" -> L(fa,"ارتباط با Mozilla برقرار نشد.","Unable to reach Mozilla.")
                        else -> L(fa,"ورود تأیید نشد. فهرست حساب‌ها را تازه کنید.","Sign-in not confirmed. Refresh your accounts.")
                    },Modifier.padding(12.dp))
                }
            }
        },confirmButton={
            TextButton(enabled=!busy && (if(session.isEmpty()) email.isNotBlank() && password.isNotEmpty() else step=="need_email_link" || answer.isNotBlank()),
                onClick={submit()}) { Text(L(fa,"ادامه","Continue")) }
        },dismissButton={ TextButton(onClick=close) { Text(L(fa,"لغو","Cancel")) } })
}

@Composable
internal fun SoftwareLicenses(fa:Boolean) {
    var credits by remember { mutableStateOf(false) }
    val uri=LocalUriHandler.current
    TextButton(onClick={credits=true}) { Text(L(fa,"مجوزهای نرم‌افزار","Software licences")) }
    if(credits) AlertDialog(onDismissRequest={credits=false},title={Text("VEC · AGPL-3.0")},
        text={Column {
            Text(NIGHTLINE_CREDIT)
            // Single attribution line kept only because the VEC licence
            // NOTICE requires it on the About/Credits screen; the short
            // credit for users lives in the README.
            TextButton(onClick={runCatching { uri.openUri("https://github.com/DrAlanK/Alan-RIP-Dpi-Android") }}) { Text("Alan-RIP-Dpi VEC Engine by DrAlanK") }
            TextButton(onClick={runCatching { uri.openUri("https://github.com/youdidking/NightLineNG") }}) { Text("NightLineNG · Source") }
        }},confirmButton={TextButton(onClick={credits=false}) { Text(L(fa,"بستن","Close")) }})
}
