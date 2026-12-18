package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val PongalDarkColorScheme = darkColorScheme(
    primary = DarkKaaviPrimary,
    onPrimary = KaaviDeep,
    primaryContainer = DarkKaaviContainer,
    onPrimaryContainer = KaaviContainer,
    secondary = DarkTurmeric,
    onSecondary = OnTurmericContainer,
    secondaryContainer = Color(0xFF533900),
    onSecondaryContainer = TurmericContainer,
    tertiary = DarkSugarcane,
    onTertiary = OnSugarcaneContainer,
    tertiaryContainer = Color(0xFF0E472D),
    onTertiaryContainer = SugarcaneContainer,
    background = DarkCourtyardBg,
    onBackground = DarkRiceText,
    surface = DarkCourtyardSurface,
    onSurface = DarkRiceText,
    surfaceVariant = DarkCourtyardSurfaceHigh,
    onSurfaceVariant = DarkMutedText,
    surfaceContainerLowest = Color(0xFF140B09),
    surfaceContainerLow = DarkCourtyardSurface,
    surfaceContainer = Color(0xFF2B1B17),
    surfaceContainerHigh = DarkCourtyardSurfaceHigh,
    outline = Color(0xFF6B4C42),
    outlineVariant = Color(0xFF4B332B)
)

private val PongalLightColorScheme = lightColorScheme(
    primary = KaaviMaroon,
    onPrimary = Color.White,
    primaryContainer = KaaviContainer,
    onPrimaryContainer = OnKaaviContainer,
    secondary = TurmericGold,
    onSecondary = Color.White,
    secondaryContainer = TurmericContainer,
    onSecondaryContainer = OnTurmericContainer,
    tertiary = SugarcaneGreen,
    onTertiary = Color.White,
    tertiaryContainer = SugarcaneContainer,
    onTertiaryContainer = OnSugarcaneContainer,
    background = RiceFlourCream,
    onBackground = TerracottaInk,
    surface = RiceFlourCream,
    onSurface = TerracottaInk,
    surfaceVariant = CourtyardSand,
    onSurfaceVariant = TerracottaMuted,
    surfaceContainerLowest = Color.White,
    surfaceContainerLow = CourtyardSand,
    surfaceContainer = Color(0xFFF3E8D7),
    surfaceContainerHigh = CourtyardSandHigh,
    outline = CourtyardBorder,
    outlineVariant = Color(0xFFE7D8C5)
)

val PongalShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun PongalKolamTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) PongalDarkColorScheme else PongalLightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        shapes = PongalShapes,
        content = content
    )
}
