package com.arteva.folkarts

import com.arteva.folkarts.data.AppThemeMode
import com.arteva.folkarts.data.ArtevaFilterPresets
import com.arteva.folkarts.data.ArtevaSettings
import com.arteva.folkarts.data.FontSizeOption
import com.arteva.folkarts.data.WorldLanguages
import com.arteva.folkarts.model.FolkArtCatalog
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class FolkArtCatalogTest {

    @Test
    fun catalogContainsSixteenCuratedFolkArts() {
        assertEquals(16, FolkArtCatalog.items.size)
        val ids = FolkArtCatalog.items.map { it.id }
        assertEquals(ids.size, ids.distinct().size)
    }

    @Test
    fun catalogContainsAllRequiredTraditions() {
        val ids = FolkArtCatalog.items.map { it.id }.toSet()
        val required = setOf(
            "madhubani", "warli", "pattachitra", "kalamkari", "gond",
            "kolam", "therukoothu", "karagattam", "oyilattam", "thappattam",
            "kathakali", "phad", "rogan", "baul"
        )
        assertTrue(ids.containsAll(required))
    }

    @Test
    fun everyFolkArtHasNonEmptyStoryAndDetails() {
        FolkArtCatalog.items.forEach { art ->
            assertTrue("${art.id} missing title", art.title.isNotBlank())
            assertTrue("${art.id} missing region", art.region.isNotBlank())
            assertTrue("${art.id} missing story", art.shortStory.isNotBlank())
            assertTrue("${art.id} missing materials", art.materials.isNotEmpty())
            assertTrue("${art.id} missing motifs", art.famousMotifs.isNotEmpty())
        }
    }

    @Test
    fun categoryFiltersMatchExpectedItems() {
        val allCategories = FolkArtCatalog.categories
        assertEquals(
            listOf("All", "Painting", "Dance", "Music", "Crafts", "Storytelling", "Traditional Performance"),
            allCategories
        )

        val danceArts = FolkArtCatalog.items.filter { it.matchesFilter("Dance") }
        assertTrue(danceArts.any { it.id == "karagattam" })
        assertTrue(danceArts.any { it.id == "oyilattam" })
        assertTrue(danceArts.any { it.id == "kathakali" })

        val tamilNaduArts = FolkArtCatalog.items.filter { it.region == "Tamil Nadu" }
        assertEquals(5, tamilNaduArts.size)
    }

    @Test
    fun filterPresetsReferenceValidCategories() {
        val validCategories = FolkArtCatalog.categories.toSet()
        ArtevaFilterPresets.items.forEach { preset ->
            assertTrue("Invalid preset category: ${preset.category}", preset.category in validCategories)
        }
    }

    @Test
    fun worldLanguagesIncludeEnglishTamilHindiAndRtlFlags() {
        val all = WorldLanguages.all
        assertTrue("Expected many world languages, got ${all.size}", all.size > 50)
        assertEquals("en", WorldLanguages.findByCode("en").code)
        assertEquals("ta", WorldLanguages.findByCode("ta").code)
        assertEquals("hi", WorldLanguages.findByCode("hi").code)
        assertTrue(WorldLanguages.findByCode("ar").isRtl)
        assertFalse(WorldLanguages.findByCode("en").isRtl)
    }

    @Test
    fun defaultSettingsAreValid() {
        val settings = ArtevaSettings()
        assertEquals(AppThemeMode.SYSTEM, settings.themeMode)
        assertEquals(FontSizeOption.MEDIUM, settings.fontSize)
        assertEquals(1.0f, settings.fontSize.scale, 0.001f)
        assertTrue(settings.notificationsEnabled)
        assertEquals("en", settings.languageCode)
    }
}
