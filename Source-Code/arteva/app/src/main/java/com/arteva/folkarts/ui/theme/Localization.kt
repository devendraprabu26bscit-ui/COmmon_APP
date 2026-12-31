package com.arteva.folkarts.ui.theme

import android.content.res.Resources
import androidx.annotation.StringRes
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.platform.LocalContext

/**
 * Provides localized Android [Resources] for the currently selected app language
 * without replacing [LocalContext] (keeping the real Activity context intact for
 * BackHandler, dialogs, SharedPreferences, and startActivity intents).
 */
val LocalAppResources = staticCompositionLocalOf<Resources?> { null }

@Composable
@ReadOnlyComposable
fun appString(@StringRes id: Int): String {
    val resources = LocalAppResources.current ?: LocalContext.current.resources
    return resources.getString(id)
}
