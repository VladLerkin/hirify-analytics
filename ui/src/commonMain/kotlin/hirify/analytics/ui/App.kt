package hirify.analytics.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import cafe.adriel.voyager.navigator.Navigator
import cafe.adriel.voyager.transitions.SlideTransition
import hirify.analytics.core.BuildConfig
import hirify.analytics.core.di.coreModule
import hirify.analytics.core.update.AppUpdateInfo
import hirify.analytics.core.update.AppUpdateManager
import hirify.analytics.core.update.UpdateState
import hirify.analytics.ui.di.uiModule
import hirify.analytics.ui.i18n.EnStrings
import hirify.analytics.ui.i18n.LocalAppStrings
import hirify.analytics.ui.i18n.LocalLanguageUpdater
import hirify.analytics.ui.i18n.RuStrings
import hirify.analytics.ui.theme.HirifyTheme
import kotlinx.coroutines.launch
import org.koin.compose.KoinApplication
import org.koin.compose.koinInject

@Composable
fun App(
    updateManager: AppUpdateManager? = null,
) {
    @Suppress("DEPRECATION")
    KoinApplication(application = {
        modules(coreModule, uiModule)
    }) {
        HirifyTheme {
            val storage = koinInject<hirify.analytics.core.ai.AiSettingsStorage>()
            var language by remember { mutableStateOf(storage.loadConfig().interfaceLanguage) }
            val strings = remember(language) { if (language == "ru") RuStrings else EnStrings }

            val appScope = rememberCoroutineScope()
            val currentVersion = BuildConfig.APP_VERSION
            var updateState by remember { mutableStateOf<UpdateState>(UpdateState.Idle) }
            var showUpdateDialog by remember { mutableStateOf(false) }

            fun checkForUpdates(manual: Boolean) {
                val manager = updateManager ?: return
                appScope.launch {
                    if (manual) updateState = UpdateState.Checking
                    manager.checkForUpdate(currentVersion)
                        .onSuccess { info ->
                            if (info != null) {
                                updateState = UpdateState.Available(info)
                                if (manual) showUpdateDialog = true
                            } else if (manual) {
                                updateState = UpdateState.UpToDate(currentVersion)
                            }
                        }
                        .onFailure { err ->
                            if (manual) {
                                updateState = UpdateState.Error(err.message ?: strings.updateCheckError)
                            }
                        }
                }
            }

            fun startUpdateInstall(info: AppUpdateInfo) {
                val manager = updateManager ?: return
                appScope.launch {
                    updateState = UpdateState.Downloading(info, progress = null)
                    manager.downloadAndInstall(info) { progress ->
                        updateState = UpdateState.Downloading(info, progress = progress)
                    }.onSuccess { msg ->
                        updateState = UpdateState.ReadyToInstall(info, msg)
                    }.onFailure { err ->
                        updateState = UpdateState.Error(err.message ?: strings.updateInstallError, info = info)
                    }
                }
            }

            LaunchedEffect(updateManager) {
                if (updateManager != null) {
                    checkForUpdates(manual = false)
                }
            }

            val updateController = remember(updateManager, updateState) {
                AppUpdateController(
                    state = updateState,
                    canCheckUpdates = updateManager != null,
                    onCheckUpdates = { checkForUpdates(manual = true) },
                    onOpenUpdateDialog = { showUpdateDialog = true },
                )
            }

            CompositionLocalProvider(
                LocalAppStrings provides strings,
                LocalLanguageUpdater provides { newLang -> language = newLang },
                LocalAppUpdateController provides updateController,
            ) {
                Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                    Navigator(MainWorkspaceScreen()) { navigator ->
                        SlideTransition(navigator)
                    }
                }

                if (showUpdateDialog && updateManager != null) {
                    AppUpdateDialog(
                        currentVersion = currentVersion,
                        updateState = updateState,
                        installAction = updateManager.installer.installAction,
                        onInstall = { info -> startUpdateInstall(info) },
                        onDismiss = { showUpdateDialog = false },
                    )
                }
            }
        }
    }
}
