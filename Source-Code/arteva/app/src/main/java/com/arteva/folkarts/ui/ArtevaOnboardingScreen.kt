package com.arteva.folkarts.ui

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedIconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.arteva.folkarts.ui.theme.ArtevaThemeTokens
import kotlinx.coroutines.launch

private data class OnboardingPageData(
    val eyebrow: String,
    val title: String,
    val description: String,
    val accentStart: Color,
    val accentEnd: Color,
    val artworkType: Int
)

private val onboardingPages = listOf(
    OnboardingPageData(
        eyebrow = "01 • FOLK ARTS",
        title = "Living Stories in Every Stroke",
        description = "Folk art turns everyday life—harvests, songs, rituals, and nature—into expressive murals, textiles, pottery, and cast metal shaped by hand.",
        accentStart = Color(0xFFB84A2F),
        accentEnd = Color(0xFF7A2D19),
        artworkType = 0
    ),
    OnboardingPageData(
        eyebrow = "02 • CULTURAL HERITAGE",
        title = "Wisdom Across Generations",
        description = "Each region carries centuries-old pigments, symbols, and craft lineages—preserving community identity and timeless stories through art.",
        accentStart = Color(0xFF7A4E2D),
        accentEnd = Color(0xFF3E2616),
        artworkType = 1
    ),
    OnboardingPageData(
        eyebrow = "03 • DISCOVER TRADITIONS",
        title = "Explore Traditional Art Forms",
        description = "Browse crafts by medium or region, learn their origins, and bookmark your favorite heritage pieces to build your personal collection.",
        accentStart = Color(0xFF9A6C17),
        accentEnd = Color(0xFF4F340B),
        artworkType = 2
    )
)

