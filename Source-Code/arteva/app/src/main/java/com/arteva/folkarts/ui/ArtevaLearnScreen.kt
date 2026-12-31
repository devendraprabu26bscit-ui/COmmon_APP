package com.arteva.folkarts.ui

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Public
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.arteva.folkarts.R
import com.arteva.folkarts.ui.theme.ArtevaSpacing
import com.arteva.folkarts.ui.theme.ArtevaThemeTokens
import com.arteva.folkarts.ui.theme.ResponsiveContainer

private data class LearningLesson(
    val number: String,
    val title: String,
    val summary: String,
    val keyPoint: String,
    val icon: ImageVector,
    val accent: Color
)

private data class CultureFact(
    val tag: String,
    val fact: String,
    val detail: String
)

private data class GlossaryTerm(
    val term: String,
    val origin: String,
    val meaning: String
)

private val learningLessons = listOf(
    LearningLesson(
        number = "01",
        title = "What Is Folk Art?",
        summary = "Folk art is art created by everyday communities rather than royal courts or galleries. It reflects harvests, festivals, family rituals, and local nature—passed down from parents and elders to the next generation.",
        keyPoint = "Unlike fine art painted for decoration alone, folk art often serves a living role in homes, temples, and village celebrations.",
        icon = Icons.AutoMirrored.Filled.MenuBook,
        accent = Color(0xFFB84A2F)
    ),
    LearningLesson(
        number = "02",
        title = "Colours From Earth & Plants",
        summary = "Before factory paints, artisans made vivid pigments from their surroundings: turmeric for golden yellow, indigo leaves for deep blue, soot or lampblack for bold outlines, red ochre mud for clay warmth, and white rice paste.",
        keyPoint = "These natural colours are eco-friendly, age gracefully, and connect every painting directly to its landscape.",
        icon = Icons.Filled.Palette,
        accent = Color(0xFF9A6C17)
    ),
    LearningLesson(
        number = "03",
        title = "Living Heritage Across Regions",
        summary = "Geography shapes style. Coastal Odisha evolved cloth-based Pattachitra scrolls, forested Madhya Pradesh birthed rhythmic Gond patterns, and Tamil Nadu’s dawn thresholds bloom daily with geometric Kolam.",
        keyPoint = "Learning the region behind a craft reveals the climate, stories, and values of the people who preserve it.",
        icon = Icons.Filled.Public,
        accent = Color(0xFF2D5E4E)
    )
)

private val cultureFacts = listOf(
    CultureFact(
        tag = "KOLAM • TAMIL NADU",
        fact = "Kolam designs feed ants and sparrows every morning.",
        detail = "Traditional kolam is drawn with dry rice flour rather than chalk so it becomes both welcoming art and a tiny daily offering to small creatures."
    ),
    CultureFact(
        tag = "DHOKRA • ODISHA & BASTAR",
        fact = "No two Dhokra sculptures can ever be identical.",
        detail = "Because the outer river-clay mold must be broken open to remove the cooled brass figure, every piece is literally one of a kind."
    ),
    CultureFact(
        tag = "MADHUBANI • BIHAR",
        fact = "Artists fill every empty gap in a Madhubani painting.",
        detail = "Blank space is avoided using flowers, birds, dots, and geometric borders—symbolizing abundance, harmony, and completeness."
    ),
    CultureFact(
        tag = "WARLI • MAHARASHTRA",
        fact = "Warli uses just three basic shapes for the whole world.",
        detail = "Circles represent the sun and moon, triangles stand for mountains and trees, and squares symbolize sacred land enclosures."
    ),
    CultureFact(
        tag = "KALAMKARI • ANDHRA PRADESH",
        fact = "A single Kalamkari cloth can take over 20 steps to dye.",
        detail = "It involves buffalo-milk soaking, burnt tamarind sketching, natural boiling baths, and repeated river washing so colours bond permanently."
    ),
    CultureFact(
        tag = "THAPPATTAM • TAMIL NADU",
        fact = "The circular parai drum is warmed near fire before playing.",
        detail = "Gentle heat tightens the natural drumhead so its crisp, resonant beat can carry across open village grounds during festivals."
    )
)

private val glossaryTerms = listOf(
    GlossaryTerm("Pulli", "Tamil Nadu", "The symmetrical grid of dots drawn as the foundation for a traditional Kolam."),
    GlossaryTerm("Kalam", "Andhra Pradesh", "A carved bamboo pen wrapped with cotton used to paint natural dyes in Kalamkari."),
    GlossaryTerm("Cire Perdue", "Odisha & Bastar", "The ancient 'lost-wax' casting technique behind Dhokra bronze figurines."),
    GlossaryTerm("Kachni", "Bihar", "Fine parallel line hatching used to shade and texture Madhubani drawings."),
    GlossaryTerm("Kireedam", "Tamil Nadu", "The towering, mirror-decorated golden crown worn by Therukoothu performers."),
    GlossaryTerm("Parai", "Tamil Nadu", "One of the oldest circular wooden frame drums played in Thappattam ensembles.")
)

