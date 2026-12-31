package com.arteva.folkarts.ui

import android.content.Intent
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.AccessibilityNew
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Brush
import androidx.compose.material.icons.filled.Checkroom
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Forest
import androidx.compose.material.icons.filled.Handyman
import androidx.compose.material.icons.filled.Hardware
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.TheaterComedy
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.annotation.StringRes
import com.arteva.folkarts.R
import com.arteva.folkarts.data.ArtevaSettings
import com.arteva.folkarts.data.FavoritesStore
import com.arteva.folkarts.model.FolkArt
import com.arteva.folkarts.model.FolkArtCatalog
import com.arteva.folkarts.ui.theme.ArtevaSpacing
import com.arteva.folkarts.ui.theme.ArtevaThemeTokens
import com.arteva.folkarts.ui.theme.ResponsiveContainer
import com.arteva.folkarts.ui.theme.appString

private enum class ArtevaTab(
    @StringRes val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
) {
    HOME(R.string.nav_home, Icons.Filled.Home, Icons.Outlined.Home),
    EXPLORE(R.string.nav_explore, Icons.Filled.Explore, Icons.Outlined.Explore),
    SAVED(R.string.nav_saved, Icons.Filled.Bookmark, Icons.Outlined.BookmarkBorder),
    PROFILE(R.string.nav_profile, Icons.Filled.Person, Icons.Outlined.Person)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ArtevaApp(
    settings: ArtevaSettings = ArtevaSettings(),
    onUpdateSettings: (ArtevaSettings) -> Unit = {}
) {
    val context = LocalContext.current
    val favoritesStore = remember(context) { FavoritesStore(context) }
    val extended = ArtevaThemeTokens.extendedColors
    var selectedTab by rememberSaveable { mutableStateOf(ArtevaTab.HOME) }
    var selectedCategory by rememberSaveable { mutableStateOf("All") }
    var searchQuery by rememberSaveable { mutableStateOf("") }
    var savedIds by remember { mutableStateOf(favoritesStore.load()) }
    var exploredIds by remember { mutableStateOf(favoritesStore.loadExplored()) }
    var bestQuizScore by remember { mutableStateOf(favoritesStore.loadBestQuizScore()) }
    var activeArt by remember { mutableStateOf<FolkArt?>(null) }
    var showLearn by rememberSaveable { mutableStateOf(false) }
    var showQuiz by rememberSaveable { mutableStateOf(false) }

    val toggleSave: (String) -> Unit = { id ->
        savedIds = favoritesStore.toggle(id)
    }
    val clearSaved: () -> Unit = {
        savedIds = favoritesStore.clear()
    }
    val clearAllData: () -> Unit = {
        favoritesStore.clearAllData()
        savedIds = emptySet()
        exploredIds = emptySet()
        bestQuizScore = -1
    }
    val openArt: (FolkArt) -> Unit = { art ->
        activeArt = art
        exploredIds = favoritesStore.markExplored(art.id)
    }

    if (showLearn) {
        ArtevaLearnScreen(onBack = { showLearn = false })
        return
    }

    if (showQuiz) {
        ArtevaQuizScreen(
            onBack = { showQuiz = false },
            onQuizComplete = { quizScore, _ ->
                bestQuizScore = favoritesStore.recordQuizScore(quizScore)
            }
        )
        return
    }

    BackHandler(enabled = selectedTab != ArtevaTab.HOME) {
        selectedTab = ArtevaTab.HOME
    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                ),
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(MaterialTheme.shapes.small)
                                .background(
                                    Brush.linearGradient(
                                        listOf(
                                            MaterialTheme.colorScheme.primary,
                                            extended.gold
                                        )
                                    )
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Palette,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onPrimary,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = appString(R.string.app_name),
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                            Text(
                                text = appString(R.string.app_subtitle).uppercase(),
                                style = MaterialTheme.typography.labelSmall,
                                color = extended.gold
                            )
                        }
                    }
                }
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.surface,
                tonalElevation = 2.dp
            ) {
                ArtevaTab.entries.forEach { tab ->
                    val isSelected = selectedTab == tab
                    val tabLabel = appString(tab.labelRes)
                    NavigationBarItem(
                        selected = isSelected,
                        onClick = { selectedTab = tab },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = MaterialTheme.colorScheme.primary,
                            selectedTextColor = MaterialTheme.colorScheme.primary,
                            indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                            unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                        ),
                        icon = {
                            if (tab == ArtevaTab.SAVED && savedIds.isNotEmpty()) {
                                BadgedBox(
                                    badge = {
                                        Badge(
                                            containerColor = extended.gold,
                                            contentColor = extended.onGold
                                        ) {
                                            Text("${savedIds.size}")
                                        }
                                    }
                                ) {
                                    Icon(
                                        imageVector = if (isSelected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = tabLabel
                                    )
                                }
                            } else {
                                Icon(
                                    imageVector = if (isSelected) tab.selectedIcon else tab.unselectedIcon,
                                    contentDescription = tabLabel
                                )
                            }
                        },
                        label = {
                            Text(
                                text = tabLabel,
                                style = MaterialTheme.typography.labelMedium
                            )
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        ResponsiveContainer(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            AnimatedContent(
                targetState = selectedTab,
                transitionSpec = {
                    fadeIn(tween(240, easing = FastOutSlowInEasing)) togetherWith
                        fadeOut(tween(180, easing = FastOutSlowInEasing))
                },
                label = "tabTransition",
                modifier = Modifier
                    .fillMaxSize()
                    .animateContentSize(tween(240, easing = FastOutSlowInEasing))
            ) { tab ->
            when (tab) {
                ArtevaTab.HOME -> HomeTabContent(
                    selectedCategory = selectedCategory,
                    onSelectCategory = { selectedCategory = it },
                    searchQuery = searchQuery,
                    onSearchChange = { searchQuery = it },
                    savedIds = savedIds,
                    onToggleSave = toggleSave,
                    onSelectArt = openArt,
                    onOpenLearn = { showLearn = true },
                    onOpenQuiz = { showQuiz = true }
                )

                ArtevaTab.EXPLORE -> ArtevaExploreScreen(
                    searchQuery = searchQuery,
                    onSearchChange = { searchQuery = it },
                    selectedCategory = selectedCategory,
                    onSelectCategory = { selectedCategory = it },
                    savedIds = savedIds,
                    onToggleSave = toggleSave,
                    onSelectArt = openArt
                )

                ArtevaTab.SAVED -> ArtevaSavedScreen(
                    savedIds = savedIds,
                    onToggleSave = toggleSave,
                    onClearAll = clearSaved,
                    onSelectArt = openArt,
                    onExploreClick = { selectedTab = ArtevaTab.EXPLORE }
                )

                ArtevaTab.PROFILE -> ArtevaProfileScreen(
                    savedCount = savedIds.size,
                    exploredCount = exploredIds.size,
                    totalCrafts = FolkArtCatalog.items.size,
                    regionCount = FolkArtCatalog.items.map { it.region }.distinct().size,
                    bestQuizScore = bestQuizScore,
                    settings = settings,
                    onUpdateSettings = onUpdateSettings,
                    onClearAllData = clearAllData,
                    onOpenSaved = { selectedTab = ArtevaTab.SAVED },
                    onOpenLearn = { showLearn = true },
                    onOpenQuiz = { showQuiz = true }
                )
            }
        }
        }
    }

    activeArt?.let { art ->
        AlertDialog(
            onDismissRequest = { activeArt = null },
            containerColor = MaterialTheme.colorScheme.surface,
            title = {
                Text(
                    text = art.title,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
            },
            text = {
                Column(
                    modifier = Modifier.verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Image(
                        painter = painterResource(id = art.imageRes),
                        contentDescription = art.title,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(150.dp)
                            .clip(MaterialTheme.shapes.medium)
                    )
                    Text(
                        text = "${art.region} • ${art.category} • ${art.originEra}".uppercase(),
                        style = MaterialTheme.typography.labelSmall,
                        color = extended.gold
                    )
                    Text(
                        text = art.summary,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    if (art.materials.isNotEmpty()) {
                        DetailSection(
                            label = "Materials",
                            value = art.materials.joinToString(" • ")
                        )
                    }
                    if (art.famousMotifs.isNotEmpty()) {
                        DetailSection(
                            label = "Signature Motifs",
                            value = art.famousMotifs.joinToString(", ")
                        )
                    }
                    if (art.technique.isNotBlank()) {
                        DetailSection(label = "Technique", value = art.technique)
                    }
                    if (art.heritageNote.isNotBlank()) {
                        DetailSection(label = "Cultural Heritage", value = art.heritageNote)
                    }
                    if (art.shortStory.isNotBlank()) {
                        Surface(
                            shape = MaterialTheme.shapes.medium,
                            color = extended.goldContainer,
                            border = BorderStroke(1.dp, extended.gold.copy(alpha = 0.45f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = "STORY & TRADITION",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                if (art.storyTitle.isNotBlank()) {
                                    Text(
                                        text = "“${art.storyTitle}”",
                                        style = MaterialTheme.typography.titleSmall,
                                        color = MaterialTheme.colorScheme.onBackground
                                    )
                                }
                                Text(
                                    text = art.shortStory,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                    TextButton(
                        onClick = {
                            val shareText = buildString {
                                append(art.title)
                                append(" (${art.region} • ${art.category})\n\n")
                                if (art.storyTitle.isNotBlank()) {
                                    append("“${art.storyTitle}”\n")
                                }
                                append(art.shortStory.ifBlank { art.summary })
                                append("\n\n— Discovered on ARTEVA: Folk Arts & Heritage")
                            }
                            val sendIntent = Intent(Intent.ACTION_SEND).apply {
                                putExtra(Intent.EXTRA_SUBJECT, art.title)
                                putExtra(Intent.EXTRA_TEXT, shareText)
                                type = "text/plain"
                            }
                            try {
                                context.startActivity(Intent.createChooser(sendIntent, "Share Folk Art Story"))
                            } catch (_: Exception) {
                                // Ignore gracefully if no share target is available
                            }
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Share,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Share Story",
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            },
            dismissButton = {
                val isSaved = art.id in savedIds
                TextButton(onClick = { toggleSave(art.id) }) {
                    Icon(
                        imageVector = if (isSaved) Icons.Filled.Bookmark else Icons.Filled.BookmarkBorder,
                        contentDescription = null,
                        tint = if (isSaved) extended.gold else MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (isSaved) "Remove" else "Save",
                        color = if (isSaved) extended.gold else MaterialTheme.colorScheme.primary
                    )
                }
            },
            confirmButton = {
                TextButton(onClick = { activeArt = null }) {
                    Text("Close")
                }
            }
        )
    }
}

@Composable
private fun HomeTabContent(
    selectedCategory: String,
    onSelectCategory: (String) -> Unit,
    searchQuery: String,
    onSearchChange: (String) -> Unit,
    savedIds: Set<String>,
    onToggleSave: (String) -> Unit,
    onSelectArt: (FolkArt) -> Unit,
    onOpenLearn: () -> Unit,
    onOpenQuiz: () -> Unit
) {
    val context = LocalContext.current
    val extended = ArtevaThemeTokens.extendedColors
    val featuredArts = remember { FolkArtCatalog.items.take(4) }
    val filteredArts = remember(selectedCategory, searchQuery) {
        val query = searchQuery.trim()
        FolkArtCatalog.items.filter { art ->
            val matchesCategory = art.matchesFilter(selectedCategory)
            val matchesQuery = query.isEmpty() ||
                art.title.contains(query, ignoreCase = true) ||
                art.category.contains(query, ignoreCase = true) ||
                art.filterTags.any { it.contains(query, ignoreCase = true) } ||
                art.region.contains(query, ignoreCase = true) ||
                art.storyTitle.contains(query, ignoreCase = true) ||
                art.famousMotifs.any { it.contains(query, ignoreCase = true) }
            matchesCategory && matchesQuery
        }
    }

    val categoryCards = remember {
        listOf(
            CategoryCardData("Painting", Icons.Filled.Brush, Color(0xFFB84A2F)),
            CategoryCardData("Dance", Icons.Filled.AccessibilityNew, Color(0xFF8B321C)),
            CategoryCardData("Music", Icons.Filled.MusicNote, Color(0xFF9A6C17)),
            CategoryCardData("Crafts", Icons.Filled.Handyman, Color(0xFF2D5E4E)),
            CategoryCardData("Storytelling", Icons.AutoMirrored.Filled.MenuBook, Color(0xFF5D4536)),
            CategoryCardData("Traditional Performance", Icons.Filled.TheaterComedy, Color(0xFF7A4E2D))
        )
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        // Welcome text header
        item {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = appString(R.string.welcome_eyebrow),
                    style = MaterialTheme.typography.labelMedium,
                    color = extended.gold
                )
                Text(
                    text = appString(R.string.welcome_title),
                    style = MaterialTheme.typography.displaySmall,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = appString(R.string.welcome_subtitle),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // Home search bar
        item {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = onSearchChange,
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                shape = CircleShape,
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Filled.Search,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary
                    )
                },
                trailingIcon = {
                    if (searchQuery.isNotEmpty()) {
                        IconButton(onClick = { onSearchChange("") }) {
                            Icon(
                                imageVector = Icons.Filled.Close,
                                contentDescription = "Clear search",
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                },
                placeholder = { Text(appString(R.string.search_placeholder)) },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = extended.gold,
                    unfocusedBorderColor = extended.divider,
                    focusedContainerColor = MaterialTheme.colorScheme.surface,
                    unfocusedContainerColor = MaterialTheme.colorScheme.surface
                )
            )
        }

        // Featured folk arts carousel
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = appString(R.string.section_featured),
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "${featuredArts.size} HIGHLIGHTS",
                        style = MaterialTheme.typography.labelSmall,
                        color = extended.gold
                    )
                }

                LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(featuredArts, key = { "featured-${it.id}" }) { art ->
                        FeaturedArtCarouselCard(
                            art = art,
                            isSaved = art.id in savedIds,
                            onToggleSave = { onToggleSave(art.id) },
                            onClick = { onSelectArt(art) }
                        )
                    }
                }
            }
        }

        // Category cards (2x2 earthy grid)
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = appString(R.string.section_categories),
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    if (selectedCategory != "All") {
                        TextButton(onClick = { onSelectCategory("All") }) {
                            Text(
                                text = "Show All",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }

                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    categoryCards.chunked(2).forEach { rowItems ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            rowItems.forEach { category ->
                                val count = FolkArtCatalog.items.count { it.matchesFilter(category.name) }
                                val isSelected = selectedCategory == category.name
                                CategoryCard(
                                    data = category,
                                    count = count,
                                    isSelected = isSelected,
                                    onClick = {
                                        onSelectCategory(if (isSelected) "All" else category.name)
                                    },
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }
                }
            }
        }

        // Stories Behind the Art horizontal strip
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = appString(R.string.section_stories),
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "SHORT READS",
                        style = MaterialTheme.typography.labelSmall,
                        color = extended.gold
                    )
                }

                LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(FolkArtCatalog.items.filter { it.shortStory.isNotBlank() }, key = { "story-${it.id}" }) { art ->
                        StoryPreviewCard(
                            art = art,
                            onClick = { onSelectArt(art) }
                        )
                    }
                }
            }
        }

        // Learning section preview card
        item {
            LearnSectionPreviewCard(onOpenLearn = onOpenLearn)
        }

        // Quiz preview card
        item {
            QuizPreviewCard(onStartQuiz = onOpenQuiz)
        }

        // Curated traditions list
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (selectedCategory == "All") "All Traditions" else "$selectedCategory Traditions",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "${filteredArts.size} MATCH${if (filteredArts.size == 1) "" else "ES"}",
                    style = MaterialTheme.typography.labelSmall,
                    color = extended.gold
                )
            }
        }

        if (filteredArts.isEmpty()) {
            item {
                Surface(
                    shape = MaterialTheme.shapes.medium,
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "No folk arts match your current filter. Try clearing the search or choosing Show All.",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(20.dp)
                    )
                }
            }
        } else {
            items(filteredArts, key = { it.id }) { art ->
                FolkArtCard(
                    art = art,
                    isSaved = art.id in savedIds,
                    onToggleSave = { onToggleSave(art.id) },
                    onClick = { onSelectArt(art) }
                )
            }
        }

        item { Spacer(modifier = Modifier.height(8.dp)) }
    }
}

