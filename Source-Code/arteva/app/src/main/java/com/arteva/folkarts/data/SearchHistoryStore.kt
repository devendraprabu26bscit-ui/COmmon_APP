package com.arteva.folkarts.data

import android.content.Context

data class FilterPreset(
    val label: String,
    val query: String,
    val category: String
)

object ArtevaFilterPresets {
    val items = listOf(
        FilterPreset("Tamil Nadu Heritage", "Tamil Nadu", "All"),
        FilterPreset("Storytelling Scrolls", "Scroll", "Storytelling"),
        FilterPreset("Dance & Music", "", "Dance"),
        FilterPreset("Handcrafted Textiles & Crafts", "", "Crafts")
    )
}

/**
 * Persists recent search queries locally using SharedPreferences (most recent first, max 8 items).
 */
class SearchHistoryStore(context: Context) {
    private val prefs = context.applicationContext.getSharedPreferences(
        PREFS_NAME,
        Context.MODE_PRIVATE
    )

    fun load(): List<String> {
        val raw = prefs.getString(KEY_HISTORY, "") ?: ""
        if (raw.isBlank()) return emptyList()
        return raw.split(DELIMITER).map { it.trim() }.filter { it.isNotEmpty() }
    }

    fun record(query: String): List<String> {
        val cleaned = query.trim()
        if (cleaned.length < 2) return load()
        val updated = buildList {
            add(cleaned)
            load().filterNot { it.equals(cleaned, ignoreCase = true) }.forEach { add(it) }
        }.take(MAX_ITEMS)
        prefs.edit().putString(KEY_HISTORY, updated.joinToString(DELIMITER)).apply()
        return updated
    }

    fun clear(): List<String> {
        prefs.edit().remove(KEY_HISTORY).apply()
        return emptyList()
    }

    companion object {
        private const val PREFS_NAME = "arteva_search_history"
        private const val KEY_HISTORY = "recent_queries"
        private const val DELIMITER = "||"
        private const val MAX_ITEMS = 8
    }
}
