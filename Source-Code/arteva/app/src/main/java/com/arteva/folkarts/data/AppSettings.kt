package com.arteva.folkarts.data

import android.content.Context
import java.util.Locale

enum class AppThemeMode(val label: String) {
    LIGHT("Light"),
    DARK("Dark"),
    SYSTEM("System")
}

enum class FontSizeOption(val label: String, val scale: Float) {
    SMALL("Small", 0.90f),
    MEDIUM("Medium", 1.00f),
    LARGE("Large", 1.14f)
}

data class LanguageOption(
    val code: String,
    val englishName: String,
    val nativeName: String,
    val isRtl: Boolean = false
)

object WorldLanguages {
    private val rtlCodes = setOf("ar", "he", "iw", "fa", "ur", "ps", "sd", "yi", "dv", "ku", "ug")

    val all: List<LanguageOption> by lazy {
        val seen = LinkedHashMap<String, LanguageOption>()

        // Always keep English, Tamil, and Hindi pinned at the top for quick discovery
        val featuredCodes = listOf("en", "ta", "hi", "es", "fr", "ar", "zh", "ja", "de", "pt", "ru", "ko")
        featuredCodes.forEach { code ->
            val locale = Locale.forLanguageTag(code)
            val english = locale.getDisplayLanguage(Locale.ENGLISH).ifBlank { code }
            val native = locale.getDisplayLanguage(locale).ifBlank { english }
                .replaceFirstChar { it.titlecase(locale) }
            seen[code] = LanguageOption(
                code = code,
                englishName = english.replaceFirstChar { it.titlecase(Locale.ENGLISH) },
                nativeName = native,
                isRtl = code in rtlCodes
            )
        }

        // Populate every language supported by the JVM/Android ICU locale database
        Locale.getAvailableLocales()
            .asSequence()
            .map { it.language }
            .filter { it.isNotBlank() && it.length in 2..3 }
            .distinct()
            .sortedBy { code ->
                Locale.forLanguageTag(code).getDisplayLanguage(Locale.ENGLISH).lowercase(Locale.ENGLISH)
            }
            .forEach { code ->
                if (!seen.containsKey(code)) {
                    val locale = Locale.forLanguageTag(code)
                    val english = locale.getDisplayLanguage(Locale.ENGLISH)
                    if (english.isNotBlank()) {
                        val native = locale.getDisplayLanguage(locale).ifBlank { english }
                            .replaceFirstChar { it.titlecase(locale) }
                        seen[code] = LanguageOption(
                            code = code,
                            englishName = english.replaceFirstChar { it.titlecase(Locale.ENGLISH) },
                            nativeName = native,
                            isRtl = code in rtlCodes
                        )
                    }
                }
            }

        seen.values.toList()
    }

    val featured: List<LanguageOption> by lazy {
        all.take(6)
    }

    fun findByCode(code: String): LanguageOption {
        return all.firstOrNull { it.code.equals(code, ignoreCase = true) }
            ?: LanguageOption(code = "en", englishName = "English", nativeName = "English")
    }
}

data class ArtevaSettings(
    val themeMode: AppThemeMode = AppThemeMode.SYSTEM,
    val fontSize: FontSizeOption = FontSizeOption.MEDIUM,
    val notificationsEnabled: Boolean = true,
    val languageCode: String = "en"
) {
    val language: LanguageOption
        get() = WorldLanguages.findByCode(languageCode)
}

class SettingsStore(context: Context) {
    private val prefs = context.applicationContext.getSharedPreferences(
        PREFS_NAME,
        Context.MODE_PRIVATE
    )

    fun load(): ArtevaSettings {
        val themeName = prefs.getString(KEY_THEME, AppThemeMode.SYSTEM.name)
        val fontName = prefs.getString(KEY_FONT_SIZE, FontSizeOption.MEDIUM.name)
        val langCode = prefs.getString(KEY_LANGUAGE_CODE, "en") ?: "en"
        val notifications = prefs.getBoolean(KEY_NOTIFICATIONS, true)

        return ArtevaSettings(
            themeMode = AppThemeMode.entries.firstOrNull { it.name == themeName } ?: AppThemeMode.SYSTEM,
            fontSize = FontSizeOption.entries.firstOrNull { it.name == fontName } ?: FontSizeOption.MEDIUM,
            notificationsEnabled = notifications,
            languageCode = langCode
        )
    }

    fun save(settings: ArtevaSettings) {
        prefs.edit()
            .putString(KEY_THEME, settings.themeMode.name)
            .putString(KEY_FONT_SIZE, settings.fontSize.name)
            .putBoolean(KEY_NOTIFICATIONS, settings.notificationsEnabled)
            .putString(KEY_LANGUAGE_CODE, settings.languageCode)
            .apply()
    }

    companion object {
        private const val PREFS_NAME = "arteva_settings"
        private const val KEY_THEME = "theme_mode"
        private const val KEY_FONT_SIZE = "font_size"
        private const val KEY_NOTIFICATIONS = "notifications_enabled"
        private const val KEY_LANGUAGE_CODE = "app_language_code"
    }
}
