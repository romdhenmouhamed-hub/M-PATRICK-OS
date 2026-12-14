package com.mpatrick.os.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

object MPatrickColors {
    val Background = Color(0xFF050B18)
    val Surface = Color(0xFF0B1528)
    val SurfaceVariant = Color(0xFF122040)
    val Blue = Color(0xFF1E88FF)
    val Cyan = Color(0xFF00E5FF)
    val OnBackground = Color(0xFFE6F7FF)
    val Muted = Color(0xFF7FA6C9)
    val Outline = Color(0xFF1E3A5F)
    val Error = Color(0xFFFF5C7A)
}

private val MPatrickDarkScheme = darkColorScheme(
    primary = MPatrickColors.Cyan,
    onPrimary = MPatrickColors.Background,
    primaryContainer = MPatrickColors.SurfaceVariant,
    onPrimaryContainer = MPatrickColors.OnBackground,
    secondary = MPatrickColors.Blue,
    onSecondary = Color.White,
    secondaryContainer = MPatrickColors.SurfaceVariant,
    onSecondaryContainer = MPatrickColors.OnBackground,
    background = MPatrickColors.Background,
    onBackground = MPatrickColors.OnBackground,
    surface = MPatrickColors.Surface,
    onSurface = MPatrickColors.OnBackground,
    surfaceVariant = MPatrickColors.SurfaceVariant,
    onSurfaceVariant = MPatrickColors.Muted,
    outline = MPatrickColors.Outline,
    error = MPatrickColors.Error,
    onError = Color.White
)

@Composable
fun MPatrickTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = MPatrickDarkScheme, content = content)
}
