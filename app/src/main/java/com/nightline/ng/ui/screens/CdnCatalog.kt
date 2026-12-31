// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.nightline.ng.engines.api.RouteOptions
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject

@Composable
internal fun CdnCatalog(fa:Boolean,options:RouteOptions,apply:(RouteOptions)->Unit) {
    val ctx=LocalContext.current
    val catalog by produceState<Map<String,Pair<List<String>,List<String>>>>(emptyMap(),ctx) {
        value=withContext(Dispatchers.IO) {
            runCatching {
                val data=JSONObject(ctx.assets.open("cdn_catalog.json").bufferedReader().use { it.readText() })
                data.keys().asSequence().associateWith { group ->
                    fun values(key:String):List<String> {
                        val rows=data.getJSONObject(group).getJSONArray(key)
                        return List(rows.length()) { rows.getString(it) }
                    }
                    values("IPCandidates") to values("SNIServerNames")
                }
            }.getOrDefault(emptyMap())
        }
    }
    if(catalog.isEmpty()) return
    var show by remember { mutableStateOf(false) }
    val title=options.cdnGroup.ifBlank { L(fa,"همهٔ گروه‌ها","All groups") }
    OutlinedButton(onClick={show=true},modifier=Modifier.fillMaxWidth()) { Text("CDN · "+title) }
    Text(L(fa,"اولویت با گروه انتخابی است. آدرس‌های دیگر برای تلاش بعدی در دسترس‌اند.",
        "The selected group has priority. Other built-in groups remain available."),style=MaterialTheme.typography.bodySmall)
    if(show) {
        var group by remember { mutableStateOf(options.cdnGroup) }
        var kind by remember { mutableStateOf("IP") }
        var query by remember { mutableStateOf("") }
        var address by remember { mutableStateOf(options.cdnIp) }
        var host by remember { mutableStateOf(options.sni) }
        val groups=catalog.filterKeys { group.isBlank() || it==group }
        val values=groups.values.flatMap { if(kind=="IP") it.first else it.second }.distinct()
        AlertDialog(onDismissRequest={show=false},title={Text("CDN · "+catalog.size)},text={
            Column {
                OutlinedTextField(query,{query=it},singleLine=true,label={Text(L(fa,"جست‌وجو","Search"))})
                ChoiceChips(listOf("group" to L(fa,"گروه","Group"),"IP" to "IP / CIDR","SNI" to "SNI"),kind) { kind=it;query="" }
                Text(listOf(group.ifBlank { "Auto" },address,host).filter { it.isNotBlank() }.joinToString(" · "),
                    style=MaterialTheme.typography.labelMedium,color=MaterialTheme.colorScheme.primary)
                LazyColumn(Modifier.heightIn(max=245.dp)) {
                    item { TextButton(onClick={
                        if(kind=="group") { group="";address="";host="" }
                        if(kind=="IP") address=""
                        if(kind=="SNI") host=""
                    }) { Text(L(fa,"خودکار","Auto")) } }
                    if(kind=="group") items(catalog.keys.filter { it.contains(query,true) }) { name ->
                        val pair=catalog.getValue(name)
                        TextButton(onClick={group=name;host="";address="";kind="IP";query=""}) {
                            Text("$name · ${pair.first.size} IP · ${pair.second.size} SNI")
                        }
                    } else items(values.filter { it.contains(query,true) }) { item ->
                        TextButton(onClick={
                            if(kind=="IP") address=item else host=item
                            if(group.isEmpty()) group=groups.entries.first { item in it.value.first || item in it.value.second }.key
                        }) { Text(item) }
                    }
                }
            }
        },confirmButton={Button(onClick={
            apply(options.copy(cdnGroup=group,cdnIp=address,sni=host))
            show=false
        }) { Text(L(fa,"اعمال","Apply")) }},dismissButton={TextButton(onClick={show=false}) { Text(L(fa,"لغو","Cancel")) }})
    }
}
