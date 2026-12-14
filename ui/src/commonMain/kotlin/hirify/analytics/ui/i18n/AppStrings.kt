package hirify.analytics.ui.i18n

import androidx.compose.runtime.staticCompositionLocalOf

interface AppStrings {
    // Common
    val ok: String
    val cancel: String
    val confirm: String
    val settings: String
    val about: String
    val openInBrowser: String

    // Main Screen
    val appName: String
    val allVacancies: String
    val stop: String
    val stopRecording: String
    val mic: String
    val voiceDictation: String
    
    // Sidebar
    val configureSources: String
    val reset: String
    val selectFiltersHint: String
    val newSeries: String
    val workFormat: String
    val workFormatTooltip: String
    val remote: String
    val hybrid: String
    val onsite: String
    val remoteType: String
    val remoteTypeTooltip: String
    val global: String
    val russia: String
    val europe: String
    val usa: String
    val specializations: String
    val specializationsTooltip: String
    val skills: String
    val skillsTooltip: String
    val and: String
    val or: String
    val grade: String
    val gradeTooltip: String
    val trainee: String
    val junior: String
    val middle: String
    val senior: String
    val lead: String
    val headGrade: String
    val director: String
    val cLevel: String
    val companyType: String
    val companyTypeTooltip: String
    val startup: String
    val corporation: String
    val productCompany: String
    val outsourcingCompany: String
    val searchPlaceholder: String
    val delete: String
    val titleFilter: String
    val titleFilterTooltip: String
    val titleFilterPlaceholder: String
    val country: String
    val countryTooltip: String
    val macroregion: String
    val macroregionTooltip: String
    val searchCountriesPlaceholder: String
    val searchGeoRegionsPlaceholder: String
    val searchSpecializationsPlaceholder: String
    val searchSkillsPlaceholder: String
    val employeeType: String
    val employeeTypeTooltip: String
    val employment: String
    val b2bContract: String
    val vacancyLanguage: String
    val vacancyLanguageTooltip: String
    val russian: String
    val english: String
    val englishLevel: String
    val englishLevelTooltip: String
    val status: String
    val statusTooltip: String
    val all: String
    val active: String
    val archived: String
    val includeScam: String
    val includeScamTooltip: String
    val source: String
    val sourceTooltip: String
    val scout: String
    val telegram: String
    val verified: String
    val recruiter: String
    
    // About
    val freeSoftware: String
    val builtWith: String
    val sourceCodeAvailable: String
    val sourceCodeAvailableOn: String
    val author: String
    val feedbackEmail: String
    val supportProject: String
    
    // Settings Screen
    val aiSettingsTitle: String
    val save: String
    val back: String
    val hirifyKeyWarning: String
    val hirifyKeyLabel: String
    val hirifyKeySupportingText: String
    val modelSelectionWarning: String
    val presetsLabel: String
    val selectPreset: String
    val apiKeyNotRequired: String
    val baseUrlLabel: String
    val modelLabel: String
    val transcriptionLanguageLabel: String
    val transcriptionLanguageSupportingText: String
    val speechRecognitionProviderLabel: String
    val selectProvider: String
    val sherpaRequiresModel: String
    val downloadModel: String
    val deleteModel: String
    val exit: String
    val modelDownloaded: String
    val error: String
    val advancedSettings: String
    val temperatureLabel: String
    val maxTokensLabel: String
    val testAiConnection: String
    val testingConnection: String
    val connectionSuccessful: String
    val connectionFailed: String
    val interfaceLanguage: String
    val chartPeriod: String
    val periodAll: String
    val period2Months: String
    val period3Months: String
    val period6Months: String
    val period1Year: String
    
    // Providers
    val openaiApiKeyLabel: String
    val openaiWhisperApiKeyLabel: String
    val openaiWhisperApiKeySupportingText: String
    val openaiWhisperProvider: String
    val sherpaLocalProvider: String
    val googleApiKeyLabel: String
    val googleSpeechApiKeyLabel: String
    val googleSpeechApiKeySupportingText: String
    val googleSpeechProvider: String
    val keyStoredInMemory: String

