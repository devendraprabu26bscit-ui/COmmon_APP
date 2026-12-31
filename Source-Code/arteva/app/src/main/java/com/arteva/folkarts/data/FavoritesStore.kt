package com.arteva.folkarts.data

import android.content.Context

/**
 * Offline-first local storage for favourite folk arts and learning progress using SharedPreferences.
 */
class FavoritesStore(context: Context) {
    private val prefs = context.applicationContext.getSharedPreferences(
        PREFS_NAME,
        Context.MODE_PRIVATE
    )

    fun load(): Set<String> {
        if (!prefs.getBoolean(KEY_INITIALIZED, false)) {
            save(DEFAULT_FAVORITES)
            return DEFAULT_FAVORITES
        }
        return prefs.getStringSet(KEY_FAVORITE_IDS, emptySet())?.toSet() ?: emptySet()
    }

    fun save(ids: Set<String>) {
        prefs.edit()
            .putBoolean(KEY_INITIALIZED, true)
            .putStringSet(KEY_FAVORITE_IDS, ids.toSet())
            .apply()
    }

    fun toggle(id: String): Set<String> {
        val current = load().toMutableSet()
        if (!current.add(id)) {
            current.remove(id)
        }
        save(current)
        return current.toSet()
    }

    fun clear(): Set<String> {
        save(emptySet())
        return emptySet()
    }

    fun loadExplored(): Set<String> {
        return prefs.getStringSet(KEY_EXPLORED_IDS, emptySet())?.toSet() ?: emptySet()
    }

    fun markExplored(id: String): Set<String> {
        val current = loadExplored().toMutableSet()
        current.add(id)
        prefs.edit()
            .putStringSet(KEY_EXPLORED_IDS, current)
            .apply()
        return current.toSet()
    }

    fun loadBestQuizScore(): Int {
        return prefs.getInt(KEY_BEST_QUIZ_SCORE, -1)
    }

    fun recordQuizScore(score: Int): Int {
        val previous = loadBestQuizScore()
        val best = maxOf(previous, score)
        prefs.edit()
            .putInt(KEY_BEST_QUIZ_SCORE, best)
            .apply()
        return best
    }

    fun clearAllData() {
        prefs.edit()
            .putBoolean(KEY_INITIALIZED, true)
            .putStringSet(KEY_FAVORITE_IDS, emptySet())
            .putStringSet(KEY_EXPLORED_IDS, emptySet())
            .putInt(KEY_BEST_QUIZ_SCORE, -1)
            .apply()
    }

    companion object {
        private const val PREFS_NAME = "arteva_preferences"
        private const val KEY_FAVORITE_IDS = "favorite_folk_art_ids"
        private const val KEY_INITIALIZED = "favorites_initialized"
        private const val KEY_EXPLORED_IDS = "explored_folk_art_ids"
        private const val KEY_BEST_QUIZ_SCORE = "best_quiz_score"
        private val DEFAULT_FAVORITES = setOf("warli", "kalamkari")
    }
}
