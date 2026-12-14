package com.mpatrick.os.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mpatrick.os.ui.theme.MPatrickColors

/** Visual identity of Patrick AI: a glowing blue-cyan orb with a "P" mark. */
@Composable
fun PatrickAvatar(
    avatarSize: Dp = 96.dp,
    glow: Boolean = true,
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier.size(avatarSize), contentAlignment = Alignment.Center) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val radius = this.size.minDimension / 2f
            val center = Offset(radius, radius)

            if (glow) {
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(MPatrickColors.Cyan.copy(alpha = 0.5f), Color.Transparent),
                        center = center,
                        radius = radius
                    ),
                    radius = radius,
                    center = center
                )
            }

            drawCircle(
                brush = Brush.linearGradient(
                    colors = listOf(MPatrickColors.Blue, MPatrickColors.Cyan),
                    start = Offset.Zero,
                    end = Offset(this.size.width, this.size.height)
                ),
                radius = radius * 0.78f,
                center = center
            )

            drawCircle(
                color = MPatrickColors.Cyan,
                radius = radius * 0.84f,
                center = center,
                style = Stroke(width = radius * 0.06f)
            )
        }

        Text(
            text = "P",
            color = Color.White,
            fontWeight = FontWeight.Bold,
            fontSize = (avatarSize.value * 0.36f).sp
        )
    }
}
