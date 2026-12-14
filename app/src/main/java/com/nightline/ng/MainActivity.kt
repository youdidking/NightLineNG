package com.nightline.ng

import android.app.Activity
import android.content.Intent
import android.net.VpnService
import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.core.view.WindowCompat
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.nightline.ng.core.design.components.NLIcons
import com.nightline.ng.core.design.theme.AppThemeStyle
import com.nightline.ng.core.design.theme.EnglishTitleStyle
import com.nightline.ng.core.design.theme.LocalStatusColors
import com.nightline.ng.core.design.theme.NL
import com.nightline.ng.core.design.theme.NightLineTheme
import com.nightline.ng.core.smartconnect.SmartConnectCoordinator
import com.nightline.ng.data.store.NightLineStore
import com.nightline.ng.engines.api.ConnectionState
import com.nightline.ng.engines.api.LogBus
import com.nightline.ng.engines.api.ProfileConfig
import com.nightline.ng.engines.manager.MultiCoreEngineManager
import com.nightline.ng.network.vpn.NightLineVpnService
import com.nightline.ng.ui.screens.HomeScreen
import com.nightline.ng.ui.screens.NodesScreen
import com.nightline.ng.ui.screens.SettingsScreen
import com.nightline.ng.ui.screens.SubscriptionsScreen

private enum class MainTab(
    val route: String,
    val labelFa: String,
    val labelEn: String,
    val icon: ImageVector
) {
    HOME("home", "خانه", "Home", NLIcons.Home),
    NODES("nodes", "نودها", "Nodes", NLIcons.Nodes),
    SUBS("subs", "اشتراک", "Subs", NLIcons.Subscriptions),
    SETTINGS("settings", "تنظیمات", "Settings", NLIcons.Settings)
}

class MainActivity : ComponentActivity() {

    private var pendingIntent: Intent? = null

    private val vpnPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            pendingIntent?.let { startSessionSafely(it) }
        } else {
            LogBus.log("App", "VPN consent was not granted.", "ERROR")
        }
        pendingIntent = null
    }

    private val notificationPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (!granted) {
            LogBus.log("App", "Notification permission denied; the foreground notification stays hidden.", "ERROR")
        }
    }

    /**
     * A refused foreground-service start (background restrictions, an OEM
     * battery manager, a Binder limit) is a session error the user can read,
     * never an uncaught crash in a click handler or an activity result.
     */
    private fun startSessionSafely(intent: Intent) {
        runCatching { ContextCompat.startForegroundService(this, intent) }
            .onFailure { err ->
                NightLineVpnService.reportStartError(
                    "The system refused to start the session (${err.javaClass.simpleName}: ${err.message})."
                )
            }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Before anything else: the previous run's log and crash, and the
        // crash handler for this one.
        LogBus.init(applicationContext)
        // API 33+: without this the foreground notification (and its Stop
        // action) is silently hidden. Asked once at start; a refusal is
        // logged, never blocking.
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) !=
            PackageManager.PERMISSION_GRANTED
        ) {
            runCatching { notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS) }
        }
        setContent {
            val context = LocalContext.current
            val store = remember { NightLineStore.get(context.applicationContext) }
            val settings by store.settings.collectAsState()
            val themeStyle = runCatching { AppThemeStyle.valueOf(settings.themeName) }
                .getOrDefault(AppThemeStyle.CALM_DEFAULT)

            // The NightLine panel theme is light newsprint, so the status bar
            // needs dark icons there and light icons on every dark theme.
            // WindowCompat is already in core-ktx; no new dependency.
            val lightTheme = themeStyle == AppThemeStyle.NIGHTLINE_PANEL
            SideEffect {
                val controller = WindowCompat.getInsetsController(window, window.decorView)
                controller.isAppearanceLightStatusBars = lightTheme
                controller.isAppearanceLightNavigationBars = lightTheme
            }

            NightLineTheme(themeStyle = themeStyle, isRtl = settings.isPersian, reducedMotion = settings.reducedMotion) {
                NightLineApp(
                    store = store,
                    onStartSession = start@{ prepared ->
                        // Proxy-only opens no TUN, so no VPN consent is asked for.
                        val prep = if (prepared.proxyOnly) null
                        else runCatching { VpnService.prepare(this) }.getOrElse { err ->
                            NightLineVpnService.reportStartError(
                                "VPN consent could not be checked (${err.javaClass.simpleName})."
                            )
                            return@start
                        }
                        if (prep != null) {
                            pendingIntent = prepared.intent
                            runCatching { vpnPermissionLauncher.launch(prep) }
                                .onFailure { err ->
                                    pendingIntent = null
                                    NightLineVpnService.reportStartError(
                                        "The VPN consent screen could not open (${err.javaClass.simpleName})."
                                    )
                                }
                        } else {
                            startSessionSafely(prepared.intent)
                        }
                    },
                    onStopSession = {
                        val intent = Intent(this, NightLineAppVpnService::class.java).apply {
                            action = NightLineVpnService.ACTION_STOP
                        }
                        runCatching { startService(intent) }
                            .onFailure { LogBus.log("App", "Stop was refused by the system (${it.javaClass.simpleName}).", "ERROR") }
                    }
                )
            }
        }
    }
}