    // About Screen
    val aboutTitle: String
    val version: String
    val privacyPolicy: String
    val privacyPolicyDesc: String
    val openSource: String
    val openSourceDesc: String
    val contactUs: String

    // App Updates
    val checkForUpdates: String
    val checkingUpdates: String
    val updateAvailable: String
    val updateToVersion: String
    val installVersion: String
    val downloading: String
    val downloadingProgress: String
    val upToDate: String
    val currentVersionLabel: String
    val newVersionLabel: String
    val fileLabel: String
    val mbUnit: String
    val later: String
    val installMacDmg: String
    val installWindowsMsi: String
    val installLinuxDeb: String
    val installAndroidApk: String
    val updateCheckError: String
    val updateInstallError: String
}

object EnStrings : AppStrings {
    override val ok = "OK"
    override val cancel = "Cancel"
    override val confirm = "Confirm"
    override val settings = "Settings"
    override val about = "About"
    override val openInBrowser = "Open in browser"
    override val appName = "hirify analytics"
    override val allVacancies = "All vacancies"
    override val stop = "Stop"
    override val stopRecording = "Stop Recording"
    override val mic = "Mic"
    override val voiceDictation = "Voice Dictation"
    
    // Sidebar
    override val configureSources = "Configure sources"
    override val selectFiltersHint = "Select filters on the left (skills, specialization, grade…) to build a chart for this tab"
    override val newSeries = "New chart"
    override val reset = "Reset"
    override val workFormat = "Work format"
    override val workFormatTooltip = "Select format: remote work, hybrid format (a few days in the office) or fully onsite"
    override val remote = "Remote"
    override val hybrid = "Hybrid"
    override val onsite = "Onsite"
    override val remoteType = "Remote type"
    override val remoteTypeTooltip = "Specify where you can work from: Global (Worldwide), from Russia, from Europe, etc. Often employers limit the location even for remote work"
    override val global = "Global"
    override val russia = "Russia"
    override val europe = "Europe"
    override val usa = "USA"
    override val specializations = "Specializations"
    override val specializationsTooltip = "Select one or more professions. For example, Frontend, Backend, or QA"
    override val skills = "Skills"
    override val skillsTooltip = "Specify technologies and tools. The AND/OR switch allows you to search for vacancies that require ALL specified skills (AND), or AT LEAST ONE of them (OR)"
    override val and = "AND"
    override val or = "OR"
    override val grade = "Grade"
    override val gradeTooltip = "Required level of candidate experience: from Trainee to C-level"
    override val trainee = "Trainee"
    override val junior = "Junior"
    override val middle = "Middle"
    override val senior = "Senior"
    override val lead = "Lead"
    override val headGrade = "Head"
    override val director = "Director"
    override val cLevel = "C-level"
    override val companyType = "Company type"
    override val companyTypeTooltip = "Choose where you are more comfortable working: in a startup, corporation, product company, or outsourcing"
    override val startup = "Startup"
    override val corporation = "Corporation"
    override val productCompany = "Product company"
    override val outsourcingCompany = "Outsourcing company"
    override val searchPlaceholder = "Search..."
    override val delete = "Delete"
    override val titleFilter = "Search by title"
    override val titleFilterTooltip = "Search by job title or aliases, comma-separated (e.g. devops, sre)"
    override val titleFilterPlaceholder = "e.g. devops, sre"
    override val country = "Countries"
    override val countryTooltip = "Filter by one or more countries (Germany, Cyprus, etc.)"
    override val macroregion = "Geo-regions"
    override val macroregionTooltip = "Filter by geographic macroregion segments (europe, cis, usa, etc.)"
    override val searchCountriesPlaceholder = "Search countries"
    override val searchGeoRegionsPlaceholder = "Search geo-regions"
    override val searchSpecializationsPlaceholder = "Search specializations"
    override val searchSkillsPlaceholder = "Search skills"
    override val employeeType = "Employee type"
    override val employeeTypeTooltip = "Employment type (staff or B2B contract)"
    override val employment = "Staff"
    override val b2bContract = "B2B Contract"
    override val vacancyLanguage = "Vacancy language"
    override val vacancyLanguageTooltip = "Language of the vacancy description (Russian or English)"
    override val russian = "Russian"
    override val english = "English"
    override val englishLevel = "English level"
    override val englishLevelTooltip = "Required English level (A1 to C2)"
    override val status = "Status"
    override val statusTooltip = "Filter active, archived, or all vacancies"
    override val all = "All"
    override val active = "Active"
    override val archived = "Archived"
    override val includeScam = "Include suspicious"
    override val includeScamTooltip = "Show vacancies that look like spam/scam"
    override val source = "Source"
    override val sourceTooltip = "Primary source of the vacancy"
    override val scout = "Websites"
    override val telegram = "Telegram"
    override val verified = "Verified"
    override val recruiter = "Recruiters"
    
