package com.example.pixelwatchapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.wear.compose.material.Button
import androidx.wear.compose.material.Text
import androidx.wear.compose.material.TimeText
import androidx.wear.compose.material.VignettePosition
import androidx.wear.compose.material.Vignette
import com.example.pixelwatchapp.ui.theme.PixelWatchAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            WearApp()
        }
    }
}

@Composable
fun WearApp() {
    PixelWatchAppTheme {
        val currentScreen = remember { mutableStateOf("home") }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black),
            contentAlignment = Alignment.Center
        ) {
            when (currentScreen.value) {
                "home" -> HomeScreen { currentScreen.value = "settings" }
                "settings" -> SettingsScreen { currentScreen.value = "home" }
            }

            Vignette(vignettePosition = VignettePosition.TopAndBottom)
            TimeText()
        }
    }
}

@Composable
fun HomeScreen(onNavigateToSettings: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Pixel Watch App", color = Color.White)
        Button(
            onClick = onNavigateToSettings
        ) {
            Text("Go to Settings")
        }
    }
}

@Composable
fun SettingsScreen(onNavigateHome: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Settings", color = Color.White)
        Button(
            onClick = onNavigateHome
        ) {
            Text("Back Home")
        }
    }
}
