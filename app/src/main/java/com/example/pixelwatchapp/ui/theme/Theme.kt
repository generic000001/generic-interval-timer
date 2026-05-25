package com.example.pixelwatchapp.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.wear.compose.material.Colors
import androidx.wear.compose.material.MaterialTheme

private val wearColorPalette: Colors = Colors(
    primary = Color.White,
    primaryVariant = Color(0xFFF2F2F2),
    secondary = Color.White,
    secondaryVariant = Color(0xFFE6E6E6),
    background = Color.Black,
    surface = Color(0xFF111111),
    error = Color(0xFFFF6B6B),
    onPrimary = Color.Black,
    onSecondary = Color.Black,
    onBackground = Color.White,
    onSurface = Color.White,
    onError = Color.Black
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