    override val freeSoftware = "This program is free software."
    override val builtWith = "Built with Kotlin Multiplatform and Compose Multiplatform for Android, Desktop, iOS, and Web."
    override val sourceCodeAvailable = "Source code is available on GitHub:\n"
    override val sourceCodeAvailableOn = "The source code is available on "
    override val author = "Author: "
    override val feedbackEmail = "Please send all comments and feedback to the email above."
    override val supportProject = "Support the Project"
    
    override val aiSettingsTitle = "AI Settings"
    override val save = "Save"
    override val back = "Back"
    override val hirifyKeyWarning = "To use this app, you need a Hirify analytics key. If you don't have one, please contact Hirify support."
    override val hirifyKeyLabel = "Hirify Analytics API Key"
    override val hirifyKeySupportingText = "API key for Hirify Vacancy Analytics."
    override val modelSelectionWarning = "Select an AI model for voice recognition and automatic filter setup. This allows you to get vacancy analytics simply by speaking your preferences out loud."
    override val presetsLabel = "Presets:"
    override val selectPreset = "Select Preset"
    override val apiKeyNotRequired = "API key is not required for local models\nTo download the selected model run: "
    override val baseUrlLabel = "Base URL"
    override val modelLabel = "Model"
    override val transcriptionLanguageLabel = "Transcription Language (ISO-639-1)"
    override val transcriptionLanguageSupportingText = "Language code for transcription. Leave empty for auto-detection."
    override val speechRecognitionProviderLabel = "Speech Recognition Provider:"
    override val selectProvider = "Select Provider"
    override val sherpaRequiresModel = "Sherpa-ONNX requires a ~150-200MB language model to be downloaded for offline use."
    override val downloadModel = "Download Model"
    override val deleteModel = "Delete Model"
    override val exit = "Exit"
    override val modelDownloaded = "Model is downloaded and ready."
    override val error = "Error"
    override val advancedSettings = "Advanced Settings:"
    override val temperatureLabel = "Temperature"
    override val maxTokensLabel = "Max Tokens"
    override val testAiConnection = "Test AI Connection"
    override val testingConnection = "Testing connection..."
    override val connectionSuccessful = "Connection successful!"
    override val connectionFailed = "Connection failed"
    override val interfaceLanguage = "Interface Language"
    override val chartPeriod = "Chart Period"
    override val periodAll = "All time"
    override val period2Months = "2 months"
    override val period3Months = "3 months"
    override val period6Months = "6 months"
    override val period1Year = "1 year"
    
