package com.mpatrick.os.data

import android.content.Context
import com.mpatrick.os.domain.AppLanguage

data class AppSettings(
    val language: AppLanguage = AppLanguage.ARABIC,
    val showTimestamps: Boolean = true,
    val glowEffects: Boolean = true
)

/** Persists user settings locally with SharedPreferences (no extra dependency). */
class SettingsStore(context: Context) {

    private val prefs = context.applicationContext
        .getSharedPreferences("mpatrick_settings", Context.MODE_PRIVATE)

    fun load(): AppSettings = AppSettings(
        language = AppLanguage.fromCode(prefs.getString(KEY_LANGUAGE, null)),
        showTimestamps = prefs.getBoolean(KEY_TIMESTAMPS, true),
        glowEffects = prefs.getBoolean(KEY_GLOW, true)
    )

    fun save(settings: AppSettings) {
        prefs.edit()
            .putString(KEY_LANGUAGE, settings.language.code)
            .putBoolean(KEY_TIMESTAMPS, settings.showTimestamps)
            .putBoolean(KEY_GLOW, settings.glowEffects)
            .apply()
    }

    private companion object {
        const val KEY_LANGUAGE = "language"
        const val KEY_TIMESTAMPS = "show_timestamps"
        const val KEY_GLOW = "glow_effects"
    }
}
