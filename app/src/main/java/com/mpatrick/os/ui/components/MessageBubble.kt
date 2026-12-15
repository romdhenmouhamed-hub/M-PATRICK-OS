package com.mpatrick.os.ui.components
import androidx.compose.foundation.layout.Box

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.mpatrick.os.domain.ChatMessage
import com.mpatrick.os.domain.Sender
import com.mpatrick.os.ui.theme.MPatrickColors
import com.mpatrick.os.ui.i18n.tr

@Composable
fun MessageBubble(message: ChatMessage, showTimestamp: Boolean, glow: Boolean) {
    val isUser = message.sender == Sender.USER
    val alignment = if (isUser) Alignment.Start else Alignment.End
    val shape = if (isUser) {
        RoundedCornerShape(topStart = 18.dp, topEnd = 18.dp, bottomStart = 18.dp, bottomEnd = 4.dp)
    } else {
        RoundedCornerShape(topStart = 18.dp, topEnd = 18.dp, bottomStart = 4.dp, bottomEnd = 18.dp)
    }
    val brush = if (isUser) {
        Brush.linearGradient(listOf(MPatrickColors.Blue, Color(0xFF0A4A9E)))
    } else {
        Brush.linearGradient(listOf(MPatrickColors.SurfaceVariant, MPatrickColors.Surface))
    }

    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
        horizontalArrangement = if (isUser) Arrangement.Start else Arrangement.End
    ) {
        Column(horizontalAlignment = alignment) {
            if (!isUser) {
                Text(
                    text = "Patrick AI",
                    style = MaterialTheme.typography.labelMedium,
                    color = MPatrickColors.Cyan,
                    modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
                )
            }
            Box(
                modifier = Modifier
                    .widthIn(max = 300.dp)
                    .clip(shape)
                    .background(brush)
                    .padding(horizontal = 14.dp, vertical = 10.dp)
            ) {
                Text(
                    text = message.text,
                    color = MPatrickColors.OnBackground,
                    style = MaterialTheme.typography.bodyLarge,
                    textAlign = TextAlign.Start
                )
            }
            if (showTimestamp) {
                Text(
                    text = formatTime(message.timeMillis),
                    style = MaterialTheme.typography.labelSmall,
                    color = MPatrickColors.Muted,
                    modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
                )
            }
        }
    }
}

private fun formatTime(millis: Long): String =
    java.time.Instant.ofEpochMilli(millis)
        .atZone(java.time.ZoneId.systemDefault())
        .toLocalTime()
        .format(java.time.format.DateTimeFormatter.ofPattern("HH:mm"))