    override val openaiApiKeyLabel = "OpenAI API Key"
    override val openaiWhisperApiKeyLabel = "OpenAI API Key (Whisper)"
    override val openaiWhisperApiKeySupportingText = "API key for OpenAI Whisper transcription."
    override val openaiWhisperProvider = "OpenAI Whisper (Recommended)"
    override val sherpaLocalProvider = "Sherpa-ONNX Local (Offline & Free)"
    override val googleApiKeyLabel = "Google AI API Key"
    override val googleSpeechApiKeyLabel = "Google AI API Key (Speech-to-Text)"
    override val googleSpeechApiKeySupportingText = "API key for Google Speech-to-Text."
    override val googleSpeechProvider = "Google Speech-to-Text (best for Georgian)"
    override val keyStoredInMemory = "Provided key is stored in memory and masked in logs."

    override val aboutTitle = "About Hirify Analytics"
    override val version = "Version: 1.0.7"
    override val privacyPolicy = "Privacy Policy"
    override val privacyPolicyDesc = "This application respects your privacy. Analytics data is processed according to our terms of service."
    override val openSource = "Open Source Components"
    override val openSourceDesc = "This software uses open source components. See the repository for details."
    override val contactUs = "Contact Us"

    override val checkForUpdates = "Check for updates"
    override val checkingUpdates = "Checking..."
    override val updateAvailable = "Update available"
    override val updateToVersion = "Update to v"
    override val installVersion = "Install v"
    override val downloading = "Downloading"
    override val downloadingProgress = "Downloading:"
    override val upToDate = "You have the latest version"
    override val currentVersionLabel = "Current version:"
    override val newVersionLabel = "New:"
    override val fileLabel = "File:"
    override val mbUnit = "MB"
    override val later = "Later"
    override val installMacDmg = "Download & open .dmg"
    override val installWindowsMsi = "Download & install"
    override val installLinuxDeb = "Download .deb"
    override val installAndroidApk = "Download in browser"
    override val updateCheckError = "Failed to check for updates"
    override val updateInstallError = "Failed to install update"
}

object RuStrings : AppStrings {
    override val ok = "ОК"
    override val cancel = "Отмена"
    override val confirm = "Подтвердить"
    override val settings = "Настройки"
    override val about = "О программе"
    override val openInBrowser = "Открыть в браузере"
    override val appName = "hirify analytics"
    override val allVacancies = "Все вакансии"
    override val stop = "Стоп"
    override val stopRecording = "Остановить запись"
    override val mic = "Микрофон"
    override val voiceDictation = "Голосовой ввод"
    
