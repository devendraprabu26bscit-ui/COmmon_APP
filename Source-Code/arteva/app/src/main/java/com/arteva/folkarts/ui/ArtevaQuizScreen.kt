package com.arteva.folkarts.ui

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.arteva.folkarts.R
import com.arteva.folkarts.ui.theme.ArtevaSpacing
import com.arteva.folkarts.ui.theme.ArtevaThemeTokens
import com.arteva.folkarts.ui.theme.ResponsiveContainer
import com.arteva.folkarts.ui.theme.appString

private data class QuizQuestion(
    val topic: String,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)

private val folkArtQuizQuestions = listOf(
    QuizQuestion(
        topic = "MADHUBANI • BIHAR",
        question = "Which traditional folk art uses double-lined lotus ponds, peacocks, and fine hatching (kachni)?",
        options = listOf("Warli", "Madhubani", "Dhokra", "Channapatna"),
        correctIndex = 1,
        explanation = "Madhubani (Mithila) art from Bihar fills every space with double-outlined natural motifs painted with bamboo nibs and plant dyes."
    ),
    QuizQuestion(
        topic = "KOLAM • TAMIL NADU",
        question = "What is the traditional dry material used to draw dawn Kolam designs around dot grids?",
        options = listOf("Oil paint", "Dry rice flour", "Acrylic paste", "Coloured wax"),
        correctIndex = 1,
        explanation = "Dry rice flour lets Kolam stay eco-friendly and act as a gentle daily offering for ants and small birds."
    ),
    QuizQuestion(
        topic = "WARLI • MAHARASHTRA",
        question = "Which three basic geometric shapes form the visual language of Warli painting?",
        options = listOf(
            "Circle, triangle, square",
            "Star, hexagon, oval",
            "Spiral, cube, pyramid",
            "Pentagon, arc, wave"
        ),
        correctIndex = 0,
        explanation = "Circles represent the sun and moon, triangles depict mountains and trees, and squares symbolize sacred land enclosures."
    ),
    QuizQuestion(
        topic = "DHOKRA • ODISHA & BASTAR",
        question = "Why is every Dhokra lost-wax brass figurine completely unique?",
        options = listOf(
            "It is painted underwater",
            "Its clay mold is broken open after casting",
            "Only one artisan can touch it",
            "It melts in sunlight"
        ),
        correctIndex = 1,
        explanation = "In cire perdue (lost-wax) casting, the outer river-clay mold must be broken to reveal the cooled brass sculpture."
    ),
    QuizQuestion(
        topic = "KALAMKARI • ANDHRA PRADESH",
        question = "What does the word 'kalam' in Kalamkari refer to?",
        options = listOf("A clay pot", "A bamboo pen", "A wooden drum", "A brass lamp"),
        correctIndex = 1,
        explanation = "Kalamkari combines 'kalam' (pen) and 'kari' (craftsmanship), referring to hand-painted natural-dye cotton textiles."
    ),
    QuizQuestion(
        topic = "THERUKOOTHU • TAMIL NADU",
        question = "What is the ornate mirror-decorated golden crown worn by Therukoothu performers called?",
        options = listOf("Pulli", "Kireedam", "Karagam", "Parai"),
        correctIndex = 1,
        explanation = "Therukoothu street-theatre performers wear towering kireedam crowns and vivid mineral face paint during overnight epics."
    ),
    QuizQuestion(
        topic = "KARAGATTAM • TAMIL NADU",
        question = "What do Karagattam dancers balance gracefully on their heads during performances?",
        options = listOf("A wooden scroll", "A silk umbrella", "A decorated brass or clay pot", "A bamboo flute"),
        correctIndex = 2,
        explanation = "Performers balance a flower-crowned karagam pot topped with a parrot finial during Mariamman temple festivals."
    ),
    QuizQuestion(
        topic = "THAPPATTAM • TAMIL NADU",
        question = "Which circular wooden frame drum gives Thappattam its energetic rhythm?",
        options = listOf("Parai", "Sitar", "Veena", "Bansuri"),
        correctIndex = 0,
        explanation = "The circular parai drum is one of Tamil Nadu's oldest percussion instruments, played with slender sticks in group dances."
    )
)

