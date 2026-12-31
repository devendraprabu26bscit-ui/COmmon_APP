package com.arteva.folkarts.ui

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.arteva.folkarts.ui.theme.ArtevaThemeTokens
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun ArtevaSplashScreen(
    onFinished: () -> Unit
) {
    val extended = ArtevaThemeTokens.extendedColors

    val logoScale = remember { Animatable(0.55f) }
    val logoAlpha = remember { Animatable(0f) }
    val titleAlpha = remember { Animatable(0f) }
    val titleOffsetY = remember { Animatable(28f) }
    val dividerProgress = remember { Animatable(0f) }
    val subtitleAlpha = remember { Animatable(0f) }

    val infiniteTransition = rememberInfiniteTransition(label = "mandala")
    val ringRotation by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 18000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "ringRotation"
    )
    val glowPulse by infiniteTransition.animateFloat(
        initialValue = 0.22f,
        targetValue = 0.38f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1600, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "glowPulse"
    )

    LaunchedEffect(Unit) {
        launch {
            logoAlpha.animateTo(1f, animationSpec = tween(600, easing = FastOutSlowInEasing))
        }
        launch {
            logoScale.animateTo(
                1f,
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioMediumBouncy,
                    stiffness = Spring.StiffnessLow
                )
            )
        }
        delay(320)
        launch {
            titleAlpha.animateTo(1f, animationSpec = tween(650, easing = FastOutSlowInEasing))
        }
        launch {
            titleOffsetY.animateTo(0f, animationSpec = tween(650, easing = FastOutSlowInEasing))
        }
        delay(260)
        launch {
            dividerProgress.animateTo(1f, animationSpec = tween(550, easing = FastOutSlowInEasing))
        }
        delay(180)
        launch {
            subtitleAlpha.animateTo(1f, animationSpec = tween(600, easing = FastOutSlowInEasing))
        }
        delay(1050)
        onFinished()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        extended.heroStart,
                        Color(0xFF7D2E1A),
                        Color(0xFF2B1D14)
                    )
                )
            )
            .clickable(
                indication = null,
                interactionSource = remember { MutableInteractionSource() },
                onClick = onFinished
            ),
        contentAlignment = Alignment.Center
    ) {
        // Subtle rotating folk-art mandala rings in background
        Canvas(modifier = Modifier.fillMaxSize()) {
            val center = Offset(size.width / 2f, size.height / 2f)
            val baseRadius = size.minDimension * 0.42f

            drawCircle(
                color = extended.gold.copy(alpha = glowPulse * 0.25f),
                radius = baseRadius * 0.92f,
                center = center
            )

            rotate(degrees = ringRotation, pivot = center) {
                drawCircle(
                    color = extended.gold.copy(alpha = 0.20f),
                    radius = baseRadius * 0.85f,
                    center = center,
                    style = Stroke(width = 2.dp.toPx())
                )
                drawCircle(
                    color = Color(0xFFFFF4D6).copy(alpha = 0.10f),
                    radius = baseRadius * 1.05f,
                    center = center,
                    style = Stroke(width = 1.dp.toPx())
                )

                val petals = 12
                for (i in 0 until petals) {
                    rotate(degrees = i * (360f / petals), pivot = center) {
                        val tip = Offset(center.x, center.y - baseRadius * 0.85f)
                        drawCircle(
                            color = extended.gold.copy(alpha = 0.35f),
                            radius = 3.5.dp.toPx(),
                            center = tip
                        )
                    }
                }
            }
        }

        Column(
            modifier = Modifier
                .padding(horizontal = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Animated ARTEVA geometric diamond & lotus emblem
            Box(
                modifier = Modifier
                    .size(124.dp)
                    .graphicsLayer {
                        scaleX = logoScale.value
                        scaleY = logoScale.value
                        alpha = logoAlpha.value
                    },
                contentAlignment = Alignment.Center
            ) {
                ArtevaLogoMark(
                    goldColor = extended.gold,
                    creamColor = Color(0xFFFFF6E6),
                    deepColor = Color(0xFF2B1D14)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "ARTEVA",
                style = MaterialTheme.typography.displaySmall.copy(
                    fontSize = 40.sp,
                    letterSpacing = 6.sp,
                    fontWeight = FontWeight.Bold
                ),
                color = Color(0xFFFFF6E6),
                textAlign = TextAlign.Center,
                modifier = Modifier.graphicsLayer {
                    alpha = titleAlpha.value
                    translationY = titleOffsetY.value
                }
            )

            Spacer(modifier = Modifier.height(14.dp))

            // Expanding antique-gold ornamental divider
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.graphicsLayer {
                    scaleX = dividerProgress.value
                    alpha = dividerProgress.value
                }
            ) {
                Box(
                    modifier = Modifier
                        .width(64.dp)
                        .height(1.dp)
                        .background(extended.gold.copy(alpha = 0.85f))
                )
                Spacer(modifier = Modifier.width(10.dp))
                Box(
                    modifier = Modifier
                        .size(7.dp)
                        .graphicsLayer { rotationZ = 45f }
                        .background(extended.gold)
                )
                Spacer(modifier = Modifier.width(10.dp))
                Box(
                    modifier = Modifier
                        .width(64.dp)
                        .height(1.dp)
                        .background(extended.gold.copy(alpha = 0.85f))
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            Text(
                text = "FOLK ARTS & HERITAGE",
                style = MaterialTheme.typography.labelLarge.copy(
                    letterSpacing = 3.2.sp,
                    fontWeight = FontWeight.Medium
                ),
                color = Color(0xFFF3D89A),
                textAlign = TextAlign.Center,
                modifier = Modifier.graphicsLayer {
                    alpha = subtitleAlpha.value
                }
            )
        }
    }
}

@Composable
private fun ArtevaLogoMark(
    goldColor: Color,
    creamColor: Color,
    deepColor: Color
) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val cx = w / 2f
        val cy = h / 2f

        // Outer subtle gold halo ring
        drawCircle(
            color = goldColor.copy(alpha = 0.45f),
            radius = w * 0.48f,
            style = Stroke(width = 1.5.dp.toPx())
        )

        // Outer cream diamond
        val outerDiamond = Path().apply {
            moveTo(cx, cy - h * 0.40f)
            lineTo(cx + w * 0.32f, cy)
            lineTo(cx, cy + h * 0.40f)
            lineTo(cx - w * 0.32f, cy)
            close()
        }
        drawPath(outerDiamond, color = creamColor)

        // Middle antique gold diamond
        val midDiamond = Path().apply {
            moveTo(cx, cy - h * 0.27f)
            lineTo(cx + w * 0.21f, cy)
            lineTo(cx, cy + h * 0.27f)
            lineTo(cx - w * 0.21f, cy)
            close()
        }
        drawPath(midDiamond, color = goldColor)

        // Inner espresso center diamond
        val innerDiamond = Path().apply {
            moveTo(cx, cy - h * 0.13f)
            lineTo(cx + w * 0.10f, cy)
            lineTo(cx, cy + h * 0.13f)
            lineTo(cx - w * 0.10f, cy)
            close()
        }
        drawPath(innerDiamond, color = deepColor)

        // Subtle cardinal cream dots
        drawCircle(color = creamColor, radius = 2.6.dp.toPx(), center = Offset(cx, cy - h * 0.48f))
        drawCircle(color = creamColor, radius = 2.6.dp.toPx(), center = Offset(cx, cy + h * 0.48f))
        drawCircle(color = goldColor, radius = 2.4.dp.toPx(), center = Offset(cx - w * 0.40f, cy))
        drawCircle(color = goldColor, radius = 2.4.dp.toPx(), center = Offset(cx + w * 0.40f, cy))
    }
}
