package id.antasari.p7_modern_ui2_230104040122.ui.theme


import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val LightColorScheme: ColorScheme = lightColorScheme(
    primary = BluePrimary,
    onPrimary = TextOnPrimary,
    primaryContainer = BlueLight,
    onPrimaryContainer = TextOnPrimary,

    secondary = PurpleAccent,
    onSecondary = TextOnPrimary,
    secondaryContainer = SoftGray,
    onSecondaryContainer = TextPrimary,

    tertiary = GreenAccent,
    onTertiary = TextOnPrimary,

    error = RedError,
    onError = TextOnPrimary,

    background = SoftGray,
    onBackground = TextPrimary,

    surface = Color.White,
    onSurface = TextPrimary,

    surfaceVariant = SurfaceGray,
    onSurfaceVariant = TextSecondary,

    outline = BorderGray,
)

private val DarkColorScheme: ColorScheme = darkColorScheme(
    primary = BlueLight,
    onPrimary = TextOnPrimary,
    primaryContainer = BlueDark,
    onPrimaryContainer = TextOnPrimary,

    secondary = PurpleAccent,
    onSecondary = TextOnPrimary,
    secondaryContainer = SurfaceDark,
    onSecondaryContainer = OnSurfaceDark,

    tertiary = GreenAccent,
    onTertiary = TextOnPrimary,

    error = RedError,
    onError = TextOnPrimary,

    background = BackgroundDark,
    onBackground = OnSurfaceDark,

    surface = SurfaceDark,
    onSurface = OnSurfaceDark,

    surfaceVariant = SurfaceDark,
    onSurfaceVariant = OnSurfaceDark,

    outline = BorderGray,
)

/**
 * Theme utama praktikum 7.
 * Nanti dipakai di MainActivity:
 *
 * setContent {
 * P7ModernUiTheme {
 * AppNavHost() // atau LoginScreen()
 * }
 * }
 */
@Composable
fun P7ModernUiTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit,
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context)
            else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.background.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        shapes = AppShapes,
        content = content
    )
}