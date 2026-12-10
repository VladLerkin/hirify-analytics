package hirify.analytics.core.update

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

class AppUpdaterTest {

    @Test
    fun semverComparisonHandlesPrefixesAndSuffixes() {
        assertTrue(isNewerVersion("v1.0.59", "1.0.58"))
        assertTrue(isNewerVersion("1.1.0", "1.0.58"))
        assertTrue(isNewerVersion("2.0.0", "1.9.9"))
        assertTrue(isNewerVersion("v1.0.59", "1.0.58-debug"))

        assertFalse(isNewerVersion("v1.0.58", "1.0.58"))
        assertFalse(isNewerVersion("v1.0.57", "1.0.58"))
        assertFalse(isNewerVersion("v1.0.58", "1.0.58-debug"))
    }

    @Test
    fun parseGitHubReleaseSelectsMatchingPlatformAsset() {
        val json = """
            {
              "tag_name": "v1.0.59",
              "html_url": "https://github.com/VladLerkin/hirify-analytics/releases/tag/v1.0.59",
              "body": "### What's New\n- In-app updates",
              "draft": false,
              "prerelease": false,
              "assets": [
                {
                  "name": "hirify-analytics-1.0.59.dmg",
                  "browser_download_url": "https://example.com/hirify-analytics-1.0.59.dmg",
                  "size": 52428800
                },
                {
                  "name": "hirify-analytics-1.0.59.msi",
                  "browser_download_url": "https://example.com/hirify-analytics-1.0.59.msi",
                  "size": 48000000
                },
                {
                  "name": "hirify-analytics-1.0.59.deb",
                  "browser_download_url": "https://example.com/hirify-analytics-1.0.59.deb",
                  "size": 45000000
                },
                {
                  "name": "app-android-release.apk",
                  "browser_download_url": "https://example.com/app-android-release.apk",
                  "size": 25000000
                }
              ]
            }
        """.trimIndent()

        val macUpdate = parseGitHubRelease(json, "1.0.58", listOf(".dmg"))
        assertNotNull(macUpdate)
        assertEquals("1.0.59", macUpdate.version)
        assertEquals("hirify-analytics-1.0.59.dmg", macUpdate.asset?.name)
        assertEquals(52428800L, macUpdate.asset?.sizeBytes)

        val linuxUpdate = parseGitHubRelease(json, "1.0.58", listOf(".deb"))
        assertNotNull(linuxUpdate)
        assertEquals("hirify-analytics-1.0.59.deb", linuxUpdate.asset?.name)

        val androidUpdate = parseGitHubRelease(json, "1.0.58", listOf(".apk"))
        assertNotNull(androidUpdate)
        assertEquals("app-android-release.apk", androidUpdate.asset?.name)

        // Already up to date -> null
        assertNull(parseGitHubRelease(json, "1.0.59", listOf(".dmg")))
    }

    @Test
    fun parseGitHubReleaseSkipsDraftsAndPrereleases() {
        val prereleaseJson = """
            {
              "tag_name": "v1.0.60-rc1",
              "html_url": "https://github.com/VladLerkin/hirify-analytics/releases/tag/v1.0.60-rc1",
              "draft": false,
              "prerelease": true,
              "assets": []
            }
        """.trimIndent()
        assertNull(parseGitHubRelease(prereleaseJson, "1.0.58", listOf(".dmg")))
    }
}
