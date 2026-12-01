package hirify.analytics.core.ai

import kotlinx.serialization.Serializable

/**
 * Types of supported AI providers.
 */
enum class AiProvider {
    OPENAI,      // OpenAI (GPT-4, GPT-3.5)
    GOOGLE,      // Google (Gemini)
    OLLAMA,      // Local model via Ollama
    CUSTOM,      // Custom endpoint (OpenAI-compatible API)
    LOCAL_LLAMATIK // Local on-device execution via Llamatik
}

/**
 * Types of supported audio transcription providers.
 */
enum class TranscriptionProvider {
    OPENAI_WHISPER,    // OpenAI Whisper API
    GOOGLE_SPEECH,     // Google Cloud Speech-to-Text
    SHERPA_LOCAL         // Local offline STT via Sherpa-ONNX
}

/**
 * Configuration for connecting to an AI service.
 */
@Serializable
data class AiConfig(
    val provider: String = "OPENAI",  // String for kotlinx.serialization compatibility
    @Deprecated("Use openaiApiKey, anthropicApiKey, or googleApiKey instead")
    val apiKey: String = "",  // Kept for backward compatibility
    val model: String = "gpt-6-luna",
    val baseUrl: String = "",  // For CUSTOM and OLLAMA
    val temperature: Double = 0.7,
    val maxTokens: Int = 4000,
    val language: String = "",  // Language for audio transcription (ISO-639-1 code, e.g. "ka" for Georgian)
    val transcriptionProvider: String = "OPENAI_WHISPER",  // Transcription provider: OPENAI_WHISPER or GOOGLE_SPEECH
    @Deprecated("Use googleApiKey instead")
    val googleApiKey: String = "",  // Kept for backward compatibility (transcription)
    
    // Separate API keys for each provider group
    val openaiApiKey: String = "",     // API key for OpenAI (GPT models and Whisper)
    val googleAiApiKey: String = "",   // API key for Google AI (Gemini models and Speech-to-Text)
    
    // Hirify API key for Job Analytics
    val hirifyApiKey: String = "",
    
    // Interface Language (e.g. "ru", "en")
    val interfaceLanguage: String = "ru",

    // Chart Display Period (e.g. "all", "2_months", "3_months", "6_months", "12_months")
    val chartPeriod: String = "all"
) {
    fun getChartPeriod(): hirify.analytics.core.analytics.ChartPeriod =
        hirify.analytics.core.analytics.ChartPeriod.fromStorageKey(chartPeriod)

    fun getProvider(): AiProvider =
        AiProvider.entries.firstOrNull { it.name == provider } ?: AiProvider.OPENAI
    
    fun getTranscriptionProvider(): TranscriptionProvider =
        TranscriptionProvider.entries.firstOrNull { it.name == transcriptionProvider }
            ?: TranscriptionProvider.OPENAI_WHISPER

    
    /**
     * Gets the actual API key for the current provider.
     * First checks provider-specific keys, then falls back to old fields.
     */
    @Suppress("DEPRECATION")
    fun getApiKeyForProvider(): String {
        return when (getProvider()) {
            AiProvider.OPENAI -> openaiApiKey.ifBlank { apiKey }.trim()
            AiProvider.GOOGLE -> googleAiApiKey.ifBlank { googleApiKey.ifBlank { apiKey } }.trim()
            AiProvider.OLLAMA, AiProvider.CUSTOM, AiProvider.LOCAL_LLAMATIK -> apiKey.trim()
        }
    }
    
    /**
     * Gets the actual API key for the transcription provider.
     */
    @Suppress("DEPRECATION")
    fun getApiKeyForTranscription(): String {
        return when (getTranscriptionProvider()) {
            TranscriptionProvider.OPENAI_WHISPER -> openaiApiKey.ifBlank { apiKey }.trim()
            TranscriptionProvider.GOOGLE_SPEECH -> googleAiApiKey.ifBlank { googleApiKey }.trim()
            TranscriptionProvider.SHERPA_LOCAL -> ""
        }
    }
}

/**
 * Moves settings saved with retired/replaced presets (`gpt-4o-mini`, `gemini-2.5-flash`,
 * `gemini-3.8-flash`, `gemini-3.1-flash-lite`) to their current replacements; everything else,
 * including API keys, is kept as is.
 */
fun AiConfig.withMigratedModel(): AiConfig = when {
    provider == "OPENAI" && model == "gpt-4o-mini" ->
        copy(model = AiPresets.OPENAI_GPT6_LUNA.model)
    provider == "GOOGLE" && model in setOf("gemini-2.5-flash", "gemini-3.8-flash", "gemini-3.1-flash-lite") ->
        copy(model = AiPresets.GOOGLE_GEMINI_4_HYDROGEN.model)
    else -> this
}

/** A named [AiConfig] shown in the presets dropdown. */
data class AiPreset(val name: String, val config: AiConfig)

/**
 * Preset configurations for popular models.
 */
object AiPresets {
    val OPENAI_GPT6_LUNA = AiConfig(
        provider = "OPENAI",
        model = "gpt-6-luna",
        temperature = 0.7,
        maxTokens = 4000
    )

    val GOOGLE_GEMINI_4_HYDROGEN = AiConfig(
        provider = "GOOGLE",
        model = "gemini-4-hydrogen",
        temperature = 0.7,
        maxTokens = 4000
    )

    val OLLAMA_GEMMA_4_E4B = AiConfig(
        provider = "OLLAMA",
        model = "gemma4-e4b-text",
        baseUrl = "http://localhost:11434",
        temperature = 0.7,
        maxTokens = 4000
    )

    val LOCAL_GEMMA_4_E4B = AiConfig(
        provider = "LOCAL_LLAMATIK",
        model = "gemma-4-E4B-it-qat-UD-Q4_K_XL.gguf",
        baseUrl = "https://huggingface.co/unsloth/gemma-4-E4B-it-qat-GGUF/resolve/main/gemma-4-E4B-it-qat-UD-Q4_K_XL.gguf",
        temperature = 0.7,
        maxTokens = 4000
    )
    
    fun getAllPresets(): List<AiPreset> = listOf(
        AiPreset("OpenAI GPT-6 Luna (recommended)", OPENAI_GPT6_LUNA),

        AiPreset("Google Gemini 4 Hydrogen", GOOGLE_GEMINI_4_HYDROGEN),

        AiPreset("Ollama Gemma 4 E4B (local)", OLLAMA_GEMMA_4_E4B),
        
        AiPreset("Local Gemma 4 E4B QAT (Offline & Free, ~4GB)", LOCAL_GEMMA_4_E4B)
    )
}
