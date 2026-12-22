package com.pearls.fashion.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val PearlsLightColorScheme = lightColorScheme(
    primary = Obsidian,
    onPrimary = PearlIvory,
    secondary = ChampagneGold,
    onSecondary = Obsidian,
    tertiary = RosePearl,
    background = PearlIvory,
    onBackground = Obsidian,
    surface = CardSurface,
    onSurface = Obsidian,
    surfaceVariant = WarmSilk,
    onSurfaceVariant = CharcoalMuted,
    outline = HairlineBorder
)

@Composable
fun PearlsTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = PearlsLightColorScheme,
        typography = PearlsTypography,
        content = content
    )
}