    // Sidebar
    override val configureSources = "Настроить источники"
    override val selectFiltersHint = "Выберите фильтры слева (навыки, специализация, грейд…), чтобы построить график для этой вкладки"
    override val reset = "Сбросить"
    override val newSeries = "Новый график"
    override val workFormat = "Формат работы"
    override val workFormatTooltip = "Выберите формат: удаленная работа, гибридный формат (несколько дней в офисе) или полностью в офисе"
    override val remote = "Удаленно"
    override val hybrid = "Гибрид"
    override val onsite = "В офисе"
    override val remoteType = "Тип удаленки"
    override val remoteTypeTooltip = "Укажите, откуда вы можете работать: Глобал (Worldwide), из РФ, из Европы и т.д. Часто работодатели ограничивают локацию даже для удаленки"
    override val global = "Глобал"
    override val russia = "РФ"
    override val europe = "Европа"
    override val usa = "США"
    override val specializations = "Специализации"
    override val specializationsTooltip = "Выберите одну или несколько профессий. Например, Frontend, Backend или QA"
    override val skills = "Навыки"
    override val skillsTooltip = "Укажите технологии и инструменты. Переключатель И/ИЛИ позволяет искать вакансии, где требуются ВСЕ указанные навыки (И), либо ХОТЯ БЫ ОДИН из них (ИЛИ)"
    override val and = "И"
    override val or = "ИЛИ"
    override val grade = "Грейд"
    override val gradeTooltip = "Требуемый уровень опыта кандидата: от стажера (Trainee) до руководителя (C-level)"
    override val trainee = "Стажер"
    override val junior = "Джуниор"
    override val middle = "Мидл"
    override val senior = "Сеньор"
    override val lead = "Лид"
    override val headGrade = "Head"
    override val director = "Директор"
    override val cLevel = "C-level"
    override val companyType = "Тип компании"
    override val companyTypeTooltip = "Выберите, где вам комфортнее работать: в стартапе, корпорации, продуктовой компании или в аутсорсе"
    override val startup = "Стартап"
    override val corporation = "Корпорация"
    override val productCompany = "Продуктовая компания"
    override val outsourcingCompany = "Аутсорс компания"
    override val searchPlaceholder = "Поиск..."
    override val delete = "Удалить"
    override val titleFilter = "Поиск по названию"
    override val titleFilterTooltip = "Поиск по названию вакансии или её алиасам через запятую (например, devops, sre)"
    override val titleFilterPlaceholder = "например, devops, sre"
    override val country = "Страны"
    override val countryTooltip = "Фильтр по одной или нескольким странам (Германия, Кипр и т.д.)"
    override val macroregion = "Гео-регионы"
    override val macroregionTooltip = "Фильтр по географическим сегментам (Европа, РФ, СНГ, США и т.д.)"
    override val searchCountriesPlaceholder = "Искать страны"
    override val searchGeoRegionsPlaceholder = "Искать гео-регионы"
    override val searchSpecializationsPlaceholder = "Искать специализации"
    override val searchSkillsPlaceholder = "Искать навыки"
    override val employeeType = "Тип занятости"
    override val employeeTypeTooltip = "Формат оформления (в штат или B2B контракт)"
    override val employment = "Штат"
    override val b2bContract = "B2B-контракт"
    override val vacancyLanguage = "Язык вакансии"
    override val vacancyLanguageTooltip = "Язык описания вакансии (русский или английский)"
    override val russian = "Русский"
    override val english = "Английский"
    override val englishLevel = "Уровень английского"
    override val englishLevelTooltip = "Требуемый уровень владения английским языком (от A1 до C2)"
    override val status = "Статус вакансии"
    override val statusTooltip = "Показывать только активные, только архивные или все вакансии"
    override val all = "Все"
    override val active = "Активные"
    override val archived = "Архивные"
    override val includeScam = "Показывать подозрительные"
    override val includeScamTooltip = "Включать в выборку вакансии, которые похожи на спам или скам"
    override val source = "Первичный источник"
    override val sourceTooltip = "Откуда была получена вакансия"
    override val scout = "Сайты компаний"
    override val telegram = "Telegram"
    override val verified = "Проверенные"
    override val recruiter = "Рекрутеры"
    
    override val freeSoftware = "Эта программа является свободным программным обеспечением."
    override val builtWith = "Создано с использованием Kotlin Multiplatform и Compose Multiplatform для Android, Desktop, iOS и Web."
    override val sourceCodeAvailable = "Исходный код доступен на GitHub:\n"
    override val sourceCodeAvailableOn = "Исходный код доступен на "
    override val author = "Автор: "
    override val feedbackEmail = "Пожалуйста, отправляйте все комментарии и отзывы на указанный выше email."
    override val supportProject = "Поддержать проект"
    
