// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng.ui.screens

import android.content.Intent
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.AnnotatedString
import com.nightline.ng.core.design.theme.LocalStatusColors
import com.nightline.ng.core.design.theme.MonoSmallStyle
import com.nightline.ng.core.design.theme.NL
import com.nightline.ng.data.model.AppSettings
import com.nightline.ng.engines.api.ConnectionState
import com.nightline.ng.engines.api.LogBus

/**
 * The log, newest first: time, section and level on every line, search and a
 * level filter, copy and share of exactly what is shown, and clearing only
 * after confirmation. Entries come from [LogBus], which also reads back the
 * previous process, so a crash is a line here (tag "Crash"), not a lost run.
 * Copy and share are redacted again on the way out.
 */
@Composable
internal fun LogScreen(
    settings: AppSettings,
    connectionState: ConnectionState,
    modifier: Modifier = Modifier
) {
    val isFa = settings.isPersian
    val context = LocalContext.current
    val clipboard = LocalClipboardManager.current
    val logs by LogBus.entries.collectAsState()
    var filter by remember { mutableStateOf("ALL") }
    var query by remember { mutableStateOf("") }
    var confirmClear by remember { mutableStateOf(false) }
    var notice by remember { mutableStateOf<String?>(null) }

    val levels = logs.map { it.level }.distinct().sorted()
    val visible = logs.filter { entry ->
        when (filter) {
            "ALL" -> true
            "CRASH" -> entry.tag == "Crash"
            else -> entry.level == filter
        } && (query.isBlank() || entry.tag.contains(query, true) ||
            entry.level.contains(query, true) || entry.message.contains(query, true))
    }.reversed()

    fun exportText(): String = LogBus.redact(
        visible.reversed().joinToString("\n") {
            "[${it.timestamp}] ${it.level}/${it.tag}: ${it.message}"
        }
    )

    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(NL.space8)
    ) {
        Text(
            "${connectionState.name} · 127.0.0.1:${settings.socksPort} · ${visible.size}",
            style = MonoSmallStyle,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f).padding(end = NL.space8)) {
                SearchField(
                    value = query,
                    placeholder = L(isFa, "جست‌وجو", "Search"),
                    clearDescription = L(isFa, "پاک کردن جست‌وجو", "Clear search"),
                    onValueChange = { query = it }
                )
            }
            IconButton(
                enabled = visible.isNotEmpty(),
                onClick = {
                    clipboard.setText(AnnotatedString(exportText()))
                    notice = L(isFa, "${visible.size} خط کپی شد.", "Copied ${visible.size} line(s).")
                }
            ) { Icon(Icons.Rounded.ContentCopy, contentDescription = L(isFa, "کپی", "Copy")) }
            IconButton(
                enabled = visible.isNotEmpty(),
                onClick = {
                    val send = Intent(Intent.ACTION_SEND).apply {
                        type = "text/plain"
                        putExtra(Intent.EXTRA_SUBJECT, "NightLineNG log")
                        putExtra(Intent.EXTRA_TEXT, exportText())
                    }
                    runCatching {
                        context.startActivity(
                            Intent.createChooser(send, L(isFa, "اشتراک لاگ", "Share log"))
                        )
                    }.onFailure { notice = L(isFa, "برنامه‌ای برای اشتراک نیست.", "No app to share with.") }
                }
            ) { Icon(Icons.Rounded.Share, contentDescription = L(isFa, "اشتراک", "Share")) }
            IconButton(enabled = logs.isNotEmpty(), onClick = { confirmClear = true }) {
                Icon(Icons.Rounded.Delete, contentDescription = L(isFa, "پاک کردن لاگ", "Clear log"))
            }
        }
        Row(
            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(NL.space8)
        ) {
            FilterChip(
                selected = filter == "ALL",
                onClick = { filter = "ALL" },
                label = { Text(L(isFa, "همه", "All")) }
            )
            if (logs.any { it.tag == "Crash" }) {
                FilterChip(
                    selected = filter == "CRASH",
                    onClick = { filter = "CRASH" },
                    label = { Text(L(isFa, "کرش", "Crash")) }
                )
            }
            levels.forEach { level ->
                FilterChip(
                    selected = filter == level,
                    onClick = { filter = level },
                    label = { Text(level) }
                )
            }
        }
        if (notice != null) {
            SignalNote(notice.orEmpty()) { notice=null }
        }
        if (visible.isEmpty()) {
            Text(
                L(isFa, "خطی نیست.", "No lines."),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = NL.space24)
            )
        } else {
            LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(visible) { entry ->
                    androidx.compose.material3.Surface(modifier=Modifier.fillMaxWidth().padding(vertical=NL.space4),
                        shape=MaterialTheme.shapes.medium,color=when(entry.level) {
                            "ERROR" -> MaterialTheme.colorScheme.errorContainer.copy(.46f)
                            "WARN","WARNING" -> LocalStatusColors.current.warning.copy(.12f)
                            else -> MaterialTheme.colorScheme.surfaceVariant.copy(.5f)
                        }) {
                    Column(modifier = Modifier.fillMaxWidth().padding(NL.space12),verticalArrangement=Arrangement.spacedBy(NL.space8)) {
                        Row(horizontalArrangement = Arrangement.spacedBy(NL.space8)) {
                            Text(
                                if (entry.timestamp.length >= 19) entry.timestamp.substring(5, 19)
                                else entry.timestamp,
                                style = MonoSmallStyle,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                entry.level,
                                style = MonoSmallStyle,
                                color = when (entry.level) {
                                    "ERROR" -> MaterialTheme.colorScheme.error
                                    "WARN", "WARNING" -> LocalStatusColors.current.warning
                                    else -> MaterialTheme.colorScheme.onSurfaceVariant
                                }
                            )
                            Text(
                                entry.tag,
                                style = MonoSmallStyle,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        SelectionContainer {
                            Text(
                                entry.message,
                                style = MonoSmallStyle,
                                color = if (entry.level == "ERROR") MaterialTheme.colorScheme.error
                                else MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                    }
                }
            }
        }
    }

    if (confirmClear) {
        AlertDialog(
            onDismissRequest = { confirmClear = false },
            title = { Text(L(isFa, "پاک کردن لاگ", "Clear log")) },
            text = {
                Text(
                    L(isFa, "${logs.size} خط", "${logs.size} line(s)"),
                    style = MaterialTheme.typography.bodyMedium
                )
            },
            confirmButton = {
                TextButton(onClick = {
                    LogBus.clear()
                    filter = "ALL"
                    notice = null
                    confirmClear = false
                }) { Text(L(isFa, "پاک کردن", "Clear")) }
            },
            dismissButton = {
                TextButton(onClick = { confirmClear = false }) { Text(L(isFa, "لغو", "Cancel")) }
            }
        )
    }
}
