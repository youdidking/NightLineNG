package com.nightline.ng.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.nightline.ng.core.design.theme.MonoStyle
import com.nightline.ng.core.design.theme.NL
import com.nightline.ng.data.manual.MasqueVariants
import com.nightline.ng.engines.api.ProfileConfig

/**
 * Launch variants of one MASQUE account the user already imported, offered
 * only on that profile's own menu. Every value is typed here: no API pool,
 * no ready SNI or endpoint list, and the account JSON stays untouched in
 * [MasqueVariants]. A refused combination shows the backend's reason and
 * stores nothing.
 */
@Composable
internal fun MasqueVariantsDialog(
    source: ProfileConfig,
    isFa: Boolean,
    onDismiss: () -> Unit,
    onBuilt: (List<ProfileConfig>) -> Unit
) {
    val meta = source.masqueConfig
    var name by remember(source.id) { mutableStateOf("WARP-MASQUE") }
    var count by remember(source.id) { mutableStateOf("1") }
    var transport by remember(source.id) {
        mutableStateOf(if (meta?.transport == "H2") "H2" else "H3")
    }
    var ports by remember(source.id) { mutableStateOf((meta?.connectPort ?: 443).toString()) }
    var snis by remember(source.id) { mutableStateOf(meta?.sni.orEmpty()) }
    var sniMode by remember(source.id) { mutableStateOf("FIXED") }
    var ipv6 by remember(source.id) { mutableStateOf(meta?.enableIpv6 == true) }
    var mtu by remember(source.id) { mutableStateOf((meta?.mtu ?: 1280).toString()) }
    var keepalive by remember(source.id) {
        mutableStateOf((meta?.keepaliveSeconds ?: 30).toString())
    }
    var reconnect by remember(source.id) {
        mutableStateOf((meta?.reconnectSeconds ?: 1).toString())
    }
    var udpTimeout by remember(source.id) {
        mutableStateOf((meta?.udpTimeoutSeconds ?: 60).toString())
    }
    var error by remember(source.id) { mutableStateOf<String?>(null) }

    @Composable
    fun field(
        label: String,
        value: String,
        numeric: Boolean = false,
        helper: String? = null,
        onChange: (String) -> Unit
    ) {
        Column {
            OutlinedTextField(
                value = value,
                onValueChange = { entered ->
                    error = null
                    onChange(
                        if (numeric) entered.filter { it.isDigit() }.take(9)
                        else entered.replace("\r", "")
                    )
                },
                label = { Text(label) },
                textStyle = MonoStyle,
                singleLine = true,
                keyboardOptions = if (numeric) {
                    KeyboardOptions(keyboardType = KeyboardType.Number)
                } else {
                    KeyboardOptions.Default
                },
                modifier = Modifier.fillMaxWidth()
            )
            if (helper != null) {
                Text(
                    helper,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("MASQUE · " + L(isFa, "نسخه‌ها", "Variants")) },
        text = {
            Column(
                modifier = Modifier.heightIn(max = 520.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(NL.space8)
            ) {
                Text(
                    source.name,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                field(L(isFa, "نام", "Name"), name) { name = it }
                field(L(isFa, "تعداد", "Count"), count, numeric = true, helper = "1..10") {
                    count = it
                }
                ChoiceChips(
                    options = listOf(
                        "H3" to "H3 (QUIC)",
                        "H2" to "H2 (TCP/TLS)",
                        "BOTH" to L(isFa, "هر دو", "Both")
                    ),
                    selected = transport,
                    onSelected = { transport = it; error = null }
                )
                field(
                    L(isFa, "پورت‌ها", "Ports"), ports,
                    helper = L(isFa, "با کاما، مثل 443, 8443", "Comma separated, e.g. 443, 8443")
                ) { ports = it }
                field(
                    "SNI", snis,
                    helper = L(isFa, "با کاما یا خالی", "Comma separated, or blank")
                ) { snis = it }
                ChoiceChips(
                    options = listOf(
                        "FIXED" to L(isFa, "SNI ثابت", "Fixed SNI"),
                        "ROTATE" to L(isFa, "SNI چرخشی", "Rotating SNI")
                    ),
                    selected = sniMode,
                    onSelected = { sniMode = it; error = null }
                )
                SettingSwitch(
                    title = "IPv6",
                    checked = ipv6,
                    onCheckedChange = { ipv6 = it }
                )
                field("MTU", mtu, numeric = true, helper = "576..1500") { mtu = it }
                field("Keepalive (s)", keepalive, numeric = true, helper = "1..600") {
                    keepalive = it
                }
                field(
                    L(isFa, "اتصال دوباره (ثانیه)", "Reconnect (s)"), reconnect,
                    numeric = true, helper = "1..60"
                ) { reconnect = it }
                field("UDP timeout (s)", udpTimeout, numeric = true, helper = "5..600") {
                    udpTimeout = it
                }
                if (error != null) {
                    Text(
                        error!!,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
        },
        confirmButton = {
            TextButton(onClick = {
                val numbers = listOf(count, mtu, keepalive, reconnect, udpTimeout)
                    .map { it.toIntOrNull() }
                val portList = ports.split(',', ' ', ';')
                    .map { it.trim() }.filter { it.isNotEmpty() }
                    .map { it.toIntOrNull() }
                if (numbers.any { it == null } || portList.any { it == null }) {
                    error = L(isFa, "عددها را درست وارد کنید.", "Enter valid numbers.")
                } else {
                    runCatching {
                        MasqueVariants.build(
                            source,
                            MasqueVariants.Request(
                                count = numbers[0] ?: 1,
                                transports = if (transport == "BOTH") {
                                    listOf("H3", "H2")
                                } else {
                                    listOf(transport)
                                },
                                ports = portList.filterNotNull(),
                                snis = snis.split(',', '\n', ';')
                                    .map { it.trim() }.filter { it.isNotEmpty() }
                                    .ifEmpty { listOf("") },
                                sniMode = sniMode,
                                name = name,
                                enableIpv6 = ipv6,
                                mtu = numbers[1] ?: 1280,
                                keepaliveSeconds = numbers[2] ?: 30,
                                reconnectSeconds = numbers[3] ?: 1,
                                udpTimeoutSeconds = numbers[4] ?: 60
                            )
                        )
                    }.fold(
                        onSuccess = onBuilt,
                        onFailure = { failure ->
                            error = failure.message
                                ?: L(isFa, "قبول نشد.", "Refused.")
                        }
                    )
                }
            }) { Text(L(isFa, "ساخت", "Create")) }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text(L(isFa, "لغو", "Cancel")) }
        }
    )
}