@Composable
private fun NightLineApp(
    store: NightLineStore,
    onStartSession: (SessionLauncher.Prepared) -> Unit,
    onStopSession: () -> Unit
) {
    val context = LocalContext.current
    val engineManager = remember { MultiCoreEngineManager(context.applicationContext) }
    val smartCoordinator = remember { SmartConnectCoordinator() }

    val profiles by store.profiles.collectAsState()
    val subscriptions by store.subscriptions.collectAsState()
    val selectedId by store.selectedProfileId.collectAsState()
    val settings by store.settings.collectAsState()

    val connState by NightLineVpnService.serviceState.collectAsState()
    val sessionMode by NightLineVpnService.sessionMode.collectAsState()
    val trafficStats by NightLineVpnService.trafficStats.collectAsState()
    val lastError by NightLineVpnService.lastError.collectAsState()
    val connectedSince by NightLineVpnService.connectedSince.collectAsState()
    val storageWarnings by store.storageWarnings.collectAsState()

    var appMessage by remember { mutableStateOf<String?>(null) }
    val activeProfile = profiles.find { it.id == selectedId }
    val navController = rememberNavController()
    val backStack by navController.currentBackStackEntryAsState()
    val currentRoute = backStack?.destination?.route
    val isFa = settings.isPersian

    /**
     * One place a session starts from: the chain is checked first and a
     * broken one is reported rather than dropped, the full settings become
     * RuntimeOptions, and the real chain profile travels with it.
     * [forceFragment] is the smart-check fragment variant that actually
     * passed; it does not rewrite the stored setting.
     */
    fun connect(profile: ProfileConfig, forceFragment: Boolean) {
        SessionLauncher.prepare(context, store, profile, forceFragment).fold(
            onSuccess = { prepared ->
                appMessage = null
                onStartSession(prepared)
            },
            onFailure = { appMessage = it.message }
        )
    }

    val statusText = when (connState) {
        ConnectionState.CONNECTED -> if (isFa) "متصل" else "Connected"
        ConnectionState.CONNECTING -> if (isFa) "در حال اتصال" else "Connecting"
        ConnectionState.VERIFYING_DATAPATH -> if (isFa) "در حال اتصال" else "Connecting"
        ConnectionState.STOPPING -> if (isFa) "در حال توقف" else "Stopping"
        ConnectionState.ERROR -> if (isFa) "خطا" else "Error"
        ConnectionState.DISCONNECTED -> if (isFa) "قطع" else "Disconnected"
    }

    Scaffold(
        topBar = {
            Surface(color = MaterialTheme.colorScheme.surface) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = NL.pagePadding, vertical = NL.space8)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth().heightIn(min = NL.touch),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        // Short English wordmark in Chakra Petch, always LTR; everything
                        // Persian beside it keeps Vazirmatn from the theme.
                        Text(
                            text = "NightLineNG",
                            style = EnglishTitleStyle,
                            color = MaterialTheme.colorScheme.onSurface,
                            maxLines = 1,
                            softWrap = false
                        )
                        Surface(
                            shape = CircleShape,
                            color = when (connState) {
                                ConnectionState.CONNECTED -> LocalStatusColors.current.success.copy(alpha = 0.16f)
                                ConnectionState.ERROR -> MaterialTheme.colorScheme.errorContainer
                                else -> MaterialTheme.colorScheme.surfaceVariant
                            }
                        ) {
                            Text(
                                text = statusText,
                                style = MaterialTheme.typography.labelLarge,
                                color = when (connState) {
                                    ConnectionState.CONNECTED -> LocalStatusColors.current.success
                                    ConnectionState.ERROR -> MaterialTheme.colorScheme.onErrorContainer
                                    else -> MaterialTheme.colorScheme.onSurfaceVariant
                                },
                                maxLines = 1,
                                softWrap = false,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                            )
                        }
                    }
                }
            }
        },
        bottomBar = {
            NavigationBar {
                MainTab.entries.forEach { tab ->
                    NavigationBarItem(
                        selected = currentRoute == tab.route,
                        onClick = {
                            navController.navigate(tab.route) {
                                popUpTo(navController.graph.startDestinationId) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = { Icon(tab.icon, contentDescription = null) },
                        label = {
                            Text(
                                text = if (isFa) tab.labelFa else tab.labelEn,
                                maxLines = 1,
                                softWrap = false,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    )
                }
            }
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding)) {
            storageWarnings.forEach { warning ->
                Surface(
                    color = MaterialTheme.colorScheme.errorContainer,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = warning,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onErrorContainer,
                        modifier = Modifier.padding(horizontal = NL.pagePadding, vertical = NL.space8)
                    )
                }
            }
            if (appMessage != null) {
                Surface(
                    color = MaterialTheme.colorScheme.errorContainer,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = appMessage!!,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onErrorContainer,
                        modifier = Modifier.padding(horizontal = NL.pagePadding, vertical = NL.space8)
                    )
                }
            }
            NavHost(
                navController = navController,
                startDestination = MainTab.HOME.route,
                modifier = Modifier.fillMaxSize(),
                enterTransition = {
                    if (settings.reducedMotion) EnterTransition.None
                    else fadeIn(tween(220)) + scaleIn(tween(220), initialScale = 0.985f)
                },
                exitTransition = {
                    if (settings.reducedMotion) ExitTransition.None else fadeOut(tween(160))
                },
                popEnterTransition = {
                    if (settings.reducedMotion) EnterTransition.None else fadeIn(tween(220))
                },
                popExitTransition = {
                    if (settings.reducedMotion) ExitTransition.None else fadeOut(tween(160))
                }
            ) {
                composable(MainTab.HOME.route) {
                    HomeScreen(
                        store = store,
                        settings = settings,
                        connectionState = connState,
                        sessionMode = sessionMode,
                        activeProfile = activeProfile,
                        allProfiles = profiles,
                        trafficStats = trafficStats,
                        lastError = lastError,
                        connectedSince = connectedSince,
                        smartCoordinator = smartCoordinator,
                        engineManager = engineManager,
                        onToggleConnection = {
                            if (connState == ConnectionState.CONNECTED ||
                                connState == ConnectionState.CONNECTING ||
                                connState == ConnectionState.VERIFYING_DATAPATH
                            ) {
                                onStopSession()
                            } else if (activeProfile != null) {
                                connect(activeProfile, false)
                            }
                        },
                        onConnectProfile = { profile, forceFragment -> connect(profile, forceFragment) },
                        onOpenNodes = { navController.navigate(MainTab.NODES.route) }
                    )
                }
                composable(MainTab.NODES.route) {
                    NodesScreen(
                        store = store,
                        settings = settings,
                        profiles = profiles,
                        selectedProfileId = selectedId,
                        engineManager = engineManager
                    )
                }
                composable(MainTab.SUBS.route) {
                    SubscriptionsScreen(
                        store = store,
                        isPersian = settings.isPersian,
                        subscriptions = subscriptions
                    )
                }
                composable(MainTab.SETTINGS.route) {
                    SettingsScreen(
                        store = store,
                        settings = settings,
                        connectionState = connState,
                        engineManager = engineManager
                    )
                }
            }
        }
    }
}