private data class CategoryCardData(
    val name: String,
    val icon: ImageVector,
    val accent: Color
)

@Composable
private fun FeaturedArtCarouselCard(
    art: FolkArt,
    isSaved: Boolean,
    onToggleSave: () -> Unit,
    onClick: () -> Unit
) {
    val context = LocalContext.current
    val extended = ArtevaThemeTokens.extendedColors
    Box(
        modifier = Modifier
            .width(268.dp)
            .height(186.dp)
            .clip(MaterialTheme.shapes.large)
            .clickable(onClick = onClick)
    ) {
        Image(
            painter = painterResource(id = art.imageRes),
            contentDescription = art.title,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFF1A120D).copy(alpha = 0.25f),
                            Color(0xFF1A120D).copy(alpha = 0.50f),
                            Color(0xFF1A120D).copy(alpha = 0.88f)
                        )
                    )
                )
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(18.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    color = extended.gold.copy(alpha = 0.28f),
                    shape = CircleShape,
                    border = BorderStroke(1.dp, extended.gold.copy(alpha = 0.7f))
                ) {
                    Text(
                        text = art.category.uppercase(),
                        style = MaterialTheme.typography.labelSmall,
                        color = Color(0xFFFFF4D6),
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
                IconButton(
                    onClick = onToggleSave,
                    modifier = Modifier.size(32.dp)
                ) {
                    Icon(
                        imageVector = if (isSaved) Icons.Filled.Bookmark else Icons.Filled.BookmarkBorder,
                        contentDescription = if (isSaved) "Remove bookmark" else "Save craft",
                        tint = if (isSaved) Color(0xFFF3C86A) else Color(0xFFFFF6E6)
                    )
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text(
                    text = art.title,
                    style = MaterialTheme.typography.titleLarge,
                    color = Color(0xFFFFFBF2)
                )
                Text(
                    text = "${art.region} • ${art.originEra}",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFFF2DFC4)
                )
                Text(
                    text = art.summary,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFFF6E8D5).copy(alpha = 0.9f),
                    maxLines = 2
                )
            }
        }
    }
}

