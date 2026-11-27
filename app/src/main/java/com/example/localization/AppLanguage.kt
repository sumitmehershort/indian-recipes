package com.example.localization

/**
 * Supported application languages.
 * Add new languages here and provide corresponding entries in [AppStrings] and [LocalizedText].
 */
enum class AppLanguage(
    val code: String,
    val nativeName: String,
    val englishName: String,
    val shortLabel: String
) {
    ENGLISH(
        code = "en",
        nativeName = "English",
        englishName = "English",
        shortLabel = "EN"
    ),
    HINDI(
        code = "hi",
        nativeName = "हिन्दी",
        englishName = "Hindi",
        shortLabel = "हिं"
    );

    companion object {
        fun fromCode(code: String?): AppLanguage =
            entries.firstOrNull { it.code == code } ?: ENGLISH
    }
}
