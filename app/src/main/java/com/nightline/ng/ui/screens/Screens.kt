package com.nightline.ng.ui.screens

import android.os.SystemClock
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.nightline.ng.core.design.components.NLIcons
import com.nightline.ng.core.design.components.ConnectButton
import com.nightline.ng.core.design.components.LinkButtonState
import com.nightline.ng.core.design.components.NLCard
import com.nightline.ng.core.design.components.PingChip
import com.nightline.ng.core.design.components.formatBytes
import com.nightline.ng.core.design.components.formatSpeed
import com.nightline.ng.core.design.theme.LocalStatusColors
import com.nightline.ng.core.design.theme.MonoSmallStyle
import com.nightline.ng.core.design.theme.NL
import com.nightline.ng.core.smartconnect.SmartConnectCoordinator
import com.nightline.ng.core.smartconnect.SmartState
import com.nightline.ng.data.model.AppSettings
import com.nightline.ng.data.network.NodeAnalyzer
import com.nightline.ng.data.network.OfflineCountry
import com.nightline.ng.data.store.NightLineStore
import com.nightline.ng.engines.api.ConnectionState
import com.nightline.ng.engines.api.ProfileConfig
import com.nightline.ng.engines.api.ProfileKind
import com.nightline.ng.engines.api.TrafficStats
import com.nightline.ng.engines.manager.MultiCoreEngineManager
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/**
 * Home has one job: connect or disconnect the selected node. Status, the
 * button, session time and traffic, the node, the mode, and - only while
 * disconnected - smart check. Routing, graphs and every other control live
 * on the page that owns them.
 *
 * The mode line names what is actually running: proxy-only never says TUN,
 * and an AmneziaWG session shows no SOCKS address because it has none.
 */
