package com.example.localization

/**
 * Holds translations for a piece of recipe or domain content across supported languages.
 * Falls back gracefully to English if a translation for a newly added language is missing.
 */
data class LocalizedText(
    val translations: Map<AppLanguage, String>
) {
    fun get(language: AppLanguage): String =
        translations[language]
            ?: translations[AppLanguage.ENGLISH]
            ?: translations.values.firstOrNull().orEmpty()

    fun matchesQuery(query: String): Boolean {
        if (query.isBlank()) return true
        return translations.values.any { it.contains(query, ignoreCase = true) }
    }
}

fun localized(en: String, hi: String): LocalizedText =
    LocalizedText(
        mapOf(
            AppLanguage.ENGLISH to en,
            AppLanguage.HINDI to hi
        )
    )
