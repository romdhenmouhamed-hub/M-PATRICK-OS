package com.mpatrick.os.domain

enum class Sender { USER, PATRICK }

enum class AppLanguage(val code: String, val isRtl: Boolean) {
    ARABIC("ar", true),
    ENGLISH("en", false);

    companion object {
        fun fromCode(code: String?): AppLanguage =
            values().firstOrNull { it.code == code } ?: ARABIC
    }
}

data class ChatMessage(
    val id: Long,
    val text: String,
    val sender: Sender,
    val timeMillis: Long = System.currentTimeMillis()
)