@Composable
fun HomeScreen(
    store: NightLineStore,
    settings: AppSettings,
    connectionState: ConnectionState,
    sessionMode: String?,
    activeProfile: ProfileConfig?,
    allProfiles: List<ProfileConfig>,
    trafficStats: TrafficStats,
    lastError: String?,
    connectedSince: Long? = null,
    smartCoordinator: SmartConnectCoordinator,
    engineManager: MultiCoreEngineManager,
    onToggleConnection: () -> Unit,
    onConnectProfile: (ProfileConfig, Boolean) -> Unit,
    onOpenNodes: () -> Unit
) {
    val isFa = settings.isPersian
    val scope = rememberCoroutineScope()
    val smartState by smartCoordinator.state.collectAsState()
    val context = LocalContext.current
    var connectionTest by remember { mutableStateOf<NodeAnalyzer.ConnectionTestResult?>(null) }
    var delayBusy by remember { mutableStateOf(false) }
    var testJob by remember { mutableStateOf<Job?>(null) }
    var notice by remember { mutableStateOf<String?>(null) }
    var fallbackTriedFor by remember { mutableStateOf<String?>(null) }
    var nowElapsed by remember { mutableStateOf(SystemClock.elapsedRealtime()) }
    val connected = connectionState == ConnectionState.CONNECTED
    val active = connected ||
        connectionState == ConnectionState.CONNECTING ||
        connectionState == ConnectionState.VERIFYING_DATAPATH ||
        connectionState == ConnectionState.STOPPING
    val proxyOnly = settings.operatingMode == "PROXY_ONLY"
    // While a session exists its own mode is the truth; CONNECTED alone
    // never says whether a TUN is up, and a setting changed mid-session
    // must not relabel the running session.
    val shownMode = if (active) sessionMode else settings.operatingMode

    LaunchedEffect(connectedSince, connected) {
        while (connectedSince != null && connected) {
            nowElapsed = SystemClock.elapsedRealtime()
            delay(1000L)
        }
    }

    // A new session or node must never inherit the last session's numbers,
    // and a test still in flight for the old one is cancelled, not landed.
    LaunchedEffect(connectedSince, activeProfile?.id) {
        testJob?.cancel()
        testJob = null
        delayBusy = false
        connectionTest = null
    }

    /**
     * v2rayNG's connection test through the running tunnel: the delay is
     * shown the moment it lands, the exit IP and country follow only on
     * success. Called from the explicit ping tap, or once per session under
     * the online exit-country opt-in; never on its own otherwise. The IP
     * service is the backend default: AppSettings has no IP API URL field.
     */
    fun runConnectionTest() {
        val profile = activeProfile ?: return
        if (delayBusy || profile.kind == ProfileKind.AMNEZIAWG) return
        delayBusy = true
        connectionTest = null
        notice = null
        testJob = scope.launch {
            try {
                val current = store.settings.value
                val result = NodeAnalyzer.testActiveConnection(
                    socksPort = current.socksPort,
                    delayUrl = current.toRuntimeOptions().realDelayUrl,
                    fetchExitIp = true,
                    offlineCountry = { OfflineCountry.lookupIp(context, it) },
                    onDelay = { connectionTest = it }
                )
                connectionTest = result
                store.recordTestResult(profile.id, result.delayMs)
            } catch (cancelled: CancellationException) {
                throw cancelled
            } finally {
                if (testJob == coroutineContext[Job]) delayBusy = false
            }
        }
    }

    // Opt-in only, once per session.
    LaunchedEffect(connected, connectedSince, activeProfile?.id, settings.onlineCountryLookup) {
        if (connected && settings.onlineCountryLookup) runConnectionTest()
    }

    suspend fun runSmartCheck() {
        smartCoordinator.runBoundedCheck(store.profiles.value) { profile, useFragment ->
            if (isUntestableRawJson(profile)) {
                -1
            } else {
                val current = store.settings.value
                val port = withContext(Dispatchers.IO) { findFreeTestPort(current.socksPort) }
                if (port == null) {
                    -1
                } else {
                    val options = current.toRuntimeOptions()
                        .copy(enableFragment = useFragment || current.enableFragment)
                    val measured = engineManager.testProfile(profile, options, port) { testPort ->
                        NodeAnalyzer.measureRealHttp204Delay(testPort, options.realDelayUrl)
                    }
                    store.recordTestResult(profile.id, measured)
                    measured
                }
            }
        }
    }

    // Opt-in automatic check on opening Home; it only measures, never connects.
    LaunchedEffect(Unit) {
        if (store.settings.value.smartAutoCheck && store.profiles.value.isNotEmpty() &&
            !active && smartCoordinator.state.value is SmartState.Idle
        ) {
            runSmartCheck()
        }
    }

    // Opt-in fallback: at most one bounded check per distinct session error,
    // and a connection only to a candidate that passed a real tunnel test.
    LaunchedEffect(connectionState, lastError) {
        if (connectionState == ConnectionState.ERROR && store.settings.value.autoFallback &&
            lastError != null && fallbackTriedFor != lastError && store.profiles.value.isNotEmpty()
        ) {
            fallbackTriedFor = lastError
            runSmartCheck()
            val recommended = smartCoordinator.state.value as? SmartState.Recommended
            val profile = recommended?.let { rec ->
                store.profiles.value.find { it.id == rec.best.profileId }
            }
            if (recommended != null && profile != null) {
                store.selectProfile(profile.id)
                onConnectProfile(profile, recommended.best.experimental)
            }
        }
    }

    val statusText = when (connectionState) {
        ConnectionState.CONNECTED -> L(isFa, "متصل", "Connected")
        ConnectionState.CONNECTING -> L(isFa, "در حال اتصال…", "Connecting…")
        ConnectionState.VERIFYING_DATAPATH -> L(isFa, "در حال اتصال…", "Connecting…")
        ConnectionState.STOPPING -> L(isFa, "در حال توقف…", "Stopping…")
        ConnectionState.ERROR -> L(isFa, "خطا", "Error")
        ConnectionState.DISCONNECTED -> L(isFa, "قطع", "Disconnected")
    }

    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState())
            .padding(NL.pagePadding),
        verticalArrangement = Arrangement.spacedBy(NL.space16)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(top = NL.space16),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(statusText, style = MaterialTheme.typography.headlineMedium)
            if (shownMode != null) {
                Text(
                    text = if (shownMode == "PROXY_ONLY") {
                        "${L(isFa, "پروکسی", "Proxy")} · 127.0.0.1:${settings.socksPort}"
                    } else {
                        "VPN"
                    },
                    style = MonoSmallStyle,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Spacer(modifier = Modifier.height(NL.space20))
            ConnectButton(
                state = when (connectionState) {
                    ConnectionState.CONNECTED -> LinkButtonState.ON
                    ConnectionState.CONNECTING, ConnectionState.VERIFYING_DATAPATH,
                    ConnectionState.STOPPING -> LinkButtonState.CONNECTING
                    ConnectionState.ERROR -> LinkButtonState.ERROR
                    ConnectionState.DISCONNECTED -> LinkButtonState.OFF
                },
                description = statusText + (activeProfile?.let { " · ${it.name}" } ?: ""),
                reducedMotion = settings.reducedMotion,
                onClick = {
                    if (!active && activeProfile == null) {
                        onOpenNodes()
                    } else {
                        notice = null
                        onToggleConnection()
                    }
                }
            )
            if (connected && connectedSince != null) {
                val seconds = ((nowElapsed - connectedSince) / 1000L).coerceAtLeast(0L)
                Spacer(modifier = Modifier.height(NL.space16))
                Text(
                    String.format(
                        java.util.Locale.US, "%02d:%02d:%02d",
                        seconds / 3600L, (seconds % 3600L) / 60L, seconds % 60L
                    ),
                    style = MonoSmallStyle,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    "↓ ${formatSpeed(trafficStats.downlinkBytesPerSec)} · " +
                        "↑ ${formatSpeed(trafficStats.uplinkBytesPerSec)}",
                    style = MonoSmallStyle,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    "↓ ${formatBytes(trafficStats.totalDownlinkBytes)} · " +
                        "↑ ${formatBytes(trafficStats.totalUplinkBytes)}",
                    style = MonoSmallStyle,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            if (notice != null) {
                Spacer(modifier = Modifier.height(NL.space8))
                Text(
                    notice!!,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.error,
                    textAlign = TextAlign.Center
                )
            }
            if (lastError != null && connectionState == ConnectionState.ERROR) {
                Spacer(modifier = Modifier.height(NL.space8))
                Text(
                    lastError,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.error,
                    textAlign = TextAlign.Center
                )
            }
        }

        NLCard(onClick = onOpenNodes) {
            Row(
                modifier = Modifier.fillMaxWidth().heightIn(min = NL.touch),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (activeProfile != null) {
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant,
                        modifier = Modifier.padding(end = NL.space12)
                    ) {
                        Text(
                            NodeAnalyzer.detectCountryCode(activeProfile),
                            style = MonoSmallStyle,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }
                Column(modifier = Modifier.weight(1f).padding(end = NL.space12)) {
                    Text(
                        text = activeProfile?.name ?: L(isFa, "نودی انتخاب نشده", "No node selected"),
                        style = MaterialTheme.typography.titleMedium,
                        maxLines = 1,
                        softWrap = false,
                        overflow = TextOverflow.Ellipsis
                    )
                    if (activeProfile != null) {
                        val hop = activeProfile.chainProfileId
                            ?.let { id -> allProfiles.find { it.id == id }?.name }
                        Text(
                            text = "${activeProfile.preferredEngine.displayName} · ${activeProfile.group}" +
                                (hop?.let { " · ${L(isFa, "زنجیره", "chain")}: $it" } ?: ""),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            softWrap = false,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
                if (activeProfile != null) PingChip(ms = connectionTest?.delayMs ?: activeProfile.lastPingMs)
            }
        }

        if (connected && activeProfile != null && activeProfile.kind != ProfileKind.AMNEZIAWG) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(NL.space8)
            ) {
                OutlinedButton(
                    enabled = !delayBusy,
                    onClick = { runConnectionTest() },
                    modifier = Modifier.heightIn(min = NL.touch)
                ) {
                    Text(
                        if (delayBusy) L(isFa, "در حال تست…", "Testing…")
                        else L(isFa, "تست پینگ", "Test ping")
                    )
                }
                val test = connectionTest
                if (test != null) {
                    when {
                        test.delayMs <= 0 -> Text(
                            test.error ?: L(isFa, "پاسخ نگرفت.", "No response."),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.error,
                            textAlign = TextAlign.Center
                        )
                        test.exitIp != null -> Text(
                            "(" + (test.exitCountryCode ?: "--") + ") " + test.exitIp,
                            style = MonoSmallStyle,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        test.ipError != null -> Text(
                            L(isFa, "IP خروجی نیامد: ", "Exit IP unknown: ") + test.ipError,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                        else -> Unit
                    }
                }
            }
        }

        if (!active && allProfiles.isNotEmpty()) {
            when (val state = smartState) {
                is SmartState.Idle -> Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center
                ) {
                    OutlinedButton(
                        onClick = { scope.launch { runSmartCheck() } },
                        modifier = Modifier.heightIn(min = NL.touch)
                    ) {
                        Icon(
                            NLIcons.Best,
                            contentDescription = null,
                            modifier = Modifier.size(20.dp)
                        )
                        Text(L(isFa, "  بهترین نود", "  Best node"))
                    }
                }
                is SmartState.Probing -> Column(
                    verticalArrangement = Arrangement.spacedBy(NL.space8)
                ) {
                    LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
                    Text(
                        L(
                            isFa,
                            "در حال تست… ${state.done.size}",
                            "Testing… ${state.done.size}"
                        ),
                        style = MonoSmallStyle,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                is SmartState.Recommended -> NLCard {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f).padding(end = NL.space12)) {
                            Text(
                                state.best.profileName,
                                style = MaterialTheme.typography.titleMedium,
                                color = LocalStatusColors.current.success,
                                maxLines = 1,
                                softWrap = false,
                                overflow = TextOverflow.Ellipsis
                            )
                            if (state.realDelayMs != null) {
                                Text("${state.realDelayMs} ms", style = MonoSmallStyle)
                            }
                        }
                        TextButton(onClick = { smartCoordinator.reset() }) {
                            Text(L(isFa, "بستن", "Close"))
                        }
                    }
                    Spacer(modifier = Modifier.height(NL.space8))
                    Button(
                        onClick = {
                            val profile = store.profiles.value
                                .find { it.id == state.best.profileId }
                            if (profile == null) {
                                smartCoordinator.reset()
                            } else {
                                store.selectProfile(profile.id)
                                onConnectProfile(profile, state.best.experimental)
                            }
                        },
                        modifier = Modifier.fillMaxWidth().heightIn(min = 52.dp)
                    ) { Text(L(isFa, "اتصال", "Connect")) }
                    state.alternatives.forEach { candidate ->
                        Row(
                            modifier = Modifier.fillMaxWidth().heightIn(min = NL.touch),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                candidate.profileName,
                                style = MaterialTheme.typography.bodyMedium,
                                maxLines = 1,
                                softWrap = false,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.weight(1f).padding(end = NL.space8)
                            )
                            PingChip(ms = candidate.realDelayMs)
                            TextButton(
                                onClick = {
                                    val profile = store.profiles.value
                                        .find { it.id == candidate.profileId }
                                    if (profile != null) {
                                        store.selectProfile(profile.id)
                                        onConnectProfile(profile, candidate.experimental)
                                    }
                                }
                            ) { Text(L(isFa, "اتصال", "Connect")) }
                        }
                    }
                }
                is SmartState.Failed -> Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(NL.space8)
                ) {
                    Text(
                        state.reason,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.error,
                        textAlign = TextAlign.Center
                    )
                    OutlinedButton(
                        onClick = {
                            smartCoordinator.reset()
                            scope.launch { runSmartCheck() }
                        },
                        modifier = Modifier.heightIn(min = NL.touch)
                    ) { Text(L(isFa, "تلاش دوباره", "Try again")) }
                }
            }
        }

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
            ChoiceChips(
                options = listOf(
                    "VPN" to "VPN",
                    "PROXY_ONLY" to L(isFa, "پروکسی", "Proxy")
                ),
                selected = if (proxyOnly) "PROXY_ONLY" else "VPN",
                enabled = !active,
                onSelected = { mode -> store.updateSettings { it.copy(operatingMode = mode) } }
            )
        }
    }
}
