package com.github.gihxs.sunscore.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val SunGreen = Color(0xFF2E7D32)

val SunGreenLight = Color(0xFF4CAF50)

val SunGreenSoft = Color(0xFFE8F5E9)

val BackgroundWhite = Color(0xFFF9FAF9)

val CardWhite = Color(0xFFFFFFFF)

val TextPrimary = Color(0xFF1B1B1B)
val TextSecondary = Color(0xFF757575)
val GreenProfit = Color(0xFF388E3C)
val RedRisk = Color(0xFFE53935)
val BlueInfo = Color(0xFF1565C0)
private val LightColorScheme = lightColorScheme(
    primary = SunGreen,
    background = BackgroundWhite,
    surface = CardWhite,
    onPrimary = Color.White,
    onBackground = TextPrimary,
    onSurface = TextPrimary,
    error = RedRisk
)

@Composable
fun SunScoreTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        content = content
    )
}