@Composable
private fun CategoryCard(
    data: CategoryCardData,
    count: Int,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val extended = ArtevaThemeTokens.extendedColors
    Card(
        modifier = modifier.clickable(onClick = onClick),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) {
                MaterialTheme.colorScheme.primaryContainer
            } else {
                MaterialTheme.colorScheme.surface
            }
        ),
        border = BorderStroke(
            width = if (isSelected) 1.5.dp else 1.dp,
            color = if (isSelected) extended.gold else extended.divider.copy(alpha = 0.7f)
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(MaterialTheme.shapes.small)
                    .background(data.accent.copy(alpha = 0.16f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = data.icon,
                    contentDescription = data.name,
                    tint = data.accent,
                    modifier = Modifier.size(20.dp)
                )
            }
            Spacer(modifier = Modifier.width(10.dp))
            Column {
                Text(
                    text = data.name,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "$count art${if (count == 1) "" else "s"}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun ExploreTabContent(
    searchQuery: String,
    onSearchChange: (String) -> Unit,
    savedIds: Set<String>,
    onToggleSave: (String) -> Unit,
    onSelectArt: (FolkArt) -> Unit,
    onOpenLearn: () -> Unit,
    onOpenQuiz: () -> Unit
) {
    val context = LocalContext.current
    val extended = ArtevaThemeTokens.extendedColors
    val matching = remember(searchQuery) {
        if (searchQuery.isBlank()) FolkArtCatalog.items
        else FolkArtCatalog.items.filter {
            it.title.contains(searchQuery, ignoreCase = true) ||
                it.region.contains(searchQuery, ignoreCase = true) ||
                it.category.contains(searchQuery, ignoreCase = true)
        }
    }
    val regions = remember(matching) { matching.map { it.region }.distinct() }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "Explore Traditions",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "Search by art form, craft medium, or region",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        item {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = onSearchChange,
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                shape = MaterialTheme.shapes.medium,
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Filled.Search,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                },
                placeholder = { Text("Search Warli, Odisha, Textile...") },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = extended.gold,
                    unfocusedBorderColor = extended.divider,
                    focusedContainerColor = MaterialTheme.colorScheme.surface,
                    unfocusedContainerColor = MaterialTheme.colorScheme.surface
                )
            )
        }

        if (regions.isNotEmpty()) {
            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(regions) { region ->
                        Surface(
                            shape = CircleShape,
                            color = extended.goldContainer,
                            border = BorderStroke(1.dp, extended.gold.copy(alpha = 0.45f)),
                            modifier = Modifier.clickable { onSearchChange(region) }
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Public,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.secondary,
                                    modifier = Modifier.size(14.dp)
                                )
                                Text(
                                    text = region,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onBackground
                                )
                            }
                        }
                    }
                }
            }
        }

        if (matching.isEmpty()) {
            item {
                Surface(
                    shape = MaterialTheme.shapes.medium,
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "No matching traditions found for \"$searchQuery\".",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(20.dp)
                    )
                }
            }
        } else {
            items(matching, key = { "explore-${it.id}" }) { art ->
                FolkArtCard(
                    art = art,
                    isSaved = art.id in savedIds,
                    onToggleSave = { onToggleSave(art.id) },
                    onClick = { onSelectArt(art) }
                )
            }
        }

        item { Spacer(modifier = Modifier.height(8.dp)) }
    }
}

