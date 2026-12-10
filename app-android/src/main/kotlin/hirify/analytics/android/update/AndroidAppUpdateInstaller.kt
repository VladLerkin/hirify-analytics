package hirify.analytics.android.update

import android.content.Context
import android.content.Intent
import android.net.Uri
import hirify.analytics.core.update.AppUpdateInfo
import hirify.analytics.core.update.AppUpdateInstaller
import hirify.analytics.core.update.UpdateInstallAction
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.net.HttpURLConnection
import java.net.URI

class AndroidAppUpdateInstaller(
    private val context: Context,
) : AppUpdateInstaller {

    override val platformLabel: String = "Android"
    override val targetAssetExtensions: List<String> = listOf(".apk")
    override val installAction: UpdateInstallAction = UpdateInstallAction.ANDROID_APK

    override suspend fun fetchLatestReleaseJson(apiUrl: String): Result<String> =
        withContext(Dispatchers.IO) {
            runCatching {
                val conn = openConnectionFollowingRedirects(apiUrl, accept = "application/vnd.github+json")
                try {
                    val code = conn.responseCode
                    if (code !in 200..299) {
                        error("GitHub API returned HTTP $code")
                    }
                    conn.inputStream.bufferedReader(Charsets.UTF_8).use { it.readText() }
                } finally {
                    conn.disconnect()
                }
            }
        }

    override suspend fun downloadAndInstall(
        info: AppUpdateInfo,
        onProgress: (Float?) -> Unit,
    ): Result<String> = withContext(Dispatchers.Main) {
        runCatching {
            val targetUrl = info.asset?.downloadUrl?.takeIf { it.isNotBlank() } ?: info.releaseUrl
            val browserIntent = Intent(Intent.ACTION_VIEW, Uri.parse(targetUrl)).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(browserIntent)
            if (info.asset != null) {
                "Opened ${info.asset!!.name} in your browser. Tap the downloaded file to install."
            } else {
                "Opened GitHub Releases in your browser."
            }
        }
    }

    private fun openConnectionFollowingRedirects(url: String, accept: String): HttpURLConnection {
        var currentUrl = url
        repeat(6) {
            val conn = (URI(currentUrl).toURL().openConnection() as HttpURLConnection).apply {
                instanceFollowRedirects = false
                connectTimeout = 15_000
                readTimeout = 30_000
                setRequestProperty("User-Agent", "HirifyAnalytics-Updater")
                setRequestProperty("Accept", accept)
            }
            val code = conn.responseCode
            if (code in setOf(301, 302, 303, 307, 308)) {
                val location = conn.getHeaderField("Location")
                conn.disconnect()
                if (location.isNullOrBlank()) error("Empty redirect while checking for updates")
                currentUrl = URI(currentUrl).resolve(location).toString()
            } else {
                return conn
            }
        }
        error("Too many redirects while checking for updates")
    }
}
