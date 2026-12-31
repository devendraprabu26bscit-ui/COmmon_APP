package com.arteva.folkarts.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.arteva.folkarts.data.ArtevaFilterPresets
import com.arteva.folkarts.data.SearchHistoryStore
import com.arteva.folkarts.model.FolkArt
import com.arteva.folkarts.model.FolkArtCatalog
import com.arteva.folkarts.ui.theme.ArtevaThemeTokens

@Composable
fun ArtevaExploreScreen(
    searchQuery: String,
    onSearchChange: (String) -> Unit,
    selectedCategory: String,
    onSelectCategory: (String) -> Unit,
    savedIds: Set<String>,
    onToggleSave: (String) -> Unit,
    onSelectArt: (FolkArt) -> Unit
) {
    val context = LocalContext.current
    val historyStore = remember(context) { SearchHistoryStore(context) }
    var recentSearches by remember { mutableStateOf(historyStore.load()) }
    val extended = ArtevaThemeTokens.extendedColors

    val applySearch: (String) -> Unit = { query ->
        onSearchChange(query)
        if (query.trim().length >= 2) {
            recentSearches = historyStore.record(query)
        }
    }

    val matching = remember(searchQuery, selectedCategory) {
        val query = searchQuery.trim()
        FolkArtCatalog.items.filter { art ->
            val matchesCategory = art.matchesFilter(selectedCategory)
            val matchesQuery = query.isEmpty() ||
                art.title.contains(query, ignoreCase = true) ||
                art.region.contains(query, ignoreCase = true) ||
                art.category.contains(query, ignoreCase = true) ||
                art.filterTags.any { it.contains(query, ignoreCase = true) } ||
                art.originEra.contains(query, ignoreCase = true) ||
                art.famousMotifs.any { it.contains(query, ignoreCase = true) }
            matchesCategory && matchesQuery
        }
    }

    val regions = remember { FolkArtCatalog.items.map { it.region }.distinct() }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Discovery header
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Bottom
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "DISCOVER",
                        style = MaterialTheme.typography.labelMedium,
                        color = extended.gold
                    )
                    Text(
                        text = "Folk Arts Gallery",
                        style = MaterialTheme.typography.headlineLarge,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
                Surface(
                    shape = CircleShape,
                    color = extended.goldContainer,
                    border = BorderStroke(1.dp, extended.gold.copy(alpha = 0.45f))
                ) {
                    Text(
                        text = "${matching.size} FOUND",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                    )
                }
            }
        }

        // Search input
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
                placeholder = { Text("Search art form, region, or era...") },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = extended.gold,
                    unfocusedBorderColor = extended.divider,
                    focusedContainerColor = MaterialTheme.colorScheme.surface,
                    unfocusedContainerColor = MaterialTheme.colorScheme.surface
                )
            )
        }

        // Category chips
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(FolkArtCatalog.categories) { category ->
                    val isSelected = selectedCategory == category
                    FilterChip(
                        selected = isSelected,
                        onClick = { onSelectCategory(category) },
                        label = { Text(category) },
                        colors = FilterChipDefaults.filterChipColors(
                            containerColor = extended.chipUnselected,
                            labelColor = MaterialTheme.colorScheme.onSurface,
                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                        ),
                        border = FilterChipDefaults.filterChipBorder(
                            enabled = true,
                            selected = isSelected,
                            borderColor = extended.divider,
                            selectedBorderColor = extended.gold
                        )
                    )
                }
            }
        }

        // Curated filter presets
        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Tune,
                        contentDescription = null,
                        tint = extended.gold,
                        modifier = Modifier.size(15.dp)
                    )
                    Text(
                        text = "QUICK PRESETS",
                        style = MaterialTheme.typography.labelSmall,
                        color = extended.gold
                    )
                }
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(ArtevaFilterPresets.items, key = { it.label }) { preset ->
                        val isActive = searchQuery.equals(preset.query, ignoreCase = true) &&
                            selectedCategory.equals(preset.category, ignoreCase = true)
                        Surface(
                            shape = CircleShape,
                            color = if (isActive) MaterialTheme.colorScheme.primary else extended.goldContainer,
                            border = BorderStroke(
                                1.dp,
                                if (isActive) extended.gold else extended.gold.copy(alpha = 0.45f)
                            ),
                            modifier = Modifier.clickable {
                                if (isActive) {
                                    onSearchChange("")
                                    onSelectCategory("All")
                                } else {
                                    onSelectCategory(preset.category)
                                    applySearch(preset.query)
                                }
                            }
                        ) {
                            Text(
                                text = preset.label,
                                style = MaterialTheme.typography.labelSmall,
                                color = if (isActive) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onBackground,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                            )
                        }
                    }
                }
            }
        }

        // Persistent recent search history
        if (recentSearches.isNotEmpty()) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.History,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(15.dp)
                            )
                            Text(
                                text = "RECENT SEARCHES",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Text(
                            text = "Clear",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.clickable {
                                recentSearches = historyStore.clear()
                            }
                        )
                    }
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(recentSearches, key = { "recent-$it" }) { term ->
                            Surface(
                                shape = CircleShape,
                                color = MaterialTheme.colorScheme.surface,
                                border = BorderStroke(1.dp, extended.divider),
                                modifier = Modifier.clickable { onSearchChange(term) }
                            ) {
                                Text(
                                    text = term,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                                )
                            }
                        }
                    }
                }
            }
        }

        // Regional quick filters
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(regions) { region ->
                    val isActive = searchQuery.equals(region, ignoreCase = true)
                    Surface(
                        shape = CircleShape,
                        color = if (isActive) extended.gold else MaterialTheme.colorScheme.surface,
                        border = BorderStroke(
                            1.dp,
                            if (isActive) extended.gold else extended.divider
                        ),
                        modifier = Modifier.clickable {
                            val next = if (isActive) "" else region
                            applySearch(next)
                        }
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Public,
                                contentDescription = null,
                                tint = if (isActive) extended.onGold else MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.size(13.dp)
                            )
                            Text(
                                text = region,
                                style = MaterialTheme.typography.labelSmall,
                                color = if (isActive) extended.onGold else MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }
        }

        // Empty state or rich image cards
        if (matching.isEmpty()) {
            item {
                Surface(
                    shape = MaterialTheme.shapes.large,
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "No matching traditions found",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "Try a different keyword or reset filters to browse the full gallery.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        TextButton(onClick = {
                            onSearchChange("")
                            onSelectCategory("All")
                        }) {
                            Text("Reset Filters")
                        }
                    }
                }
            }
        } else {
            items(matching, key = { "discovery-${it.id}" }) { art ->
                DiscoveryImageCard(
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
private fun DiscoveryImageCard(
    art: FolkArt,
    isSaved: Boolean,
    onToggleSave: () -> Unit,
    onClick: () -> Unit
) {
    val extended = ArtevaThemeTokens.extendedColors
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, extended.divider.copy(alpha = 0.7f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column {
            // Illustrated folk-art image banner
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(178.dp)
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
                                    Color.Transparent,
                                    Color(0xFF1A120D).copy(alpha = 0.65f)
                                )
                            )
                        )
                )

                // Top overlay row: category pill + bookmark button
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        color = Color(0xFF1A120D).copy(alpha = 0.52f),
                        shape = CircleShape,
                        border = BorderStroke(1.dp, extended.gold.copy(alpha = 0.65f))
                    ) {
                        Text(
                            text = art.category.uppercase(),
                            style = MaterialTheme.typography.labelSmall,
                            color = Color(0xFFFFF4D6),
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                        )
                    }

                    Surface(
                        color = Color(0xFF1A120D).copy(alpha = 0.45f),
                        shape = CircleShape
                    ) {
                        IconButton(
                            onClick = onToggleSave,
                            modifier = Modifier.size(38.dp)
                        ) {
                            Icon(
                                imageVector = if (isSaved) Icons.Filled.Bookmark else Icons.Filled.BookmarkBorder,
                                contentDescription = if (isSaved) "Remove bookmark" else "Save craft",
                                tint = if (isSaved) Color(0xFFF3C86A) else Color(0xFFFFF6E6)
                            )
                        }
                    }
                }

                // Bottom overlay region badge
                Surface(
                    color = Color(0xFF1A120D).copy(alpha = 0.55f),
                    shape = MaterialTheme.shapes.small,
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(14.dp)
                ) {
                    Text(
                        text = "${art.region} • ${art.originEra}",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color(0xFFF6E8D5),
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }

            // Card text content
            Column(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
                verticalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                Text(
                    text = art.title,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = art.summary,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun FolkArtBannerArtwork(
    artId: String,
    creamColor: Color,
    goldColor: Color
) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val cx = w * 0.78f
        val cy = h * 0.52f
        val r = h * 0.42f

        when (artId) {
            "warli" -> {
                drawCircle(goldColor.copy(alpha = 0.25f), radius = r * 1.1f, center = Offset(cx, cy), style = Stroke(2.dp.toPx()))
                for (i in 0 until 8) {
                    rotate(i * 45f, pivot = Offset(cx, cy)) {
                        val tri = Path().apply {
                            moveTo(cx, cy - r * 0.9f)
                            lineTo(cx - r * 0.16f, cy - r * 0.5f)
                            lineTo(cx + r * 0.16f, cy - r * 0.5f)
                            close()
                        }
                        drawPath(tri, creamColor.copy(alpha = 0.22f))
                    }
                }
            }

            "madhubani" -> {
                for (i in 1..3) {
                    drawCircle(
                        color = if (i % 2 == 0) goldColor.copy(alpha = 0.28f) else creamColor.copy(alpha = 0.18f),
                        radius = r * (0.35f * i),
                        center = Offset(cx, cy),
                        style = Stroke(2.dp.toPx())
                    )
                }
                drawCircle(goldColor.copy(alpha = 0.3f), radius = r * 0.18f, center = Offset(cx, cy))
            }

            "kalamkari" -> {
                drawArc(
                    color = goldColor.copy(alpha = 0.28f),
                    startAngle = 180f,
                    sweepAngle = 180f,
                    useCenter = false,
                    topLeft = Offset(cx - r, cy - r * 0.6f),
                    size = Size(r * 2f, r * 1.6f),
                    style = Stroke(2.5.dp.toPx())
                )
                drawArc(
                    color = creamColor.copy(alpha = 0.22f),
                    startAngle = 0f,
                    sweepAngle = 180f,
                    useCenter = false,
                    topLeft = Offset(cx - r * 0.65f, cy - r * 0.4f),
                    size = Size(r * 1.3f, r * 1.1f),
                    style = Stroke(2.dp.toPx())
                )
            }

            "pattachitra" -> {
                drawRect(
                    color = goldColor.copy(alpha = 0.28f),
                    topLeft = Offset(cx - r * 0.9f, cy - r * 0.72f),
                    size = Size(r * 1.8f, r * 1.44f),
                    style = Stroke(2.dp.toPx())
                )
                drawRect(
                    color = creamColor.copy(alpha = 0.20f),
                    topLeft = Offset(cx - r * 0.65f, cy - r * 0.5f),
                    size = Size(r * 1.3f, r),
                    style = Stroke(1.5.dp.toPx())
                )
                drawCircle(goldColor.copy(alpha = 0.30f), radius = r * 0.22f, center = Offset(cx, cy))
            }

            "gond" -> {
                for (row in -2..2) {
                    for (col in -2..2) {
                        val dist = kotlin.math.abs(row) + kotlin.math.abs(col)
                        if (dist <= 3) {
                            drawCircle(
                                color = if ((row + col) % 2 == 0) goldColor.copy(alpha = 0.30f) else creamColor.copy(alpha = 0.24f),
                                radius = (4.5f - dist * 0.6f).dp.toPx(),
                                center = Offset(cx + col * (r * 0.28f), cy + row * (r * 0.28f))
                            )
                        }
                    }
                }
            }

            "kolam" -> {
                for (row in -1..1) {
                    for (col in -1..1) {
                        drawCircle(
                            color = creamColor.copy(alpha = 0.36f),
                            radius = 3.2.dp.toPx(),
                            center = Offset(cx + col * (r * 0.44f), cy + row * (r * 0.44f))
                        )
                    }
                }
                for (i in 0 until 4) {
                    rotate(i * 45f, pivot = Offset(cx, cy)) {
                        drawOval(
                            color = goldColor.copy(alpha = 0.28f),
                            topLeft = Offset(cx - r * 0.24f, cy - r * 0.88f),
                            size = Size(r * 0.48f, r * 1.76f),
                            style = Stroke(1.8.dp.toPx())
                        )
                    }
                }
            }

            "thappattam", "karagattam", "oyilattam", "therukoothu" -> {
                drawCircle(goldColor.copy(alpha = 0.30f), radius = r * 0.92f, center = Offset(cx, cy), style = Stroke(3.dp.toPx()))
                drawCircle(creamColor.copy(alpha = 0.22f), radius = r * 0.66f, center = Offset(cx, cy), style = Stroke(1.8.dp.toPx()))
                drawCircle(goldColor.copy(alpha = 0.24f), radius = r * 0.36f, center = Offset(cx, cy))
            }

            else -> {
                val diamond = Path().apply {
                    moveTo(cx, cy - r * 0.9f)
                    lineTo(cx + r * 0.9f, cy)
                    lineTo(cx, cy + r * 0.9f)
                    lineTo(cx - r * 0.9f, cy)
                    close()
                }
                drawPath(diamond, goldColor.copy(alpha = 0.18f))
                drawPath(diamond, goldColor.copy(alpha = 0.38f), style = Stroke(2.dp.toPx()))
                drawCircle(creamColor.copy(alpha = 0.24f), radius = r * 0.26f, center = Offset(cx, cy))
            }
        }
    }
}
