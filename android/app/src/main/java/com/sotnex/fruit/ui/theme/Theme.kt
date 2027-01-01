package com.sotnex.fruit.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = PurpleMain,
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = PurpleSoft,
    secondary = GoldAccent,
    background = SurfaceLight,
    surface = Color(0xFFFFFFFF),
    error = DangerRed
)

private val DarkColors = darkColorScheme(
    primary = PurpleLight,
    onPrimary = Color(0xFF1C1025),
    primaryContainer = PurpleDeep,
    secondary = GoldAccent,
    background = SurfaceDark,
    surface = Color(0xFF2A1736),
    error = Color(0xFFEF9A9A)
)

/** Purple gradient used for the header/brand area across screens. */
val BrandGradient: Brush = Brush.verticalGradient(listOf(PurpleDeep, PurpleMain, PurpleLight))

@Composable
fun SotnexFruitTheme(darkTheme: Boolean = isSystemInDarkTheme(), content: @Composable () -> Unit) {
    val colors = if (darkTheme) DarkColors else LightColors
    MaterialTheme(colorScheme = colors, typography = AppTypography, content = content)
}
