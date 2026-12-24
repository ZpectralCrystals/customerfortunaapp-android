package com.fortuna.customerfortuna.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import com.fortuna.customerfortuna.utils.AppColors

private val LightColorScheme = lightColorScheme(

    primary = AppColors.Brand500,
    onPrimary = AppColors.Gray25,
    primaryContainer = AppColors.Brand100,
    onPrimaryContainer = AppColors.Brand900,

    secondary = AppColors.Blue500,
    onSecondary = AppColors.Gray25,
    secondaryContainer = AppColors.Blue100,
    onSecondaryContainer = AppColors.Blue900,

    tertiary = AppColors.Purple500,
    onTertiary = AppColors.Gray25,
    tertiaryContainer = AppColors.Purple100,
    onTertiaryContainer = AppColors.Purple900,

    background = AppColors.Gray25,
    onBackground = AppColors.Gray900,
    surface = AppColors.Gray25,
    onSurface = AppColors.Gray900,
    surfaceVariant = AppColors.Gray100,
    onSurfaceVariant = AppColors.Gray700,

    outline = AppColors.Gray300,
    outlineVariant = AppColors.Gray200,

    error = AppColors.Error500,
    onError = AppColors.Gray25,
    errorContainer = AppColors.Error100,
    onErrorContainer = AppColors.Error900,
    scrim = AppColors.Gray950
)

private val DarkColorScheme = darkColorScheme(
    primary = AppColors.Brand400,
    onPrimary = AppColors.Gray950,
    primaryContainer = AppColors.Brand700,
    onPrimaryContainer = AppColors.Brand25,
    secondary = AppColors.Blue400,
    onSecondary = AppColors.Gray950,
    secondaryContainer = AppColors.Blue700,
    onSecondaryContainer = AppColors.Blue25,
    tertiary = AppColors.Purple400,
    onTertiary = AppColors.Gray950,
    tertiaryContainer = AppColors.Purple700,
    onTertiaryContainer = AppColors.Purple25,
    background = AppColors.Gray950,
    onBackground = AppColors.Gray50,
    surface = AppColors.Gray900,
    onSurface = AppColors.Gray50,
    surfaceVariant = AppColors.Gray800,
    onSurfaceVariant = AppColors.Gray300,
    outline = AppColors.Gray600,
    outlineVariant = AppColors.Gray700,
    error = AppColors.Error400,
    onError = AppColors.Gray950,
    errorContainer = AppColors.Error700,
    onErrorContainer = AppColors.Error25,
    scrim = AppColors.Gray950
)

@Composable
fun FortunaTheme(
    mode: ThemeMode = ThemeMode.LIGHT,
    content: @Composable () -> Unit
) {
    val useDark = when (mode) {
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
        ThemeMode.DARK -> true
        ThemeMode.LIGHT -> false
    }
    val colorScheme = if (useDark) DarkColorScheme else LightColorScheme
    val view = LocalView.current

    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            WindowCompat.getInsetsController(window, view)
                .isAppearanceLightStatusBars = !useDark
        }
    }
    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