@Composable
fun LearnSectionPreviewCard(
    onOpenLearn: () -> Unit
) {
    val context = LocalContext.current
    val extended = ArtevaThemeTokens.extendedColors
    val featuredFact = remember { cultureFacts.first() }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onOpenLearn),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, extended.gold.copy(alpha = 0.55f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(
                        colors = listOf(extended.goldContainer, MaterialTheme.colorScheme.surface)
                    )
                )
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(34.dp)
                            .clip(MaterialTheme.shapes.small)
                            .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.14f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Lightbulb,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    Column {
                        Text(
                            text = "LEARN & CULTURE FACTS",
                            style = MaterialTheme.typography.labelSmall,
                            color = extended.gold
                        )
                        Text(
                            text = context.getString(R.string.section_learn),
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                    }
                }
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = "Open learning guide",
                    tint = MaterialTheme.colorScheme.primary
                )
            }

            Text(
                text = "Did you know? ${featuredFact.fact}",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )

            Text(
                text = "Explore 3 simple lessons, 6 culture facts & glossary →",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ArtevaLearnScreen(
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val extended = ArtevaThemeTokens.extendedColors
    var expandedLesson by remember { mutableStateOf<String?>(learningLessons.first().number) }

    BackHandler(onBack = onBack)

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                ),
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = MaterialTheme.colorScheme.onBackground
                        )
                    }
                },
                title = {
                    Column {
                        Text(
                            text = "Learning Guide",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Text(
                            text = "SIMPLE EXPLANATIONS & CULTURE FACTS",
                            style = MaterialTheme.typography.labelSmall,
                            color = extended.gold
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        ResponsiveContainer(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(horizontal = ArtevaSpacing.lg, vertical = ArtevaSpacing.md),
                verticalArrangement = Arrangement.spacedBy(ArtevaSpacing.lg)
            ) {
            // Intro banner
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(MaterialTheme.shapes.large)
                        .background(
                            Brush.linearGradient(
                                colors = listOf(extended.heroStart, extended.heroEnd)
                            )
                        )
                        .padding(22.dp)
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Surface(
                            color = extended.gold.copy(alpha = 0.25f),
                            shape = CircleShape,
                            border = BorderStroke(1.dp, extended.gold.copy(alpha = 0.65f))
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(5.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.AutoAwesome,
                                    contentDescription = null,
                                    tint = Color(0xFFFFF4D6),
                                    modifier = Modifier.size(13.dp)
                                )
                                Text(
                                    text = "EASY HERITAGE LEARNING",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color(0xFFFFF4D6)
                                )
                            }
                        }
                        Text(
                            text = "Understand the Stories Behind the Craft",
                            style = MaterialTheme.typography.headlineMedium,
                            color = Color(0xFFFFFBF2)
                        )
                        Text(
                            text = "Short, plain-language notes on folk traditions, natural pigments, and surprising cultural facts.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color(0xFFF6E8D5)
                        )
                    }
                }
            }

            // Simple lessons
            item {
                Text(
                    text = "Simple Explanations",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }

            items(learningLessons, key = { it.number }) { lesson ->
                val isExpanded = expandedLesson == lesson.number
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            expandedLesson = if (isExpanded) null else lesson.number
                        },
                    shape = MaterialTheme.shapes.medium,
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(
                        width = if (isExpanded) 1.5.dp else 1.dp,
                        color = if (isExpanded) extended.gold else extended.divider.copy(alpha = 0.7f)
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(MaterialTheme.shapes.small)
                                    .background(lesson.accent.copy(alpha = 0.14f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = lesson.icon,
                                    contentDescription = null,
                                    tint = lesson.accent,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "LESSON ${lesson.number}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = extended.gold
                                )
                                Text(
                                    text = lesson.title,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                            Icon(
                                imageVector = if (isExpanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                                contentDescription = if (isExpanded) "Collapse" else "Expand",
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        AnimatedVisibility(visible = isExpanded) {
                            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Text(
                                    text = lesson.summary,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Surface(
                                    shape = MaterialTheme.shapes.small,
                                    color = extended.goldContainer,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        text = "Key Takeaway: ${lesson.keyPoint}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onBackground,
                                        fontWeight = FontWeight.Medium,
                                        modifier = Modifier.padding(12.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Did you know culture facts carousel
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Interesting Culture Facts",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "${cultureFacts.size} FACTS",
                        style = MaterialTheme.typography.labelSmall,
                        color = extended.gold
                    )
                }
            }

            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(cultureFacts, key = { it.fact }) { item ->
                        Card(
                            modifier = Modifier.width(268.dp),
                            shape = MaterialTheme.shapes.large,
                            colors = CardDefaults.cardColors(containerColor = extended.goldContainer),
                            border = BorderStroke(1.dp, extended.gold.copy(alpha = 0.5f))
                        ) {
                            Column(
                                modifier = Modifier.padding(18.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = item.tag,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = item.fact,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onBackground
                                )
                                Text(
                                    text = item.detail,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }

            // Cultural Glossary
            item {
                Text(
                    text = "Cultural Glossary",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }

            items(glossaryTerms, key = { it.term }) { entry ->
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.medium,
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, extended.divider.copy(alpha = 0.65f))
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = entry.term,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = "• ${entry.origin}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = extended.gold
                                )
                            }
                            Spacer(modifier = Modifier.height(3.dp))
                            Text(
                                text = entry.meaning,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }
        }
        }
    }
}