    override val aiSettingsTitle = "Настройки ИИ"
    override val save = "Сохранить"
    override val back = "Назад"
    override val hirifyKeyWarning = "Для работы приложения необходим ключ аналитики Hirify. Если у вас его нет, обратитесь в службу поддержки Hirify."
    override val hirifyKeyLabel = "API Ключ Hirify Analytics"
    override val hirifyKeySupportingText = "API ключ для аналитики вакансий Hirify."
    override val modelSelectionWarning = "Выберите AI-модель для распознавания голоса и автоматической настройки фильтров. Это позволяет получать аналитику по вакансиям, просто произнося свои пожелания вслух."
    override val presetsLabel = "Пресеты:"
    override val selectPreset = "Выберите пресет"
    override val apiKeyNotRequired = "API ключ не требуется для локальных моделей\nДля загрузки выбранной модели выполните: "
    override val baseUrlLabel = "Базовый URL"
    override val modelLabel = "Модель"
    override val transcriptionLanguageLabel = "Язык распознавания (ISO-639-1)"
    override val transcriptionLanguageSupportingText = "Код языка для распознавания речи. Оставьте пустым для автоопределения."
    override val speechRecognitionProviderLabel = "Провайдер распознавания речи:"
    override val selectProvider = "Выберите провайдера"
    override val sherpaRequiresModel = "Sherpa-ONNX требует загрузки языковой модели (~150-200 МБ) для работы офлайн."
    override val downloadModel = "Скачать модель"
    override val deleteModel = "Удалить модель"
    override val exit = "Выход"
    override val modelDownloaded = "Модель загружена и готова к работе."
    override val error = "Ошибка"
    override val advancedSettings = "Дополнительные настройки:"
    override val temperatureLabel = "Температура"
    override val maxTokensLabel = "Макс. токенов"
    override val testAiConnection = "Проверить подключение ИИ"
    override val testingConnection = "Проверка подключения..."
    override val connectionSuccessful = "Подключение успешно!"
    override val connectionFailed = "Ошибка подключения"
    override val interfaceLanguage = "Язык интерфейса"
    override val chartPeriod = "Период графиков"
    override val periodAll = "Весь период"
    override val period2Months = "2 месяца"
    override val period3Months = "3 месяца"
    override val period6Months = "6 месяцев"
    override val period1Year = "1 год"
    
    override val openaiApiKeyLabel = "OpenAI API Ключ"
    override val openaiWhisperApiKeyLabel = "OpenAI API Ключ (Whisper)"
    override val openaiWhisperApiKeySupportingText = "Ключ API для OpenAI Whisper."
    override val openaiWhisperProvider = "OpenAI Whisper (Рекомендуется)"
    override val sherpaLocalProvider = "Sherpa-ONNX Local (Офлайн и бесплатно)"
    override val googleApiKeyLabel = "Google AI API Ключ"
    override val googleSpeechApiKeyLabel = "Google AI API Ключ (Speech-to-Text)"
    override val googleSpeechApiKeySupportingText = "Ключ API для Google Speech-to-Text."
    override val googleSpeechProvider = "Google Speech-to-Text (лучше для грузинского)"
    override val keyStoredInMemory = "Ключ сохраняется в памяти и маскируется в логах."

    override val aboutTitle = "О Hirify Analytics"
    override val version = "Версия: 1.0.7"
    override val privacyPolicy = "Политика конфиденциальности"
    override val privacyPolicyDesc = "Это приложение уважает вашу конфиденциальность. Данные аналитики обрабатываются в соответствии с нашими условиями предоставления услуг."
    override val openSource = "Открытое ПО"
    override val openSourceDesc = "В этом ПО используются компоненты с открытым исходным кодом. Подробности см. в репозитории."
    override val contactUs = "Свяжитесь с нами"

    override val checkForUpdates = "Проверить обновления"
    override val checkingUpdates = "Проверка..."
    override val updateAvailable = "Доступно обновление"
    override val updateToVersion = "Обновить до v"
    override val installVersion = "Установить v"
    override val downloading = "Загрузка"
    override val downloadingProgress = "Скачивание:"
    override val upToDate = "Установлена последняя версия"
    override val currentVersionLabel = "Текущая версия:"
    override val newVersionLabel = "Новая:"
    override val fileLabel = "Файл:"
    override val mbUnit = "МБ"
    override val later = "Позже"
    override val installMacDmg = "Скачать и открыть .dmg"
    override val installWindowsMsi = "Скачать и установить"
    override val installLinuxDeb = "Скачать .deb"
    override val installAndroidApk = "Скачать в браузере"
    override val updateCheckError = "Ошибка проверки обновлений"
    override val updateInstallError = "Ошибка установки обновления"
}

val LocalAppStrings = staticCompositionLocalOf<AppStrings> { EnStrings }
val LocalLanguageUpdater = staticCompositionLocalOf<(String) -> Unit> { {} }
