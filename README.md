# ⚡️ Hirify Analytics

> A cross-platform HR analytics and job market analysis tool built with Kotlin Multiplatform and Compose Multiplatform.

[![Kotlin](https://img.shields.io/badge/Kotlin-2.5.0-blue.svg?logo=kotlin)](http://kotlinlang.org)
[![Compose Multiplatform](https://img.shields.io/badge/Compose%20Multiplatform-1.13.0-brightgreen)](https://www.jetbrains.com/lp/compose-multiplatform/)
[![Gradle](https://img.shields.io/badge/Gradle-9.8.1-02303A.svg?logo=gradle)](https://gradle.org)
[![Support the Project](https://img.shields.io/badge/Support%20the%20Project-DonationAlerts-F57507.svg)](https://www.donationalerts.com/r/vladlerkin)

## ✨ Features

- 📊 **Interactive Analytics Dashboards** — Visualize real-time job market data and HR metrics with configurable time ranges (2, 3, 6, 12 months, or All Time).
- 📈 **Multiple Chart Series** — Compare up to 5 different job market queries simultaneously (Google Trends style).
- 🔍 **Deep Vacancy Filtering** — Filter by specializations, skills (AND/OR), grades, work format, remote type, countries, geo-regions, title keywords, company type, employment type, language, and sources.
- 🎤 **Voice Input (AI)** — Dictate your filters by voice using cloud (OpenAI Whisper, Google Speech-to-Text) or offline (Sherpa-ONNX) speech recognition paired with cloud (OpenAI, Google Gemini) or local (Ollama, on-device Llamatik) LLMs.
- 🎨 **Modern UI** — Built with Compose Multiplatform with English and Russian localization.
- 🌐 **Cross-Platform** — Available on macOS, Linux, Windows, Android, Web (Wasm), and iOS.

## 📦 Download

<div align="center">

### [⬇️ Download Latest Release](https://github.com/VladLerkin/hirify-analytics/releases)

**[📄 View Release Notes (Changelog)](https://github.com/VladLerkin/hirify-analytics/blob/main/RELEASE_NOTES.md)**

</div>

**Supported platforms:**
- 🖥️ **macOS** — `.dmg` installer (Apple Silicon)
- 🐧 **Linux** — `.deb` package
- 🪟 **Windows** — `.msi` installer
- 📱 **Android** — `.apk` for Android 8.0+
- 🌐 **Web** — Browser distribution (Wasm)
- 🍎 **iOS** — Developer build

> 💡 No compilation needed for end users — just download and run for free.

## 👤 Quick Start (For Users)

### 1. Install the App
Download the installer for your platform from [GitHub Releases](https://github.com/VladLerkin/hirify-analytics/releases) and launch **Hirify Analytics**.

### 2. Configure Your Hirify API Key (Required)
Before charts and filter autocomplete can load data, you need a **Hirify Analytics API Key**:
1. Open **Settings** (⚙️ icon in the top bar, or `⋮` → **Settings** / `Настройки` on mobile portrait).
2. Enter your **Hirify Analytics API Key** (`hrf_...`). If you don't have one yet, request it from Hirify support.
3. Click **Save** (✓) in the top-right corner.

### 3. Set Up Voice Input & AI (Optional)
If you want to configure filters by speaking out loud (**Voice Dictation** / `Голосовой ввод`), configure an LLM and speech-to-text provider in the same **Settings** (`Настройки ИИ`) screen:

- **AI Model (LLM) — translates your voice query into filters:**
  - **OpenAI GPT-6 Luna** *(recommended)* — enter your OpenAI API key (`sk-...`).
  - **Google Gemini 4 Hydrogen** — enter your Google AI API key (`AIza...`).
  - **Ollama Gemma 4 E4B (local)** — no API key required; install [Ollama](https://ollama.com) and run `ollama run gemma4-e4b-text` (default URL: `http://localhost:11434`).
  - **Local Gemma 4 E4B QAT (Offline & Free)** — runs directly on-device via Llamatik; click **Download Model** (~4–4.5 GB) inside Settings.
- **Speech Recognition Provider (STT):**
  - **OpenAI Whisper** *(recommended)* — uses your OpenAI API key.
  - **Sherpa-ONNX Local (Offline & Free)** — click **Download Model** (~150–200 MB) in Settings to transcribe completely offline.
  - **Google Speech-to-Text** — uses your Google AI API key.
- *(Optional)* Set **Transcription Language** (`ru`, `en`, `ka`, etc., or leave blank for auto-detection), choose **Interface Language** (Русский / English) and default **Chart Period**, then click **Test AI Connection** to verify your setup and hit **Save** (✓).

### 4. Build & Compare Charts
- Select filters in the left sidebar (specializations, skills with `AND`/`OR`, grade, work format, region, etc.) — or click **Voice Dictation** (`Голосовой ввод`) to fill them by voice.
- Click **`+`** above the chart to add up to 5 comparison tabs and view trends side by side.
- Switch chart time ranges above the graph, or click **Open in browser** (↗) to view matching vacancies directly on Hirify.

## 💻 Building from Source (For Developers)

### Prerequisites
- **JDK 25** (Temurin / OpenJDK)
- **Android SDK** (only needed for Android builds — `compileSdk` 37.1 / `targetSdk` 37)
- **Xcode** on macOS (only needed for iOS builds)

### Run on macOS / Desktop
```bash
./gradlew :app-desktop:run
```

### Build & Install on Android
```bash
./gradlew :app-android:installDebug
```

### Run on Web (Wasm)
```bash
./gradlew :app-web:wasmJsBrowserDevelopmentRun
```

### Build for iOS
```bash
./gradlew :app-ios:linkDebugFrameworkIosSimulatorArm64
```

> 📖 **Detailed guides:** [Desktop](docs/BUILD_DESKTOP.md) • [Android](docs/BUILD_ANDROID.md) • [iOS](docs/BUILD_IOS.md) • [Hirify Analytics API](docs/PARTNER-ANALYTICS-API.md)

## 🏗️ Architecture

```text
hirify-analytics/
├── core/                   # Shared domain models, Hirify API client, AI & STT clients
├── ui/                     # Shared Compose UI components, Dashboards & Settings
├── app-desktop/            # Desktop application (macOS, Linux, Windows)
├── app-android/            # Android application
├── app-ios/                # iOS Kotlin/Native framework
├── iosApp/                 # Xcode project for iOS
├── app-web/                # Web application (Kotlin/Wasm)
├── docs/                   # Build, API & troubleshooting documentation
└── gradle/
    └── libs.versions.toml  # Centralized Dependency Management (Version Catalog)
```

## 🛠️ Tech Stack & Dependencies

The project uses **Gradle Version Catalog** for centralized dependency management. All versions are defined in `gradle/libs.versions.toml`.

| Component | Version |
|-----------|---------|
| Kotlin | 2.5.0 |
| Compose Multiplatform | 1.13.0 |
| Android Compose BOM | 2026.12.00 |
| Gradle | 9.8.1 |
| Android Gradle Plugin | 9.5.3 |
| Ktor | 3.6.3 |
| Koin | 4.2.2 |
| Llamatik (On-Device LLM) | 1.10.1 |
| JDK | 25 |
| Android Target SDK | 37 |

## 🐛 Troubleshooting

<details>
<summary><b>JDK Version Issues</b></summary>

Ensure you're using JDK 25:
```bash
export JAVA_HOME=$(/usr/libexec/java_home -v 25)
```
</details>

<details>
<summary><b>Android SDK Not Found</b></summary>

Create `local.properties` in the project root (gitignored):
```properties
sdk.dir=/Users/<you>/Library/Android/sdk
```
</details>

<details>
<summary><b>Local Storage & Privacy</b></summary>

API keys and settings are stored strictly locally on your device:
- **Desktop:** Java Preferences API with AES encryption.
- **Android:** `EncryptedSharedPreferences` (AES-256).
- **iOS:** Keychain (API keys) and `NSUserDefaults` (preferences).
- Offline LLM (Llamatik) and STT (Sherpa-ONNX) models are downloaded to local app storage.
</details>

<details>
<summary><b>AI & Voice Input Issues</b></summary>

See [docs/AI_TROUBLESHOOTING.md](docs/AI_TROUBLESHOOTING.md) for common LLM, microphone, and offline model issues.
</details>

## ❤️ Support the Project

**Hirify Analytics** is a free, open-source project built and maintained to provide accessible HR analytics and job market insights.

If you find this project useful and would like to support its ongoing development, you can make a donation via DonationAlerts:

[![Support via DonationAlerts](https://img.shields.io/badge/Support%20via%20DonationAlerts-F57507?style=for-the-badge)](https://www.donationalerts.com/r/vladlerkin)

👉 [https://www.donationalerts.com/r/vladlerkin](https://www.donationalerts.com/r/vladlerkin)

Thank you for supporting open-source! 🙏

## 📝 License

This project is licensed under the MIT License - see the LICENSE file for details.

---

<p align="center">Made with ❤️ using Kotlin Multiplatform</p>
