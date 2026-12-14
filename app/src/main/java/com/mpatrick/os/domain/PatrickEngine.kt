package com.mpatrick.os.domain

import java.time.LocalTime
import java.time.format.DateTimeFormatter
import kotlinx.coroutines.delay

/** Abstraction for the Patrick AI brain. Swap in a remote engine later without touching the UI. */
interface PatrickEngine {
    suspend fun respond(input: String, language: AppLanguage): String
}

/** Offline rule-based core used in version 1. No network, no API keys. */
class LocalPatrickEngine : PatrickEngine {

    override suspend fun respond(input: String, language: AppLanguage): String {
        delay(450)
        val ar = language == AppLanguage.ARABIC
        val text = input.trim().lowercase()
        val words = text.split(Regex("[^\\p{L}\\p{N}]+")).filter { it.isNotEmpty() }.toSet()

        fun has(vararg keys: String): Boolean = keys.any { key ->
            if (key.contains(' ')) text.contains(key) else key in words
        }

        return when {
            text.isEmpty() ->
                if (ar) "اكتب رسالة للبدء." else "Type a message to begin."

            has("مرحبا", "مرحبًا", "اهلا", "أهلا", "السلام", "hello", "hi", "hey") ->
                if (ar) "مرحباً بك. أنا Patrick AI، المساعد الذكي لنظام M-PATRICK OS. كيف أساعدك اليوم؟"
                else "Welcome. I am Patrick AI, the intelligent assistant of M-PATRICK OS. How can I help you today?"

            has("من أنت", "من انت", "عرّف نفسك", "who are you", "your name", "what are you") ->
                if (ar) "أنا Patrick AI، مساعد M-PATRICK OS. أعمل حالياً في الوضع المحلي، وسيتم ربط محرك ذكاء متقدم لاحقاً."
                else "I am Patrick AI, the assistant of M-PATRICK OS. I currently run in local mode; an advanced engine will be connected later."

            has("الوقت", "الساعة", "time") -> {
                val now = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm"))
                if (ar) "الوقت الآن هو $now." else "The current time is $now."
            }

            has("شكرا", "شكرًا", "شكراً", "thanks", "thank") ->
                if (ar) "على الرحب والسعة. أنا في خدمتك دائماً."
                else "You're welcome. I am always at your service."

            has("مساعدة", "تستطيع", "قدرات", "help", "capabilities") ->
                if (ar) "أستطيع الرد على الأسئلة البسيطة، وإخبارك بالوقت، والتحدث معك بالعربية أو الإنجليزية. يمكنك تغيير اللغة من الإعدادات."
                else "I can answer simple questions, tell you the time, and chat with you in Arabic or English. You can change the language in Settings."

            else ->
                if (ar) "استلمت رسالتك: \"$input\". هذه النسخة الأولى من النواة المحلية لـ Patrick AI، وقدراتها محدودة حالياً."
                else "I received your message: \"$input\". This is the first version of the local Patrick AI core, and its abilities are currently limited."
        }
    }
}
