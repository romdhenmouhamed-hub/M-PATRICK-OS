package com.mpatrick.os.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.mpatrick.os.data.AppSettings
import com.mpatrick.os.data.SettingsStore
import com.mpatrick.os.domain.ChatMessage
import com.mpatrick.os.domain.LocalPatrickEngine
import com.mpatrick.os.domain.PatrickEngine
import com.mpatrick.os.domain.Sender
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class AssistantUiState(
    val messages: List<ChatMessage> = emptyList(),
    val isThinking: Boolean = false,
    val settings: AppSettings = AppSettings()
)

/** Holds the session chat history. Survives configuration changes such as rotation. */
class AssistantViewModel(application: Application) : AndroidViewModel(application) {

    private val settingsStore = SettingsStore(application)
    private val engine: PatrickEngine = LocalPatrickEngine()
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)

    private val _uiState = MutableStateFlow(AssistantUiState(settings = settingsStore.load()))
    val uiState: StateFlow<AssistantUiState> = _uiState.asStateFlow()

    private var nextId = 0L
    private var replyJob: Job? = null

    fun sendMessage(raw: String) {
        val text = raw.trim()
        val current = _uiState.value
        if (text.isEmpty() || current.isThinking) return

        val language = current.settings.language
        _uiState.update {
            it.copy(
                messages = it.messages + ChatMessage(id = nextId++, text = text, sender = Sender.USER),
                isThinking = true
            )
        }

        replyJob = scope.launch {
            val reply = engine.respond(text, language)
            _uiState.update {
                it.copy(
                    messages = it.messages + ChatMessage(id = nextId++, text = reply, sender = Sender.PATRICK),
                    isThinking = false
                )
            }
        }
    }

    fun clearChat() {
        replyJob?.cancel()
        _uiState.update { it.copy(messages = emptyList(), isThinking = false) }
    }

    fun updateSettings(settings: AppSettings) {
        settingsStore.save(settings)
        _uiState.update { it.copy(settings = settings) }
    }

    override fun onCleared() {
        scope.cancel()
        super.onCleared()
    }
}
