package com.skydive.vault.ui.feature.home

enum class AiMode(val id: String, val displayName: String, val iconRes: Int = 0) {
    FREE_KEY("free", "Free Key", iconRes = 0),
    LINK_PC("link", "Link PC", iconRes = 0),
    OFFLINE("offline", "On-Device", iconRes = 0);

    companion object {
        fun fromId(id: String): AiMode = when (id) {
            "free" -> FREE_KEY
            "link" -> LINK_PC
            "offline" -> OFFLINE
            else -> FREE_KEY
        }
    }
}

enum class ListeningState {
    Idle, Listening, Thinking, Acting
}

data class HomeUiState(
    val mode: AiMode = AiMode.FREE_KEY,
    val listeningState: ListeningState = ListeningState.Idle,
    val isOverlayEnabled: Boolean = false,
    val transcript: String = "",
    val currentApiKey: String? = null
) {
    val modeColor: Int
        get() = when (mode) {
            AiMode.FREE_KEY -> 0xFF6200EE.toInt()
            AiMode.LINK_PC -> 0xFF03DAC6.toInt()
            AiMode.OFFLINE -> 0xFFFF9800.toInt()
        }
}

data class ApiKeyData(
    val id: String,
    val provider: String,
    val name: String,
    val isDefault: Boolean = false,
    val isValid: Boolean = false
) {
    companion object {
        val mockKeys = listOf(
            ApiKeyData("1", "OpenRouter", "DeepSeek V4.1 Flash", isDefault = true, isValid = true),
            ApiKeyData("2", "Vertex AI", "Gemini 3.5 Flash", isValid = true),
            ApiKeyData("3", "Azure", "GPT-6.1 Terra", isValid = false),
            ApiKeyData("4", "Anthropic", "Claude Opus 5.5", isValid = true)
        )
    }
}

data class Routine(
    val id: String,
    val name: String,
    val description: String
) {
    companion object {
        val mockRoutines = listOf(
            Routine("alarm", "Alarm", "Set alarm"),
            Routine("timer", "Timer", "Start timer"),
            Routine("lamp", "Lamp", "Toggle lights"),
            Routine("volume", "Volume", "Adjust volume"),
            Routine("battery", "Battery", "Show battery info")
        )
    }
}