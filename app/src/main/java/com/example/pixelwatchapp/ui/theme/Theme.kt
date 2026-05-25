package com.example.pixelwatchapp.ui.theme

import androidx.compose.runtime.Composable
import androidx.wear.compose.material.Colors
import androidx.wear.compose.material.MaterialTheme

private val wearColorPalette: Colors = Colors(
    primary = androidx.compose.ui.graphics.Color(0xFF4A90E2),
    primaryVariant = androidx.compose.ui.graphics.Color(0xFF1E3A8A),
    secondary = androidx.compose.ui.graphics.Color(0xFFF5A623),
    secondaryVariant = androidx.compose.ui.graphics.Color(0xFFD68910),
    background = androidx.compose.ui.graphics.Color.Black,
    surface = androidx.compose.ui.graphics.Color(0xFF1A1A1A),
    error = androidx.compose.ui.graphics.Color(0xFFE74C3C),
    onPrimary = androidx.compose.ui.graphics.Color.White,
    onSecondary = androidx.compose.ui.graphics.Color.Black,
    onBackground = androidx.compose.ui.graphics.Color.White,
    onSurface = androidx.compose.ui.graphics.Color.White,
    onError = androidx.compose.ui.graphics.Color.White
)

@Composable
fun PixelWatchAppTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colors = wearColorPalette,
        typography = androidx.wear.compose.material.Typography(),
        content = content
    )
}