@Composable
fun ArtevaOnboardingScreen(
    onComplete: () -> Unit
) {
    val extended = ArtevaThemeTokens.extendedColors
    val pagerState = rememberPagerState(pageCount = { onboardingPages.size })
    val scope = rememberCoroutineScope()
    val isLastPage = pagerState.currentPage == onboardingPages.lastIndex

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = 24.dp, vertical = 16.dp)
    ) {
        // Top bar: brand mark & Skip action
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "ARTEVA",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground
            )
            if (!isLastPage) {
                TextButton(onClick = onComplete) {
                    Text(
                        text = "Skip",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            } else {
                Spacer(modifier = Modifier.height(48.dp))
            }
        }

        // Swipeable onboarding content
        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) { pageIndex ->
            val page = onboardingPages[pageIndex]
            OnboardingPageContent(page = page)
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Animated page indicator dots
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            repeat(onboardingPages.size) { index ->
                val isSelected = pagerState.currentPage == index
                val width by animateDpAsState(
                    targetValue = if (isSelected) 28.dp else 8.dp,
                    animationSpec = tween(300, easing = FastOutSlowInEasing),
                    label = "indicatorWidth"
                )
                val color by animateColorAsState(
                    targetValue = if (isSelected) extended.gold else extended.divider,
                    animationSpec = tween(300),
                    label = "indicatorColor"
                )
                Box(
                    modifier = Modifier
                        .padding(horizontal = 4.dp)
                        .height(8.dp)
                        .width(width)
                        .clip(CircleShape)
                        .background(color)
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Navigation controls: Back + Next / Get Started
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (pagerState.currentPage > 0) {
                OutlinedIconButton(
                    onClick = {
                        scope.launch {
                            pagerState.animateScrollToPage(pagerState.currentPage - 1)
                        }
                    },
                    modifier = Modifier.size(54.dp),
                    shape = MaterialTheme.shapes.medium,
                    border = BorderStroke(1.dp, extended.divider)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Previous",
                        tint = MaterialTheme.colorScheme.onBackground
                    )
                }
            }

            Button(
                onClick = {
                    if (isLastPage) {
                        onComplete()
                    } else {
                        scope.launch {
                            pagerState.animateScrollToPage(pagerState.currentPage + 1)
                        }
                    }
                },
                modifier = Modifier
                    .weight(1f)
                    .height(54.dp),
                shape = MaterialTheme.shapes.medium,
                contentPadding = PaddingValues(horizontal = 24.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                )
            ) {
                AnimatedContent(
                    targetState = isLastPage,
                    transitionSpec = {
                        fadeIn(tween(220)) togetherWith fadeOut(tween(180))
                    },
                    label = "ctaLabel"
                ) { last ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = if (last) "Get Started" else "Next",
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

@Composable
private fun OnboardingPageContent(page: OnboardingPageData) {
    val extended = ArtevaThemeTokens.extendedColors

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Cultural artwork card
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(290.dp)
                .clip(MaterialTheme.shapes.extraLarge)
                .background(
                    Brush.linearGradient(
                        colors = listOf(page.accentStart, page.accentEnd)
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            CulturalArtwork(
                artworkType = page.artworkType,
                goldColor = Color(0xFFF2D28B),
                creamColor = Color(0xFFFFF6E6)
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        Surface(
            color = extended.goldContainer,
            shape = CircleShape,
            border = BorderStroke(1.dp, extended.gold.copy(alpha = 0.45f))
        ) {
            Text(
                text = page.eyebrow,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = page.title,
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.onBackground,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = page.description,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 8.dp)
        )
    }
}

@Composable
private fun CulturalArtwork(
    artworkType: Int,
    goldColor: Color,
    creamColor: Color
) {
    Canvas(modifier = Modifier.size(220.dp)) {
        val cx = size.width / 2f
        val cy = size.height / 2f
        val r = size.minDimension * 0.42f

        when (artworkType) {
            0 -> {
                // Folk Arts: Warli-inspired concentric diamond & petal motif
                drawCircle(
                    color = creamColor.copy(alpha = 0.14f),
                    radius = r * 1.15f,
                    center = Offset(cx, cy)
                )
                drawCircle(
                    color = goldColor.copy(alpha = 0.45f),
                    radius = r,
                    center = Offset(cx, cy),
                    style = Stroke(width = 2.dp.toPx())
                )
                val count = 8
                for (i in 0 until count) {
                    rotate(degrees = i * (360f / count), pivot = Offset(cx, cy)) {
                        val tri = Path().apply {
                            moveTo(cx, cy - r * 0.92f)
                            lineTo(cx - r * 0.14f, cy - r * 0.56f)
                            lineTo(cx + r * 0.14f, cy - r * 0.56f)
                            close()
                        }
                        drawPath(tri, color = creamColor.copy(alpha = 0.9f))
                    }
                }
                val centerDiamond = Path().apply {
                    moveTo(cx, cy - r * 0.42f)
                    lineTo(cx + r * 0.42f, cy)
                    lineTo(cx, cy + r * 0.42f)
                    lineTo(cx - r * 0.42f, cy)
                    close()
                }
                drawPath(centerDiamond, color = goldColor)
                drawCircle(color = creamColor, radius = r * 0.14f, center = Offset(cx, cy))
            }

            1 -> {
                // Cultural Heritage: Layered temple arch & woven frame
                val archWidth = r * 1.5f
                val archHeight = r * 1.7f
                drawArc(
                    color = goldColor.copy(alpha = 0.7f),
                    startAngle = 180f,
                    sweepAngle = 180f,
                    useCenter = false,
                    topLeft = Offset(cx - archWidth / 2f, cy - archHeight / 2f),
                    size = Size(archWidth, archHeight * 0.7f),
                    style = Stroke(width = 2.5.dp.toPx())
                )
                drawArc(
                    color = creamColor.copy(alpha = 0.85f),
                    startAngle = 180f,
                    sweepAngle = 180f,
                    useCenter = false,
                    topLeft = Offset(cx - r * 0.55f, cy - r * 0.55f),
                    size = Size(r * 1.1f, r * 1.1f),
                    style = Stroke(width = 2.dp.toPx())
                )
                drawLine(
                    color = goldColor.copy(alpha = 0.55f),
                    start = Offset(cx - archWidth / 2f, cy + r * 0.48f),
                    end = Offset(cx + archWidth / 2f, cy + r * 0.48f),
                    strokeWidth = 2.dp.toPx()
                )
                drawLine(
                    color = creamColor.copy(alpha = 0.45f),
                    start = Offset(cx - r * 0.6f, cy + r * 0.65f),
                    end = Offset(cx + r * 0.6f, cy + r * 0.65f),
                    strokeWidth = 1.5.dp.toPx()
                )
                drawCircle(
                    color = goldColor,
                    radius = r * 0.24f,
                    center = Offset(cx, cy + r * 0.06f)
                )
                drawCircle(
                    color = creamColor,
                    radius = r * 0.11f,
                    center = Offset(cx, cy + r * 0.06f)
                )
            }

            else -> {
                // Discover Traditions: Radiant artisan compass / sunburst
                drawCircle(
                    color = creamColor.copy(alpha = 0.16f),
                    radius = r * 1.1f,
                    center = Offset(cx, cy)
                )
                drawCircle(
                    color = goldColor.copy(alpha = 0.55f),
                    radius = r * 0.96f,
                    center = Offset(cx, cy),
                    style = Stroke(width = 1.8.dp.toPx())
                )
                for (i in 0 until 4) {
                    rotate(degrees = i * 90f, pivot = Offset(cx, cy)) {
                        val ray = Path().apply {
                            moveTo(cx, cy - r * 0.90f)
                            lineTo(cx - r * 0.12f, cy)
                            lineTo(cx + r * 0.12f, cy)
                            close()
                        }
                        drawPath(ray, color = if (i % 2 == 0) creamColor else goldColor)
                    }
                }
                for (i in 0 until 4) {
                    rotate(degrees = 45f + i * 90f, pivot = Offset(cx, cy)) {
                        val smallRay = Path().apply {
                            moveTo(cx, cy - r * 0.58f)
                            lineTo(cx - r * 0.08f, cy)
                            lineTo(cx + r * 0.08f, cy)
                            close()
                        }
                        drawPath(smallRay, color = goldColor.copy(alpha = 0.72f))
                    }
                }
                drawCircle(color = Color(0xFF3E2616), radius = r * 0.16f, center = Offset(cx, cy))
                drawCircle(color = goldColor, radius = r * 0.08f, center = Offset(cx, cy))
            }
        }
    }
}
