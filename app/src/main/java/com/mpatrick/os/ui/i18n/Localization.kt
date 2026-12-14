package com.mpatrick.os.ui.i18n

import androidx.compose.runtime.Composable
import androidx.compose.runtime.compositionLocalOf
import com.mpatrick.os.domain.AppLanguage

val LocalAppLanguage = compositionLocalOf { AppLanguage.ARABIC }

/** Picks the Arabic or English string according to the in-app language setting. */
@Composable
fun tr(arabic: String, english: String): String =
    if (LocalAppLanguage.current == AppLanguage.ARABIC) arabic else english
