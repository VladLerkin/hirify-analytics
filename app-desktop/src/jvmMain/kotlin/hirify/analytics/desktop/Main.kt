package hirify.analytics.desktop

import androidx.compose.runtime.remember
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import hirify.analytics.core.di.initKoin
import hirify.analytics.core.di.platformModule
import hirify.analytics.core.update.AppUpdateManager
import hirify.analytics.core.update.DesktopAppUpdateInstaller
import hirify.analytics.ui.App
import hirify.analytics.ui.di.uiModule

fun main() {
    initKoin(
        additionalModules = listOf(uiModule, platformModule)
    )
    application {
        val updateManager = remember {
            AppUpdateManager(
                installer = DesktopAppUpdateInstaller(
                    onRequestAppExit = ::exitApplication,
                ),
            )
        }
        Window(onCloseRequest = ::exitApplication, title = "Hirify Analytics") {
            App(updateManager = updateManager)
        }
    }
}
