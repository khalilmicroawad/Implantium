package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val ClinicalDarkColorScheme = darkColorScheme(
    primary = CyanPrimary,
    onPrimary = SlateDeep,
    primaryContainer = CyanDeep,
    onPrimaryContainer = TextPrimary,
    secondary = EmeraldSafe,
    onSecondary = SlateDeep,
    secondaryContainer = EmeraldDarkBg,
    onSecondaryContainer = EmeraldSafe,
    tertiary = AmberWarn,
    onTertiary = SlateDeep,
    error = CrimsonRedFlag,
    onError = TextPrimary,
    errorContainer = CrimsonDarkBg,
    onErrorContainer = CrimsonRedFlag,
    background = SlateDeep,
    onBackground = TextPrimary,
    surface = SlateSurface,
    onSurface = TextPrimary,
    surfaceVariant = SlateElevated,
    onSurfaceVariant = TextSecondary,
    outline = CardBorder,
    outlineVariant = CardCyanBorder
)

val ClinicalShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(20.dp),
    extraLarge = RoundedCornerShape(24.dp)
)

@Composable
fun ImplantProTheme(
    isArabic: Boolean = true,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = ClinicalDarkColorScheme,
        typography = typographyForLanguage(isArabic),
        shapes = ClinicalShapes,
        content = content
    )
}
