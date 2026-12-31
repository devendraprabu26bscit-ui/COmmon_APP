package com.arteva.folkarts

import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import java.util.Locale
import com.arteva.folkarts.data.AppThemeMode
import com.arteva.folkarts.data.ArtevaSettings
import com.arteva.folkarts.data.SettingsStore
import com.arteva.folkarts.ui.ArtevaApp
import com.arteva.folkarts.ui.ArtevaOnboardingScreen
import com.arteva.folkarts.ui.ArtevaSplashScreen
import com.arteva.folkarts.ui.theme.ArtevaTheme

private enum class AppStage {
    SPLASH,
    ONBOARDING,
    HOME
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val settingsStore = remember { SettingsStore(applicationContext) }
            var settings by remember { mutableStateOf(settingsStore.load()) }

            val isDarkTheme = when (settings.themeMode) {
                AppThemeMode.LIGHT -> false
                AppThemeMode.DARK -> true
                AppThemeMode.SYSTEM -> isSystemInDarkTheme()
            }

            val updateSettings: (ArtevaSettings) -> Unit = { updated ->
                settings = updated
                settingsStore.save(updated)
            }

            val layoutDirection = if (settings.language.isRtl) {
                LayoutDirection.Rtl
            } else {
                LayoutDirection.Ltr
            }
            val baseContext = LocalContext.current
            val targetLocale = remember(settings.language.code) {
                Locale.forLanguageTag(settings.language.code)
            }
            val localizedConfig = remember(targetLocale, baseContext) {
                Configuration(baseContext.resources.configuration).apply {
                    setLocale(targetLocale)
                    setLayoutDirection(targetLocale)
                }
            }
            val localizedContext = remember(localizedConfig, baseContext) {
                baseContext.createConfigurationContext(localizedConfig)
            }

            LaunchedEffect(targetLocale) {
                Locale.setDefault(targetLocale)
            }

            ArtevaTheme(
                darkTheme = isDarkTheme,
                fontScale = settings.fontSize.scale
            ) {
                CompositionLocalProvider(
                    LocalLayoutDirection provides layoutDirection,
                    LocalContext provides localizedContext,
                    LocalConfiguration provides localizedConfig
                ) {
                    var stage by rememberSaveable { mutableStateOf(AppStage.SPLASH) }

                    AnimatedContent(
                        targetState = stage,
                        transitionSpec = {
                            (fadeIn(animationSpec = tween(520, easing = FastOutSlowInEasing)) +
                                scaleIn(
                                    initialScale = 0.96f,
                                    animationSpec = tween(520, easing = FastOutSlowInEasing)
                                ))
                                .togetherWith(
                                    fadeOut(animationSpec = tween(380, easing = FastOutSlowInEasing)) +
                                        scaleOut(
                                            targetScale = 1.04f,
                                            animationSpec = tween(380, easing = FastOutSlowInEasing)
                                        )
                                )
                        },
                        label = "appStageTransition"
                    ) { currentStage ->
                        when (currentStage) {
                            AppStage.SPLASH -> ArtevaSplashScreen(
                                onFinished = { stage = AppStage.ONBOARDING }
                            )

                            AppStage.ONBOARDING -> ArtevaOnboardingScreen(
                                onComplete = { stage = AppStage.HOME }
                            )

                            AppStage.HOME -> ArtevaApp(
                                settings = settings,
                                onUpdateSettings = updateSettings
                            )
                        }
                    }
                }
            }
        }
    }
}