@Composable
private fun SavedTabContent(
    savedIds: Set<String>,
    onToggleSave: (String) -> Unit,
    onClearAll: () -> Unit,
    onSelectArt: (FolkArt) -> Unit
) {
    val savedArts = remember(savedIds) { FolkArtCatalog.items.filter { it.id in savedIds } }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "Saved Collection",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "${savedArts.size} traditional craft${if (savedArts.size == 1) "" else "s"} saved offline",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                if (savedArts.isNotEmpty()) {
                    TextButton(onClick = onClearAll) {
                        Text(
                            text = "Clear All",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }

        if (savedArts.isEmpty()) {
            item {
                Surface(
                    shape = MaterialTheme.shapes.medium,
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "No folk arts saved yet. Tap the bookmark icon on any craft card to curate your collection.",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(20.dp)
                    )
                }
            }
        } else {
            items(savedArts, key = { "saved-${it.id}" }) { art ->
                FolkArtCard(
                    art = art,
                    isSaved = true,
                    onToggleSave = { onToggleSave(art.id) },
                    onClick = { onSelectArt(art) }
                )
            }
        }

        item { Spacer(modifier = Modifier.height(8.dp)) }
    }
}

@Composable
private fun ProfileTabContent(
    savedCount: Int,
    totalCrafts: Int,
    regionCount: Int
) {
    val context = LocalContext.current
    val extended = ArtevaThemeTokens.extendedColors

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.large,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, extended.divider.copy(alpha = 0.7f))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(62.dp)
                            .clip(CircleShape)
                            .background(
                                Brush.linearGradient(
                                    listOf(MaterialTheme.colorScheme.primary, extended.gold)
                                )
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Person,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(32.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text(
                            text = "Heritage Explorer",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "ARTEVA Cultural Curator",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StatCard(label = "Saved", value = "$savedCount", modifier = Modifier.weight(1f))
                StatCard(label = "Traditions", value = "$totalCrafts", modifier = Modifier.weight(1f))
                StatCard(label = "Regions", value = "$regionCount", modifier = Modifier.weight(1f))
            }
        }

        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.medium,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, extended.divider.copy(alpha = 0.7f))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Info,
                            contentDescription = null,
                            tint = extended.gold
                        )
                        Column {
                            Text(
                                text = "About ARTEVA",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "Version 1.0.0 • com.arteva.folkarts",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    HorizontalDivider(
                        modifier = Modifier.padding(vertical = 12.dp),
                        color = extended.divider.copy(alpha = 0.6f)
                    )
                    Text(
                        text = "Celebrating living folk arts, regional craft heritage, and natural-pigment storytelling in an offline-first cultural gallery.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
private fun StatCard(
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val extended = ArtevaThemeTokens.extendedColors
    Surface(
        modifier = modifier,
        shape = MaterialTheme.shapes.medium,
        color = extended.goldContainer,
        border = BorderStroke(1.dp, extended.gold.copy(alpha = 0.4f))
    ) {
        Column(
            modifier = Modifier.padding(vertical = 16.dp, horizontal = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = label.uppercase(),
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun FeaturedHeroCard(onExplore: () -> Unit) {
    val context = LocalContext.current
    val extended = ArtevaThemeTokens.extendedColors
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.large)
            .background(
                Brush.linearGradient(
                    colors = listOf(extended.heroStart, extended.heroEnd)
                )
            )
            .clickable(onClick = onExplore)
            .padding(24.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Surface(
                color = extended.gold.copy(alpha = 0.25f),
                shape = CircleShape,
                border = BorderStroke(1.dp, extended.gold.copy(alpha = 0.65f))
            ) {
                Text(
                    text = "FEATURED HERITAGE",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color(0xFFFFF4D6),
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                )
            }
            Text(
                text = "Stories Painted by Hand",
                style = MaterialTheme.typography.displaySmall,
                color = Color(0xFFFFFBF2)
            )
            Text(
                text = "Explore regional folk traditions, natural pigments, and timeless craft lineages across India.",
                style = MaterialTheme.typography.bodyLarge,
                color = Color(0xFFF6E8D5)
            )
        }
    }
}

@Composable
private fun FolkArtCard(
    art: FolkArt,
    isSaved: Boolean,
    onToggleSave: () -> Unit,
    onClick: () -> Unit
) {
    val context = LocalContext.current
    val extended = ArtevaThemeTokens.extendedColors
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(1.dp, extended.divider.copy(alpha = 0.65f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.Top
        ) {
            Image(
                painter = painterResource(id = art.imageRes),
                contentDescription = art.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(66.dp)
                    .clip(MaterialTheme.shapes.small)
            )
            Spacer(modifier = Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = art.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                    text = "${art.region} • ${art.category}".uppercase(),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.secondary,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = art.summary,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            IconButton(onClick = onToggleSave) {
                Icon(
                    imageVector = if (isSaved) Icons.Filled.Bookmark else Icons.Filled.BookmarkBorder,
                    contentDescription = if (isSaved) "Remove bookmark" else "Save craft",
                    tint = if (isSaved) {
                        extended.gold
                    } else {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    }
                )
            }
        }
    }
}

@Composable
private fun StoryPreviewCard(
    art: FolkArt,
    onClick: () -> Unit
) {
    val context = LocalContext.current
    val extended = ArtevaThemeTokens.extendedColors
    Card(
        modifier = Modifier
            .width(248.dp)
            .clickable(onClick = onClick),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = extended.goldContainer),
        border = BorderStroke(1.dp, extended.gold.copy(alpha = 0.45f))
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = art.region.uppercase(),
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = art.storyTitle,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground,
                maxLines = 1
            )
            Text(
                text = art.shortStory,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 3
            )
            Text(
                text = "Read full story →",
                style = MaterialTheme.typography.labelSmall,
                color = extended.gold
            )
        }
    }
}

@Composable
private fun DetailSection(
    label: String,
    value: String
) {
    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Text(
            text = label.uppercase(),
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
