package eu.kanade.presentation.more.settings

import android.content.res.Configuration
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import eu.kanade.domain.ui.UiPreferences
import tachiyomi.presentation.core.util.collectAsState
import uy.kohesive.injekt.Injekt
import uy.kohesive.injekt.api.get
import java.util.Locale

// KMK -->
/**
 * Shows [content] with Arabic strings when the Mihon Plus "Arabic settings only"
 * preference is enabled, without changing the app locale and without flipping
 * the layout to RTL: the layout direction is forced to left-to-right.
 */
@Composable
fun ArabicSettingsContent(content: @Composable () -> Unit) {
    val uiPreferences = remember { Injekt.get<UiPreferences>() }
    val arabicSettingsOnly by uiPreferences.arabicSettingsOnly.collectAsState()

    if (!arabicSettingsOnly) {
        content()
        return
    }

    val context = LocalContext.current
    val arabicContext = remember(context) {
        val config = Configuration(context.resources.configuration)
        config.setLocale(Locale.forLanguageTag("ar"))
        context.createConfigurationContext(config)
    }

    CompositionLocalProvider(
        LocalContext provides arabicContext,
        LocalLayoutDirection provides LayoutDirection.Ltr,
    ) {
        content()
    }
}
// KMK <--
