package com.example.pixelwatchapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.wear.compose.material.Button
import androidx.wear.compose.material.Text
import androidx.wear.compose.material.TimeText
import androidx.wear.compose.material.VignettePosition
import androidx.wear.compose.material.Vignette
import androidx.wear.compose.navigation.SwipeDismissableNavHost
import androidx.wear.compose.navigation.composable
import androidx.wear.compose.navigation.rememberSwipeDismissableNavController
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
        val navController = rememberSwipeDismissableNavController()

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black),
            contentAlignment = Alignment.Center
        ) {
            SwipeDismissableNavHost(
                navController = navController,
                startDestination = "home"
            ) {
                composable("home") {
                    HomeScreen(navController)
                }
                composable("settings") {
                    SettingsScreen(navController)
                }
            }

            Vignette(vignettePosition = VignettePosition.TopAndBottom)
            TimeText()
        }
    }
}

@Composable
fun HomeScreen(navController: androidx.wear.compose.navigation.SwipeDismissableNavController) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Button(
            onClick = {
                navController.navigate("settings")
            },
            modifier = Modifier.align(Alignment.Center)
        ) {
            Text("Go to Settings")
        }
    }
}

@Composable
fun SettingsScreen(navController: androidx.wear.compose.navigation.SwipeDismissableNavController) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Button(
            onClick = {
                navController.popBackStack()
            },
            modifier = Modifier.align(Alignment.Center)
        ) {
            Text("Back Home")
        }
    }
}
