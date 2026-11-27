package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.example.localization.AppLanguage

private val LightColorScheme = lightColorScheme(
    primary = SaffronPrimary,
    onPrimary = SaffronOnPrimary,
    primaryContainer = SaffronContainer,
    onPrimaryContainer = SaffronOnContainer,
    secondary = TurmericSecondary,
    onSecondary = TurmericOnSecondary,
    secondaryContainer = TurmericContainer,
    onSecondaryContainer = TurmericOnContainer,
    tertiary = CardamomTertiary,
    onTertiary = CardamomOnTertiary,
    tertiaryContainer = CardamomContainer,
    onTertiaryContainer = CardamomOnContainer,
    background = WarmBackground,
    onBackground = WarmOnBackground,
    surface = WarmSurface,
    onSurface = WarmOnSurface,
    surfaceVariant = WarmSurfaceVariant,
    onSurfaceVariant = WarmOnSurfaceVariant,
    outline = WarmOutline,
    outlineVariant = WarmOutlineVariant
)

private val DarkColorScheme = darkColorScheme(
    primary = DarkSaffronPrimary,
    onPrimary = DarkSaffronOnPrimary,
    primaryContainer = DarkSaffronContainer,
    onPrimaryContainer = DarkSaffronOnContainer,
    secondary = DarkTurmericSecondary,
    onSecondary = DarkTurmericOnSecondary,
    secondaryContainer = DarkTurmericContainer,
    onSecondaryContainer = DarkTurmericOnContainer,
    tertiary = DarkCardamomTertiary,
    onTertiary = DarkCardamomOnTertiary,
    tertiaryContainer = DarkCardamomContainer,
    onTertiaryContainer = DarkCardamomOnContainer,
    background = DarkWarmBackground,
    onBackground = DarkWarmOnBackground,
    surface = DarkWarmSurface,
    onSurface = DarkWarmOnSurface,
    surfaceVariant = DarkWarmSurfaceVariant,
    onSurfaceVariant = DarkWarmOnSurfaceVariant,
    outline = DarkWarmOutline,
    outlineVariant = DarkWarmOutlineVariant
)

private val CookbookShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

@Composable
fun IndianRecipesTheme(
    language: AppLanguage = AppLanguage.ENGLISH,
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val typography = typographyForLanguage(language)

    MaterialTheme(
        colorScheme = colorScheme,
        typography = typography,
        shapes = CookbookShapes,
        content = content
    )
}
