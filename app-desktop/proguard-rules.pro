# ProGuard rules for Hirify Analytics Desktop

# General JVM and Coroutines
-keepattributes Signature, InnerClasses, EnclosingMethod, *Annotation*
-keep class kotlinx.coroutines.** { *; }

# Koin
-keep class org.koin.** { *; }

# Kotlinx Serialization
-keep class kotlinx.serialization.json.** { *; }
-keepclassmembernames class * {
    @kotlinx.serialization.SerialName <fields>;
}

# Ktor
-keep class io.ktor.** { *; }

# Desktop specific
-keep class hirify.analytics.desktop.MainKt { *; }
-keep class androidx.compose.desktop.** { *; }
-dontwarn androidx.compose.ui.platform.AccessibilityConfigImpl

# Models
-keep class hirify.analytics.core.model.** { *; }
-keep class hirify.analytics.core.update.** { *; }

# Fix for Java 25 / ProGuard issues
-dontwarn **
-ignorewarnings
-dontnote **
