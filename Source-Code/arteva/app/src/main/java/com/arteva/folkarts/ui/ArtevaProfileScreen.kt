package com.arteva.folkarts.ui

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
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.DeleteForever
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.FormatSize
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.arteva.folkarts.R
import com.arteva.folkarts.data.AppThemeMode
import com.arteva.folkarts.data.ArtevaSettings
import com.arteva.folkarts.data.FontSizeOption
import com.arteva.folkarts.data.WorldLanguages
import com.arteva.folkarts.ui.theme.ArtevaThemeTokens

@Composable
fun ArtevaProfileScreen(
    savedCount: Int,
    exploredCount: Int,
    totalCrafts: Int,
    regionCount: Int,
    bestQuizScore: Int,
    settings: ArtevaSettings,
    onUpdateSettings: (ArtevaSettings) -> Unit,
    onClearAllData: () -> Unit,
    totalQuizQuestions: Int = 8,
    onOpenSaved: () -> Unit,
    onOpenLearn: () -> Unit,
    onOpenQuiz: () -> Unit
) {
    val context = LocalContext.current
    val extended = ArtevaThemeTokens.extendedColors
    var showClearConfirm by remember { mutableStateOf(false) }
    var dataClearedNote by remember { mutableStateOf(false) }
    var showLanguagePicker by remember { mutableStateOf(false) }
    val allLanguages = remember { WorldLanguages.all }
    val activeLanguage = settings.language
    val exploreProgress = if (totalCrafts > 0) {
        (exploredCount.toFloat() / totalCrafts.toFloat()).coerceIn(0f, 1f)
    } else 0f
    val explorePercent = (exploreProgress * 100).toInt()
    val quizTaken = bestQuizScore >= 0
    val quizProgress = if (quizTaken && totalQuizQuestions > 0) {
        (bestQuizScore.toFloat() / totalQuizQuestions.toFloat()).coerceIn(0f, 1f)
    } else 0f

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Profile Header Card
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.extraLarge,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, extended.divider.copy(alpha = 0.75f)),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.linearGradient(
                                colors = listOf(extended.goldContainer, MaterialTheme.colorScheme.surface)
                            )
                        )
                        .padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(66.dp)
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
                            modifier = Modifier.size(34.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                        Text(
                            text = "ARTEVA CURATOR",
                            style = MaterialTheme.typography.labelSmall,
                            color = extended.gold
                        )
                        Text(
                            text = "Heritage Explorer",
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Text(
                            text = "Discovering living folk arts offline",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }

        // Key metrics row
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                ProfileMetricTile(
                    icon = Icons.Filled.Bookmark,
                    value = "$savedCount",
                    label = "SAVED",
                    modifier = Modifier
                        .weight(1f)
                        .clickable(onClick = onOpenSaved)
                )
                ProfileMetricTile(
                    icon = Icons.Filled.Public,
                    value = "$regionCount",
                    label = "REGIONS",
                    modifier = Modifier.weight(1f)
                )
                ProfileMetricTile(
                    icon = Icons.Filled.EmojiEvents,
                    value = if (quizTaken) "$bestQuizScore/$totalQuizQuestions" else "—",
                    label = "BEST QUIZ",
                    modifier = Modifier
                        .weight(1f)
                        .clickable(onClick = onOpenQuiz)
                )
            }
        }

        // Learning Progress Card
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.large,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, extended.divider.copy(alpha = 0.75f))
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Text(
                        text = "Learning Progress",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onBackground
                    )

                    // Traditions explored progress
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "Traditions Explored",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "$exploredCount of $totalCrafts ($explorePercent%)",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        LinearProgressIndicator(
                            progress = { exploreProgress },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(CircleShape),
                            color = MaterialTheme.colorScheme.primary,
                            trackColor = extended.divider.copy(alpha = 0.45f),
                            strokeCap = StrokeCap.Round
                        )
                    }

                    // Quiz mastery progress
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "Folk Art Quiz Mastery",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = if (quizTaken) {
                                    "$bestQuizScore / $totalQuizQuestions"
                                } else {
                                    "Not started"
                                },
                                style = MaterialTheme.typography.labelMedium,
                                color = extended.gold
                            )
                        }
                        LinearProgressIndicator(
                            progress = { quizProgress },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(CircleShape),
                            color = extended.gold,
                            trackColor = extended.divider.copy(alpha = 0.45f),
                            strokeCap = StrokeCap.Round
                        )
                    }
                }
            }
        }

        // Quick shortcuts
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                QuickShortcutCard(
                    icon = Icons.AutoMirrored.Filled.MenuBook,
                    title = "Learning Guide",
                    subtitle = "3 lessons & facts",
                    onClick = onOpenLearn,
                    modifier = Modifier.weight(1f)
                )
                QuickShortcutCard(
                    icon = Icons.Filled.Quiz,
                    title = "Take Quiz",
                    subtitle = "$totalQuizQuestions questions",
                    onClick = onOpenQuiz,
                    modifier = Modifier.weight(1f)
                )
            }
        }

        // Settings & Preferences Card
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.large,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, extended.divider.copy(alpha = 0.75f))
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Settings,
                            contentDescription = null,
                            tint = extended.gold
                        )
                        Text(
                            text = context.getString(R.string.settings_title),
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                    }

                    // Theme mode (Light / Dark / System)
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        SettingHeader(icon = Icons.Filled.DarkMode, title = context.getString(R.string.settings_appearance))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            AppThemeMode.entries.forEach { mode ->
                                val selected = settings.themeMode == mode
                                FilterChip(
                                    selected = selected,
                                    onClick = { onUpdateSettings(settings.copy(themeMode = mode)) },
                                    label = { Text(mode.label) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        containerColor = extended.chipUnselected,
                                        selectedContainerColor = MaterialTheme.colorScheme.primary,
                                        selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                    ),
                                    border = FilterChipDefaults.filterChipBorder(
                                        enabled = true,
                                        selected = selected,
                                        borderColor = extended.divider,
                                        selectedBorderColor = extended.gold
                                    )
                                )
                            }
                        }
                    }

                    HorizontalDivider(color = extended.divider.copy(alpha = 0.5f))

                    // Font size (Small / Medium / Large)
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        SettingHeader(icon = Icons.Filled.FormatSize, title = context.getString(R.string.settings_font_size))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            FontSizeOption.entries.forEach { option ->
                                val selected = settings.fontSize == option
                                FilterChip(
                                    selected = selected,
                                    onClick = { onUpdateSettings(settings.copy(fontSize = option)) },
                                    label = { Text(option.label) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        containerColor = extended.chipUnselected,
                                        selectedContainerColor = MaterialTheme.colorScheme.primary,
                                        selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                    ),
                                    border = FilterChipDefaults.filterChipBorder(
                                        enabled = true,
                                        selected = selected,
                                        borderColor = extended.divider,
                                        selectedBorderColor = extended.gold
                                    )
                                )
                            }
                        }
                    }

                    HorizontalDivider(color = extended.divider.copy(alpha = 0.5f))

                    // Notifications toggle
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Notifications,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(20.dp)
                            )
                            Column {
                                Text(
                                    text = context.getString(R.string.settings_notifications),
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = if (settings.notificationsEnabled) {
                                        "Daily heritage fact reminders on"
                                    } else {
                                        "Reminders paused"
                                    },
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        Switch(
                            checked = settings.notificationsEnabled,
                            onCheckedChange = { enabled ->
                                onUpdateSettings(settings.copy(notificationsEnabled = enabled))
                            },
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = MaterialTheme.colorScheme.onPrimary,
                                checkedTrackColor = MaterialTheme.colorScheme.primary
                            )
                        )
                    }

                    HorizontalDivider(color = extended.divider.copy(alpha = 0.5f))

                    // Language selector (all world languages)
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        SettingHeader(
                            icon = Icons.Filled.Language,
                            title = "${context.getString(R.string.settings_language)} (${allLanguages.size})"
                        )
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { showLanguagePicker = true },
                            shape = MaterialTheme.shapes.medium,
                            color = extended.chipUnselected,
                            border = BorderStroke(1.dp, extended.gold.copy(alpha = 0.55f))
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 14.dp, vertical = 12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column {
                                    Text(
                                        text = "${activeLanguage.nativeName} (${activeLanguage.englishName})",
                                        style = MaterialTheme.typography.titleSmall,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = "Code: ${activeLanguage.code.uppercase()}${if (activeLanguage.isRtl) " • RTL" else ""} • Tap to search all languages",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                    contentDescription = "Choose language",
                                    tint = extended.gold,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }

                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(WorldLanguages.featured, key = { it.code }) { lang ->
                                val selected = settings.languageCode.equals(lang.code, ignoreCase = true)
                                FilterChip(
                                    selected = selected,
                                    onClick = { onUpdateSettings(settings.copy(languageCode = lang.code)) },
                                    label = { Text(lang.nativeName) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        containerColor = extended.chipUnselected,
                                        selectedContainerColor = MaterialTheme.colorScheme.primary,
                                        selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                    ),
                                    border = FilterChipDefaults.filterChipBorder(
                                        enabled = true,
                                        selected = selected,
                                        borderColor = extended.divider,
                                        selectedBorderColor = extended.gold
                                    )
                                )
                            }
                        }
                    }

                    HorizontalDivider(color = extended.divider.copy(alpha = 0.5f))

                    // Clear saved data action
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        OutlinedButton(
                            onClick = { showClearConfirm = true },
                            modifier = Modifier.fillMaxWidth(),
                            shape = MaterialTheme.shapes.medium,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.error.copy(alpha = 0.6f)),
                            colors = ButtonDefaults.outlinedButtonColors(
                                contentColor = MaterialTheme.colorScheme.error
                            )
                        ) {
                            Icon(
                                imageVector = Icons.Filled.DeleteForever,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = context.getString(R.string.settings_clear_data),
                                style = MaterialTheme.typography.labelLarge
                            )
                        }
                        if (dataClearedNote) {
                            Text(
                                text = "Saved folk arts, explored progress, and quiz score have been cleared.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }
        }

        // App Information Card
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.large,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, extended.divider.copy(alpha = 0.75f))
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Info,
                            contentDescription = null,
                            tint = extended.gold
                        )
                        Text(
                            text = "App Information",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    AppInfoRow("App Name", "ARTEVA — Folk Arts & Heritage")
                    HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp), color = extended.divider.copy(alpha = 0.5f))
                    AppInfoRow("Version", "1.0.0")
                    HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp), color = extended.divider.copy(alpha = 0.5f))
                    AppInfoRow("Package ID", "com.arteva.folkarts")
                    HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp), color = extended.divider.copy(alpha = 0.5f))
                    AppInfoRow("Built With", "Kotlin • Jetpack Compose • Material 3")
                    HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp), color = extended.divider.copy(alpha = 0.5f))
                    AppInfoRow("Storage", "Offline-first (SharedPreferences)")

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "Celebrating India’s living folk traditions, Tamil Nadu performing arts, and handcrafted heritage in a curated offline gallery.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        item { Spacer(modifier = Modifier.height(8.dp)) }
    }

    if (showLanguagePicker) {
        var langQuery by remember { mutableStateOf("") }
        val filteredLanguages = remember(langQuery, allLanguages) {
            val q = langQuery.trim()
            if (q.isEmpty()) allLanguages
            else allLanguages.filter {
                it.englishName.contains(q, ignoreCase = true) ||
                    it.nativeName.contains(q, ignoreCase = true) ||
                    it.code.contains(q, ignoreCase = true)
            }
        }

        AlertDialog(
            onDismissRequest = { showLanguagePicker = false },
            containerColor = MaterialTheme.colorScheme.surface,
            title = {
                Text(
                    text = "Select Language (${allLanguages.size})",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
            },
            text = {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 380.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedTextField(
                        value = langQuery,
                        onValueChange = { langQuery = it },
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
                            if (langQuery.isNotEmpty()) {
                                IconButton(onClick = { langQuery = "" }) {
                                    Icon(
                                        imageVector = Icons.Filled.Close,
                                        contentDescription = "Clear"
                                    )
                                }
                            }
                        },
                        placeholder = { Text("Search language or code...") },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = extended.gold,
                            unfocusedBorderColor = extended.divider
                        )
                    )

                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        items(filteredLanguages, key = { it.code }) { lang ->
                            val isSelected = lang.code.equals(settings.languageCode, ignoreCase = true)
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        onUpdateSettings(settings.copy(languageCode = lang.code))
                                        showLanguagePicker = false
                                    },
                                shape = MaterialTheme.shapes.small,
                                color = if (isSelected) extended.goldContainer else Color.Transparent
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 12.dp, vertical = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = lang.nativeName,
                                            style = MaterialTheme.typography.titleSmall,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        Text(
                                            text = "${lang.englishName} • ${lang.code.uppercase()}${if (lang.isRtl) " • RTL" else ""}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                    if (isSelected) {
                                        Icon(
                                            imageVector = Icons.Filled.Check,
                                            contentDescription = "Selected",
                                            tint = MaterialTheme.colorScheme.primary
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showLanguagePicker = false }) {
                    Text("Close")
                }
            }
        )
    }

    if (showClearConfirm) {
        AlertDialog(
            onDismissRequest = { showClearConfirm = false },
            containerColor = MaterialTheme.colorScheme.surface,
            title = {
                Text(
                    text = "Clear Saved Data?",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
            },
            text = {
                Text(
                    text = "This will remove all bookmarked folk arts, your explored traditions progress, and your best quiz score from this device.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            },
            dismissButton = {
                TextButton(onClick = { showClearConfirm = false }) {
                    Text("Cancel")
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        onClearAllData()
                        dataClearedNote = true
                        showClearConfirm = false
                    }
                ) {
                    Text(
                        text = "Clear Data",
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
        )
    }
}

@Composable
private fun SettingHeader(
    icon: ImageVector,
    title: String
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(18.dp)
        )
        Text(
            text = title,
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

@Composable
private fun ProfileMetricTile(
    icon: ImageVector,
    value: String,
    label: String,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val extended = ArtevaThemeTokens.extendedColors
    Surface(
        modifier = modifier,
        shape = MaterialTheme.shapes.large,
        color = extended.goldContainer,
        border = BorderStroke(1.dp, extended.gold.copy(alpha = 0.45f))
    ) {
        Column(
            modifier = Modifier.padding(vertical = 14.dp, horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(3.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(18.dp)
            )
            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun QuickShortcutCard(
    icon: ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val extended = ArtevaThemeTokens.extendedColors
    Card(
        modifier = modifier.clickable(onClick = onClick),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, extended.divider.copy(alpha = 0.7f))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(MaterialTheme.shapes.small)
                    .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.12f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(18.dp)
                )
            }
            Spacer(modifier = Modifier.width(10.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = null,
                tint = extended.gold,
                modifier = Modifier.size(16.dp)
            )
        }
    }
}

@Composable
private fun AppInfoRow(
    label: String,
    value: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = value,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}