@Composable
fun QuizPreviewCard(
    onStartQuiz: () -> Unit
) {
    val context = LocalContext.current
    val extended = ArtevaThemeTokens.extendedColors
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onStartQuiz),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(
                        colors = listOf(extended.heroStart, extended.heroEnd)
                    )
                )
                .padding(18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(46.dp)
                    .clip(MaterialTheme.shapes.medium)
                    .background(Color.White.copy(alpha = 0.16f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Filled.Quiz,
                    contentDescription = null,
                    tint = Color(0xFFFFF4D6),
                    modifier = Modifier.size(24.dp)
                )
            }
            Spacer(modifier = Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "TEST YOUR KNOWLEDGE",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color(0xFFF3D89A)
                )
                Text(
                    text = appString(R.string.section_quiz),
                    style = MaterialTheme.typography.titleMedium,
                    color = Color(0xFFFFFBF2)
                )
                Text(
                    text = "${folkArtQuizQuestions.size} quick multiple-choice questions",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFFF6E8D5)
                )
            }
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = "Start Quiz",
                tint = Color(0xFFFFF4D6)
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ArtevaQuizScreen(
    onBack: () -> Unit,
    onQuizComplete: (score: Int, total: Int) -> Unit = { _, _ -> }
) {
    val context = LocalContext.current
    val extended = ArtevaThemeTokens.extendedColors
    val questions = remember { folkArtQuizQuestions }
    var currentIndex by rememberSaveable { mutableIntStateOf(0) }
    var selectedOption by rememberSaveable { mutableStateOf<Int?>(null) }
    var score by rememberSaveable { mutableIntStateOf(0) }
    var isFinished by rememberSaveable { mutableStateOf(false) }

    val resetQuiz = {
        currentIndex = 0
        selectedOption = null
        score = 0
        isFinished = false
    }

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
                            text = "Folk Art Quiz",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Text(
                            text = if (isFinished) "QUIZ RESULTS" else "QUESTION ${currentIndex + 1} OF ${questions.size}",
                            style = MaterialTheme.typography.labelSmall,
                            color = extended.gold
                        )
                    }
                },
                actions = {
                    if (!isFinished) {
                        Surface(
                            shape = CircleShape,
                            color = extended.goldContainer,
                            border = BorderStroke(1.dp, extended.gold.copy(alpha = 0.5f)),
                            modifier = Modifier.padding(end = 12.dp)
                        ) {
                            Text(
                                text = "SCORE $score",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                            )
                        }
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
        if (isFinished) {
            QuizResultContent(
                score = score,
                total = questions.size,
                onRetry = resetQuiz,
                onDone = onBack,
                modifier = Modifier.fillMaxSize()
            )
        } else {
            val question = questions[currentIndex]
            val hasAnswered = selectedOption != null
            val progress = (currentIndex + 1).toFloat() / questions.size.toFloat()

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(horizontal = ArtevaSpacing.lg, vertical = ArtevaSpacing.md),
                verticalArrangement = Arrangement.spacedBy(ArtevaSpacing.lg)
            ) {
                // Progress bar
                item {
                    LinearProgressIndicator(
                        progress = { progress },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(CircleShape),
                        color = extended.gold,
                        trackColor = extended.divider.copy(alpha = 0.45f),
                        strokeCap = StrokeCap.Round
                    )
                }

                // Question card
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = MaterialTheme.shapes.large,
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, extended.divider.copy(alpha = 0.75f)),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(20.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = extended.goldContainer,
                                border = BorderStroke(1.dp, extended.gold.copy(alpha = 0.45f))
                            ) {
                                Text(
                                    text = question.topic,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                                )
                            }
                            Text(
                                text = question.question,
                                style = MaterialTheme.typography.headlineSmall,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                        }
                    }
                }

                // Multiple choice options
                items(question.options.size) { index ->
                    val optionText = question.options[index]
                    val isSelected = selectedOption == index
                    val isCorrect = index == question.correctIndex

                    val containerColor = when {
                        !hasAnswered -> MaterialTheme.colorScheme.surface
                        isCorrect -> Color(0xFFD9EDE5)
                        isSelected && !isCorrect -> Color(0xFFF9DDD7)
                        else -> MaterialTheme.colorScheme.surface
                    }
                    val borderColor = when {
                        !hasAnswered -> extended.divider
                        isCorrect -> Color(0xFF2D5E4E)
                        isSelected && !isCorrect -> Color(0xFFA62E2E)
                        else -> extended.divider.copy(alpha = 0.5f)
                    }
                    val labelColor = when {
                        !hasAnswered -> MaterialTheme.colorScheme.onSurface
                        isCorrect -> Color(0xFF173D31)
                        isSelected && !isCorrect -> Color(0xFF6B1818)
                        else -> MaterialTheme.colorScheme.onSurfaceVariant
                    }

                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(enabled = !hasAnswered) {
                                selectedOption = index
                                if (index == question.correctIndex) {
                                    score += 1
                                }
                            },
                        shape = MaterialTheme.shapes.medium,
                        color = containerColor,
                        border = BorderStroke(
                            width = if (hasAnswered && (isCorrect || isSelected)) 1.8.dp else 1.dp,
                            color = borderColor
                        )
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(30.dp)
                                    .clip(CircleShape)
                                    .background(
                                        if (hasAnswered && isCorrect) Color(0xFF2D5E4E)
                                        else if (hasAnswered && isSelected) Color(0xFFA62E2E)
                                        else extended.goldContainer
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "${'A' + index}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = if (hasAnswered && (isCorrect || isSelected)) Color.White else MaterialTheme.colorScheme.primary
                                )
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Text(
                                text = optionText,
                                style = MaterialTheme.typography.bodyLarge,
                                color = labelColor,
                                fontWeight = if (hasAnswered && (isCorrect || isSelected)) FontWeight.SemiBold else FontWeight.Normal,
                                modifier = Modifier.weight(1f)
                            )
                            if (hasAnswered && isCorrect) {
                                Icon(
                                    imageVector = Icons.Filled.CheckCircle,
                                    contentDescription = "Correct",
                                    tint = Color(0xFF2D5E4E)
                                )
                            } else if (hasAnswered && isSelected && !isCorrect) {
                                Icon(
                                    imageVector = Icons.Filled.Cancel,
                                    contentDescription = "Incorrect",
                                    tint = Color(0xFFA62E2E)
                                )
                            }
                        }
                    }
                }

                // Explanation banner after answering
                item {
                    AnimatedVisibility(visible = hasAnswered) {
                        Surface(
                            shape = MaterialTheme.shapes.medium,
                            color = extended.goldContainer,
                            border = BorderStroke(1.dp, extended.gold.copy(alpha = 0.5f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = if (selectedOption == question.correctIndex) "CORRECT!" else "GOOD TO KNOW",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (selectedOption == question.correctIndex) Color(0xFF2D5E4E) else MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = question.explanation,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onBackground
                                )
                            }
                        }
                    }
                }

                // Next / View Results CTA
                item {
                    if (hasAnswered) {
                        Button(
                            onClick = {
                                if (currentIndex == questions.lastIndex) {
                                    isFinished = true
                                    onQuizComplete(score, questions.size)
                                } else {
                                    currentIndex += 1
                                    selectedOption = null
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(54.dp),
                            shape = MaterialTheme.shapes.medium,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.primary,
                                contentColor = MaterialTheme.colorScheme.onPrimary
                            )
                        ) {
                            Text(
                                text = if (currentIndex == questions.lastIndex) "View Result" else "Next Question",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.SemiBold
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }
            }
        }
        }
    }
}

