package com.mpatrick.os.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.mpatrick.os.ui.AssistantUiState
import com.mpatrick.os.ui.components.ChatInputBar
import com.mpatrick.os.ui.components.MessageBubble
import com.mpatrick.os.ui.components.PatrickAvatar
import com.mpatrick.os.ui.i18n.tr
import com.mpatrick.os.ui.theme.MPatrickColors

@Composable
fun AssistantScreen(
    state: AssistantUiState,
    onSend: (String) -> Unit
) {
    var input by rememberSaveable { mutableStateOf("") }
    val listState = rememberLazyListState()
    val itemCount = state.messages.size + if (state.isThinking) 1 else 0

    LaunchedEffect(itemCount) {
        if (itemCount > 0) listState.animateScrollToItem(itemCount - 1)
    }

    Column(modifier = Modifier.fillMaxSize().imePadding()) {
        LazyColumn(
            state = listState,
            modifier = Modifier.weight(1f).fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp)
        ) {
            if (state.messages.isEmpty() && !state.isThinking) {
                item { WelcomeSection(glow = state.settings.glowEffects) }
            }
            items(state.messages, key = { it.id }) { message ->
                MessageBubble(
                    message = message,
                    showTimestamp = state.settings.showTimestamps,
                    glow = state.settings.glowEffects
                )
            }
            if (state.isThinking) {
                item {
                    Text(
                        text = tr("Patrick AI يفكر...", "Patrick AI is thinking..."),
                        color = MPatrickColors.Cyan,
                        style = MaterialTheme.typography.labelLarge,
                        modifier = Modifier.padding(vertical = 8.dp)
                    )
                }
            }
        }

        ChatInputBar(
            value = input,
            onValueChange = { input = it },
            enabled = !state.isThinking,
            onSend = {
                onSend(input)
                input = ""
            }
        )
    }
}

@Composable
private fun WelcomeSection(glow: Boolean) {
    Column(
        modifier = Modifier.fillMaxWidth().padding(top = 40.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        PatrickAvatar(avatarSize = 120.dp, glow = glow)
        Spacer(Modifier.height(16.dp))
        Text(
            text = "Patrick AI",
            style = MaterialTheme.typography.headlineMedium,
            color = MPatrickColors.Cyan
        )
        Spacer(Modifier.height(8.dp))
        Text(
            text = tr(
                "مرحباً بك في M-PATRICK OS. ابدأ محادثتك مع Patrick AI.",
                "Welcome to M-PATRICK OS. Start a conversation with Patrick AI."
            ),
            style = MaterialTheme.typography.bodyLarge,
            color = MPatrickColors.Muted,
            textAlign = TextAlign.Center
        )
    }
}
