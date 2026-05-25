package com.example.pixelwatchapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import com.example.pixelwatchapp.data.CircuitTemplates
import com.example.pixelwatchapp.ui.TimerScreen
import com.example.pixelwatchapp.ui.theme.PixelWatchAppTheme
import com.example.pixelwatchapp.viewmodel.TimerViewModel

class MainActivity : ComponentActivity() {
    private val timerViewModel: TimerViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PixelWatchAppTheme {
                val timerState by timerViewModel.timerState.collectAsState()
                val configuredCircuitState = remember { mutableStateOf(CircuitTemplates.highIntensityCircuit()) }

                TimerScreen(
                    timerState = timerState,
                    viewModel = timerViewModel,
                    selectedCircuit = configuredCircuitState.value,
                    onStartCircuit = { circuit -> timerViewModel.startCircuit(circuit) },
                    onCircuitUpdate = { updatedCircuit -> configuredCircuitState.value = updatedCircuit }
                )
            }
        }
    }
}