@Composable
private fun QuizResultContent(
    score: Int,
    total: Int,
    onRetry: () -> Unit,
    onDone: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val extended = ArtevaThemeTokens.extendedColors
    val percent = if (total > 0) (score * 100) / total else 0
    val missed = total - score

    val (badgeTitle, message) = when {
        percent >= 85 -> "Heritage Master" to "Outstanding! You know India’s living folk arts and Tamil Nadu traditions deeply."
        percent >= 60 -> "Culture Enthusiast" to "Great job! You have a strong eye for regional crafts, stories, and performances."
        percent >= 40 -> "Curious Explorer" to "Nice start! Visit the Learning Guide to uncover a few more surprising traditions."
        else -> "Rising Apprentice" to "Every artisan starts somewhere. Explore the stories and try the quiz again!"
    }

    Column(
        modifier = modifier
            .padding(horizontal = 24.dp, vertical = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Ornamental score ring
        Box(
            modifier = Modifier.size(172.dp),
            contentAlignment = Alignment.Center
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val strokeWidth = 12.dp.toPx()
                val radius = (size.minDimension - strokeWidth) / 2f
                val center = Offset(size.width / 2f, size.height / 2f)
                drawCircle(
                    color = extended.goldContainer,
                    radius = radius - strokeWidth * 0.4f,
                    center = center
                )
                drawArc(
                    color = extended.divider.copy(alpha = 0.5f),
                    startAngle = 0f,
                    sweepAngle = 360f,
                    useCenter = false,
                    style = Stroke(width = strokeWidth)
                )
                drawArc(
                    color = extended.gold,
                    startAngle = -90f,
                    sweepAngle = 360f * (percent / 100f),
                    useCenter = false,
                    style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
                )
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(
                    imageVector = Icons.Filled.EmojiEvents,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(28.dp)
                )
                Text(
                    text = "$score / $total",
                    style = MaterialTheme.typography.displaySmall,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "$percent%",
                    style = MaterialTheme.typography.labelLarge,
                    color = extended.gold
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = badgeTitle,
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.onBackground,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = message,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            ResultStatCard("CORRECT", "$score", Color(0xFF2D5E4E), Modifier.weight(1f))
            ResultStatCard("MISSED", "$missed", MaterialTheme.colorScheme.primary, Modifier.weight(1f))
            ResultStatCard("ACCURACY", "$percent%", extended.gold, Modifier.weight(1f))
        }

        Spacer(modifier = Modifier.height(28.dp))

        Button(
            onClick = onRetry,
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            shape = MaterialTheme.shapes.medium,
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            )
        ) {
            Icon(imageVector = Icons.Filled.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text("Try Again", style = MaterialTheme.typography.titleSmall)
        }

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedButton(
            onClick = onDone,
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            shape = MaterialTheme.shapes.medium,
            border = BorderStroke(1.dp, extended.divider)
        ) {
            Text(
                text = "Back to Home",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onBackground
            )
        }
    }
}

@Composable
private fun ResultStatCard(
    label: String,
    value: String,
    valueColor: Color,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val extended = ArtevaThemeTokens.extendedColors
    Surface(
        modifier = modifier,
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, extended.divider.copy(alpha = 0.7f))
    ) {
        Column(
            modifier = Modifier.padding(vertical = 14.dp, horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.headlineSmall,
                color = valueColor
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
