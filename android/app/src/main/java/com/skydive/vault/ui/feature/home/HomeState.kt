package com.skydive.vault.ui.feature.home

enum class AiMode(val id: String, val displayName: String, val iconRes: Int) {
    FREE_KEY("free", "Free Key", R.drawable.ic_free_key),
    LINK_PC("link", "Link PC", R.drawable.ic_link_pc),
    OFFLINE("offline", "On-Device", R.drawable.ic_offline);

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
    val iconRes: Int,
    val description: String
) {
    companion object {
        val mockRoutines = listOf(
            Routine("alarm", "Alarm", R.drawable.ic_alarm, "Set alarm"),
            Routine("timer", "Timer", R.drawable.ic_timer, "Start timer"),
            Routine("lamp", "Lamp", R.drawable.ic_lamp, "Toggle lights"),
            Routine("volume", "Volume", R.drawable.ic_volume, "Adjust volume"),
            Routine("battery", "Battery", R.drawable.ic_battery, "Show battery info")
        )
    }
}