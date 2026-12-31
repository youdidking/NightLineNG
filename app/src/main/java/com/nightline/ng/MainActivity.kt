// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng

import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import android.app.Activity
import android.content.Intent
import android.net.VpnService
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Dns
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.RssFeed
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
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
import com.nightline.ng.core.design.theme.AppThemeStyle
import com.nightline.ng.core.design.theme.LocalNightStyle
import com.nightline.ng.core.design.theme.RyeLogoFamily
import com.nightline.ng.core.design.theme.CinzelLogoFamily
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
import com.nightline.ng.ui.screens.SettingsPage
import com.nightline.ng.ui.screens.SubscriptionsScreen

private enum class MainTab(
    val route: String,
    val labelFa: String,
    val labelEn: String,
    val icon: ImageVector
) {
    HOME("home", "خانه", "Home", Icons.Rounded.Home),
    NODES("nodes", "نودها", "Nodes", Icons.Rounded.Dns),
    SUBS("subs", "اشتراک", "Subs", Icons.Rounded.RssFeed),
    SETTINGS("settings", "تنظیمات", "Settings", Icons.Rounded.Settings)
}

class MainActivity : ComponentActivity() {

    private var lastLaunchMs = -1000L
    private var pendingIntent: Intent? = null

    private val vpnPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            pendingIntent?.let { startSafely(it) }
        } else {
            NightLineVpnService.reportStartError("VPN permission was not granted.")
        }
        pendingIntent = null
    }

    private fun startSafely(intent: Intent) {
        runCatching { ContextCompat.startForegroundService(this, intent) }.onFailure {
            NightLineVpnService.reportStartError("Could not start service (${it.javaClass.simpleName}).")
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putParcelable("pendingConnection", pendingIntent)
        super.onSaveInstanceState(outState)
    }

    @Suppress("DEPRECATION")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        pendingIntent = savedInstanceState?.getParcelable("pendingConnection")
        // Before anything else: the previous run's log and crash, and the
        // crash handler for this one.
        LogBus.init(applicationContext)
        setContent {
            val context = LocalContext.current
            val store = remember { NightLineStore.get(context.applicationContext) }
            val settings by store.settings.collectAsStateWithLifecycle()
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
                    onStartSession = { prepared ->
                        // Proxy-only opens no TUN, so no VPN consent is asked for.
                        val now=android.os.SystemClock.elapsedRealtime()
                        if (pendingIntent == null && !isFinishing && !isDestroyed && now-lastLaunchMs>=800L &&
                            NightLineVpnService.serviceState.value in setOf(ConnectionState.DISCONNECTED,ConnectionState.ERROR)) {
                            lastLaunchMs=now
                            try {
                                val prep = if (prepared.proxyOnly) null else VpnService.prepare(this)
                                if (prep != null) {
                                    pendingIntent = prepared.intent
                                    vpnPermissionLauncher.launch(prep)
                                } else startSafely(prepared.intent)
                            } catch (error: RuntimeException) {
                                pendingIntent = null
                                NightLineVpnService.reportStartError("VPN permission unavailable (${error.javaClass.simpleName}).")
                            }
                        }
                    },
                    onStopSession = {
                        val intent = Intent(this, NightLineAppVpnService::class.java).apply {
                            action = NightLineVpnService.ACTION_STOP
                        }
                        runCatching { startService(intent) }.onFailure {
                            android.widget.Toast.makeText(this, if (settings.isPersian) "قطع اتصال ممکن نشد" else "Could not stop VPN",
                                android.widget.Toast.LENGTH_SHORT).show()
                        }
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

    val profiles by store.profiles.collectAsStateWithLifecycle()
    val subscriptions by store.subscriptions.collectAsStateWithLifecycle()
    val selectedId by store.selectedProfileId.collectAsStateWithLifecycle()
    val settings by store.settings.collectAsStateWithLifecycle()

    val connState by NightLineVpnService.serviceState.collectAsStateWithLifecycle()
    val sessionMode by NightLineVpnService.sessionMode.collectAsStateWithLifecycle()
    val trafficStats by NightLineVpnService.trafficStats.collectAsStateWithLifecycle()
    val lastError by NightLineVpnService.lastError.collectAsStateWithLifecycle()
    val connectedSince by NightLineVpnService.connectedSince.collectAsStateWithLifecycle()
    val storageWarnings by store.storageWarnings.collectAsStateWithLifecycle()

    var appMessage by remember { mutableStateOf<String?>(null) }
    val runningProfile by NightLineVpnService.runningProfile.collectAsStateWithLifecycle()
    val runningPort by NightLineVpnService.runningPort.collectAsStateWithLifecycle()
    val activeProfile = runningProfile ?: profiles.find { it.id == selectedId }
    var shortcut by androidx.compose.runtime.saveable.rememberSaveable { mutableStateOf(false) }
    var settingsPage by androidx.compose.runtime.saveable.rememberSaveable { mutableStateOf(SettingsPage.ROOT) }
    val navController = rememberNavController()
    val backStack by navController.currentBackStackEntryAsState()
    val currentRoute = backStack?.destination?.route
    val direction = if (androidx.compose.ui.platform.LocalLayoutDirection.current ==
        androidx.compose.ui.unit.LayoutDirection.Rtl) -1 else 1
    androidx.compose.runtime.LaunchedEffect(currentRoute,settingsPage) { appMessage=null }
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
        ConnectionState.CONNECTED -> if (isFa) "فعال" else "Active"
        ConnectionState.CONNECTING -> if (isFa) "در حال اتصال" else "Connecting"
        ConnectionState.VERIFYING_DATAPATH -> if (isFa) "در حال اتصال" else "Connecting"
        ConnectionState.STOPPING -> if (isFa) "در حال توقف" else "Stopping"
        ConnectionState.ERROR -> if (isFa) "خطا" else "Error"
        ConnectionState.DISCONNECTED -> if (isFa) "قطع" else "Disconnected"
    }

    Scaffold(
        topBar = {
            Surface(color = MaterialTheme.colorScheme.background) {
                Column(
                    modifier = Modifier.fillMaxWidth().statusBarsPadding().padding(horizontal = NL.pagePadding, vertical = NL.space8)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth().heightIn(min = NL.touch),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(modifier = Modifier.weight(1f), verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(NL.space8)) {
                            Surface(shape = CircleShape, color = MaterialTheme.colorScheme.primaryContainer) {
                                Image(painterResource(R.drawable.ic_brand), null, Modifier.size(36.dp).padding(5.dp),
                                    colorFilter = androidx.compose.ui.graphics.ColorFilter.tint(MaterialTheme.colorScheme.primary))
                            }
                            androidx.compose.foundation.layout.Column(Modifier.weight(1f)) {
                            val brand = MaterialTheme.typography.titleMedium
                            Text("NightLineNG", style = when (LocalNightStyle.current) {
                                AppThemeStyle.FRONTIER_DUSK -> brand.copy(fontFamily = RyeLogoFamily,
                                    fontWeight = androidx.compose.ui.text.font.FontWeight.Normal)
                                AppThemeStyle.NIGHTLINE_VINTAGE -> brand.copy(fontFamily = CinzelLogoFamily)
                                else -> brand
                            },
                                maxLines = 1, softWrap = false, overflow = TextOverflow.Ellipsis)
                            if(currentRoute==MainTab.HOME.route) Text("v"+BuildConfig.VERSION_NAME,style=MaterialTheme.typography.labelSmall,
                                color=MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                        if(currentRoute==MainTab.HOME.route) com.nightline.ng.ui.screens.RepositoryButton(settings.reducedMotion)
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
            NavigationBar(containerColor = MaterialTheme.colorScheme.surface) {
                MainTab.entries.forEach { tab ->
                    NavigationBarItem(
                        selected = currentRoute == tab.route,
                        onClick = {
                            if(shortcut || tab==MainTab.SETTINGS) { shortcut=false;settingsPage=SettingsPage.ROOT }
                            if(currentRoute==tab.route) {
                                if(tab==MainTab.SETTINGS) settingsPage=SettingsPage.ROOT
                            } else navController.navigate(tab.route) {
                                popUpTo(navController.graph.startDestinationId) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = {
                            val lift = androidx.compose.animation.core.animateFloatAsState(
                                if (currentRoute == tab.route) 1f else 0f,
                                animationSpec=tween(if (settings.reducedMotion) 0 else 190),label="tab")
                            Icon(tab.icon, contentDescription=null,modifier=Modifier.graphicsLayer {
                                scaleX=1f+lift.value*.09f
                                scaleY=scaleX
                                translationY= -lift.value*density
                            })
                        },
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
            appMessage?.let { message ->
                com.nightline.ng.ui.screens.SignalNote(message) { appMessage=null }
            }
            NavHost(
                navController = navController,
                startDestination = MainTab.HOME.route,
                modifier = Modifier.fillMaxSize(),
                enterTransition = {
                    if (settings.reducedMotion) EnterTransition.None
                    else {
                        val forward = MainTab.entries.indexOfFirst { it.route==targetState.destination.route } >
                            MainTab.entries.indexOfFirst { it.route==initialState.destination.route }
                        val sign = if (forward) direction else -direction
                        fadeIn(tween(195)) + slideInHorizontally(tween(240)) { sign * it / 9 }
                    }
                },
                exitTransition = {
                    if (settings.reducedMotion) ExitTransition.None else fadeOut(tween(160))
                },
                popEnterTransition = {
                    if (settings.reducedMotion) EnterTransition.None else fadeIn(tween(190)) + slideInHorizontally(tween(215)) { -direction * it / 11 }
                },
                popExitTransition = {
                    if (settings.reducedMotion) ExitTransition.None else fadeOut(tween(145)) + slideOutHorizontally(tween(170)) { direction * it / 10 }
                }
            ) {
                composable(MainTab.HOME.route) {
                    HomeScreen(
                        store = store,
                        settings = settings,
                        connectionState = connState,
                        sessionMode = sessionMode,
                        sessionPort = runningPort ?: settings.socksPort,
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
                            } else if (connState != ConnectionState.STOPPING && activeProfile != null) {
                                connect(activeProfile, false)
                            }
                        },
                        onConnectProfile = { profile, forceFragment -> connect(profile, forceFragment) },
                        onOpenEngine = { page ->
                            shortcut=true
                            settingsPage = page
                            navController.navigate(MainTab.SETTINGS.route) {
                                popUpTo(navController.graph.startDestinationId) { saveState=true }
                                launchSingleTop=true
                            }
                        },
                        onOpenNodes = { navController.navigate(MainTab.NODES.route) {
                            popUpTo(navController.graph.startDestinationId) { saveState=true }
                            launchSingleTop=true
                            restoreState=true
                        } }
                    )
                }
                composable(MainTab.NODES.route) {
                    NodesScreen(
                        store = store,
                        settings = settings,
                        profiles = profiles,
                        selectedProfileId = selectedId,
                        onStartTest = { node -> store.selectProfile(node.id); connect(node,false) },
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
                        initialPage = settingsPage,
                        easyConnect = { node ->
                            shortcut=false
                            settingsPage=SettingsPage.ROOT
                            navController.popBackStack(MainTab.HOME.route,false)
                            connect(node,false)
                        },
                        onPage = { target ->
                            settingsPage=target
                            if(shortcut && target==SettingsPage.ROOT) {
                                shortcut=false
                                navController.popBackStack()
                            }
                        },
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
