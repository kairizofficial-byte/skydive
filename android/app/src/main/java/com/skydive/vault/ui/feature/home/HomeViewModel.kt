package com.skydive.vault.ui.feature.home

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlin.random.Random

enum class AiMode(val id: String, val displayName: String) {
    FREE_KEY("free", "Free Key"),
    LINK_PC("link", "Link PC"),
    OFFLINE("offline", "On-Device");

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
            AiMode.FREE_KEY -> 0xFF38BDF8.toInt()
            AiMode.LINK_PC -> 0xFF10B981.toInt()
            AiMode.OFFLINE -> 0xFF64748B.toInt()
        }
}

class HomeViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState = _uiState.asStateFlow()

    fun cycleState() {
        val currentState = _uiState.value.listeningState
        val nextState = when (currentState) {
            ListeningState.Idle -> ListeningState.Listening
            ListeningState.Listening -> ListeningState.Thinking
            ListeningState.Thinking -> ListeningState.Acting
            ListeningState.Acting -> {
                simulateAction()
                ListeningState.Idle
            }
        }
        _uiState.value = _uiState.value.copy(listeningState = nextState)
        updateTranscript(nextState)
    }

    private fun updateTranscript(state: ListeningState) {
        when (state) {
            ListeningState.Idle -> {
                _uiState.value = _uiState.value.copy(transcript = "")
            }
            ListeningState.Listening -> {
                viewModelScope.launch {
                    val words = listOf("Hey", "SkyDive,", "what's", "the", "weather?")
                    var transcript = ""
                    words.forEach { word ->
                        transcript += "$word "
                        _uiState.value = _uiState.value.copy(transcript = transcript.trim())
                        delay(150L)
                    }
                }
            }
            ListeningState.Thinking -> {
                viewModelScope.launch {
                    val thinkingPhrases = listOf(
                        "Processing...",
                        "Analyzing request...",
                        "Searching knowledge base...",
                        "Generating response..."
                    )
                    val phrase = thinkingPhrases[Random.nextInt(thinkingPhrases.size)]
                    _uiState.value = _uiState.value.copy(transcript = phrase)
                    delay(500L)
                }
            }
            ListeningState.Acting -> {
                viewModelScope.launch {
                    val actions = listOf(
                        "Action: Fetching information",
                        "Action: Creating response",
                        "Action: Processing completed"
                    )
                    val action = actions[Random.nextInt(actions.size)]
                    _uiState.value = _uiState.value.copy(transcript = action)
                    delay(800L)
                }
            }
        }
    }

    private fun simulateAction() {
        viewModelScope.launch {
            delay(300L)
            _uiState.value = _uiState.value.copy(transcript = "Done!")
            delay(500L)
            _uiState.value = _uiState.value.copy(listeningState = ListeningState.Idle, transcript = "")
        }
    }

    fun cycleMode() {
        val next = when (_uiState.value.mode) {
            AiMode.FREE_KEY -> AiMode.LINK_PC
            AiMode.LINK_PC -> AiMode.OFFLINE
            AiMode.OFFLINE -> AiMode.FREE_KEY
        }
        setMode(next)
    }

    fun setMode(mode: AiMode) {
        _uiState.value = _uiState.value.copy(mode = mode)
    }

    fun toggleOverlay(enabled: Boolean) {
        _uiState.value = _uiState.value.copy(isOverlayEnabled = enabled)
    }
}