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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.arteva.folkarts.R
import com.arteva.folkarts.model.FolkArt
import com.arteva.folkarts.model.FolkArtCatalog
import com.arteva.folkarts.ui.theme.ArtevaThemeTokens
import com.arteva.folkarts.ui.theme.appString

private enum class SavedSortMode(val label: String) {
    TITLE("A–Z"),
    REGION("Region"),
    CATEGORY("Category")
}

@Composable
fun ArtevaSavedScreen(
    savedIds: Set<String>,
    onToggleSave: (String) -> Unit,
    onClearAll: () -> Unit,
    onSelectArt: (FolkArt) -> Unit,
    onExploreClick: () -> Unit
) {
    val context = LocalContext.current
    val extended = ArtevaThemeTokens.extendedColors
    var sortMode by rememberSaveable { mutableStateOf(SavedSortMode.TITLE) }
    var selectedFilter by rememberSaveable { mutableStateOf("All") }

    val allSavedArts = remember(savedIds) {
        FolkArtCatalog.items.filter { it.id in savedIds }
    }
    val savedArts = remember(allSavedArts, sortMode, selectedFilter) {
        val filtered = if (selectedFilter == "All") allSavedArts
        else allSavedArts.filter { it.matchesFilter(selectedFilter) }
        when (sortMode) {
            SavedSortMode.TITLE -> filtered.sortedBy { it.title }
            SavedSortMode.REGION -> filtered.sortedBy { it.region }
            SavedSortMode.CATEGORY -> filtered.sortedBy { it.category }
        }
    }
    val regionCount = remember(allSavedArts) {
        allSavedArts.map { it.region }.distinct().size
    }
    val categoryCount = remember(allSavedArts) {
        allSavedArts.map { it.category }.distinct().size
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Header
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Bottom
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "CURATED COLLECTION",
                        style = MaterialTheme.typography.labelMedium,
                        color = extended.gold
                    )
                    Text(
                        text = appString(R.string.saved_title),
                        style = MaterialTheme.typography.headlineLarge,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }

                if (savedArts.isNotEmpty()) {
                    TextButton(onClick = onClearAll) {
                        Icon(
                            imageVector = Icons.Filled.DeleteOutline,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "Clear All",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }

        if (allSavedArts.isEmpty()) {
            item {
                SavedEmptyStateCard(onExploreClick = onExploreClick)
            }
        } else {
            // Compact heritage summary bar
            item {
                Surface(
                    shape = MaterialTheme.shapes.large,
                    color = extended.goldContainer,
                    border = BorderStroke(1.dp, extended.gold.copy(alpha = 0.45f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 14.dp, horizontal = 12.dp),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        CollectionMetric(
                            value = "${allSavedArts.size}",
                            label = if (allSavedArts.size == 1) "SAVED ART" else "SAVED ARTS"
                        )
                        Box(
                            modifier = Modifier
                                .width(1.dp)
                                .height(28.dp)
                                .background(extended.gold.copy(alpha = 0.35f))
                        )
                        CollectionMetric(
                            value = "$regionCount",
                            label = if (regionCount == 1) "REGION" else "REGIONS"
                        )
                        Box(
                            modifier = Modifier
                                .width(1.dp)
                                .height(28.dp)
                                .background(extended.gold.copy(alpha = 0.35f))
                        )
                        CollectionMetric(
                            value = "$categoryCount",
                            label = if (categoryCount == 1) "CATEGORY" else "CATEGORIES"
                        )
                    }
                }
            }

            // Sort mode controls
            item {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "SORT:",
                        style = MaterialTheme.typography.labelSmall,
                        color = extended.gold
                    )
                    SavedSortMode.entries.forEach { mode ->
                        val isSelected = sortMode == mode
                        FilterChip(
                            selected = isSelected,
                            onClick = { sortMode = mode },
                            label = { Text(mode.label) },
                            colors = FilterChipDefaults.filterChipColors(
                                containerColor = extended.chipUnselected,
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

            // Category filter chips
            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(FolkArtCatalog.categories) { category ->
                        val isSelected = selectedFilter == category
                        FilterChip(
                            selected = isSelected,
                            onClick = { selectedFilter = category },
                            label = { Text(category) },
                            colors = FilterChipDefaults.filterChipColors(
                                containerColor = extended.chipUnselected,
                                selectedContainerColor = extended.gold,
                                selectedLabelColor = extended.onGold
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

            if (savedArts.isEmpty()) {
                item {
                    Surface(
                        shape = MaterialTheme.shapes.medium,
                        color = MaterialTheme.colorScheme.surfaceVariant,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = "No saved items in \"$selectedFilter\"",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            TextButton(onClick = { selectedFilter = "All" }) {
                                Text("Show All Saved")
                            }
                        }
                    }
                }
            }

            // Two-column illustrated collection grid
            items(savedArts.chunked(2), key = { row -> row.joinToString("-") { it.id } }) { rowItems ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    rowItems.forEach { art ->
                        SavedCollectionCard(
                            art = art,
                            onRemove = { onToggleSave(art.id) },
                            onClick = { onSelectArt(art) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                    if (rowItems.size == 1) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }

            item {
                Text(
                    text = "Saved offline on this device. Tap any artwork to read its story and heritage.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 4.dp, bottom = 12.dp)
                )
            }
        }
    }
}

@Composable
private fun CollectionMetric(
    value: String,
    label: String
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = value,
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun SavedCollectionCard(
    art: FolkArt,
    onRemove: () -> Unit,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val extended = ArtevaThemeTokens.extendedColors
    Card(
        modifier = modifier.clickable(onClick = onClick),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, extended.divider.copy(alpha = 0.7f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(126.dp)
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
                                    Color(0xFF1A120D).copy(alpha = 0.2f),
                                    Color.Transparent,
                                    Color(0xFF1A120D).copy(alpha = 0.72f)
                                )
                            )
                        )
                )

                Surface(
                    color = Color(0xFF1A120D).copy(alpha = 0.52f),
                    shape = CircleShape,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(8.dp)
                ) {
                    IconButton(
                        onClick = onRemove,
                        modifier = Modifier.size(32.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Bookmark,
                            contentDescription = "Remove from saved",
                            tint = Color(0xFFF3C86A),
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }

                Text(
                    text = art.region.uppercase(),
                    style = MaterialTheme.typography.labelSmall,
                    color = Color(0xFFFFF4D6),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(horizontal = 10.dp, vertical = 8.dp)
                )
            }

            Column(
                modifier = Modifier.padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = art.category.uppercase(),
                    style = MaterialTheme.typography.labelSmall,
                    color = extended.gold
                )
                Text(
                    text = art.title,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = "Read story →",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

@Composable
private fun SavedEmptyStateCard(
    onExploreClick: () -> Unit
) {
    val context = LocalContext.current
    val extended = ArtevaThemeTokens.extendedColors

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 18.dp),
        shape = MaterialTheme.shapes.extraLarge,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, extended.divider.copy(alpha = 0.85f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 28.dp, vertical = 40.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Ornamental empty-state emblem
            Box(
                modifier = Modifier.size(116.dp),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val cx = size.width / 2f
                    val cy = size.height / 2f
                    val r = size.minDimension * 0.44f

                    drawCircle(
                        color = extended.goldContainer,
                        radius = r * 1.08f,
                        center = Offset(cx, cy)
                    )
                    drawCircle(
                        color = extended.gold.copy(alpha = 0.55f),
                        radius = r,
                        center = Offset(cx, cy),
                        style = Stroke(width = 1.8.dp.toPx())
                    )
                    val diamond = Path().apply {
                        moveTo(cx, cy - r * 0.72f)
                        lineTo(cx + r * 0.72f, cy)
                        lineTo(cx, cy + r * 0.72f)
                        lineTo(cx - r * 0.72f, cy)
                        close()
                    }
                    drawPath(
                        path = diamond,
                        color = extended.gold.copy(alpha = 0.35f),
                        style = Stroke(width = 1.4.dp.toPx())
                    )
                }

                Icon(
                    imageVector = Icons.Outlined.BookmarkBorder,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(38.dp)
                )
            }

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = appString(R.string.saved_empty_title),
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onBackground,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = appString(R.string.saved_empty_body),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )
            }

            Button(
                onClick = onExploreClick,
                shape = CircleShape,
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                ),
                contentPadding = PaddingValues(horizontal = 24.dp, vertical = 12.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.Explore,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = appString(R.string.saved_empty_cta),
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }
    }
}
