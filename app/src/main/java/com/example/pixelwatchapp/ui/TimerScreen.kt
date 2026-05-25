package com.example.pixelwatchapp.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.wear.compose.material.Button
import androidx.wear.compose.material.Icon
import androidx.wear.compose.material.Text
import androidx.wear.compose.material.TimeText
import androidx.wear.compose.material.Vignette
import androidx.wear.compose.material.VignettePosition
import com.example.pixelwatchapp.data.Circuit
import com.example.pixelwatchapp.viewmodel.TimerState
import com.example.pixelwatchapp.viewmodel.TimerViewModel

@Composable
fun TimerScreen(
    timerState: TimerState?,
    viewModel: TimerViewModel,
    onCircuitSelect: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black),
        contentAlignment = Alignment.Center
    ) {
        if (timerState == null) {
            CircuitSelectScreen(onCircuitSelect)
        } else {
            TimerDisplayScreen(timerState, viewModel)
        }

        Vignette(vignettePosition = VignettePosition.TopAndBottom)
        TimeText()
    }
}

@Composable
fun CircuitSelectScreen(onSelectCircuit: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            "Interval",
            style = TextStyle(fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.White)
        )
        Text(
            "Timer",
            style = TextStyle(fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.White)
        )

        Button(
            onClick = onSelectCircuit,
            modifier = Modifier
                .padding(top = 12.dp)
                .size(70.dp)
        ) {
            Text(
                "Start",
                style = TextStyle(fontSize = 12.sp, fontWeight = FontWeight.Bold)
            )
        }
    }
}

@Composable
fun TimerDisplayScreen(
    timerState: TimerState,
    viewModel: TimerViewModel
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceEvenly
    ) {
        // Current interval name
        Text(
            text = timerState.currentInterval?.name ?: "Ready",
            style = TextStyle(
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = if (timerState.isCompleted) Color.Green else Color.White
            ),
            modifier = Modifier.padding(top = 8.dp)
        )

        // Time display
        val minutes = timerState.timeRemainingMillis / 60000
        val seconds = (timerState.timeRemainingMillis % 60000) / 1000
        Text(
            text = String.format("%02d:%02d", minutes, seconds),
            style = TextStyle(fontSize = 32.sp, fontWeight = FontWeight.Bold, color = Color.White),
            modifier = Modifier.padding(8.dp)
        )

        // Progress bar
        ProgressBar(
            progress = timerState.intervalProgress,
            modifier = Modifier
                .fillMaxWidth(0.8f)
                .padding(8.dp)
        )

        // Interval counter
        Text(
            text = "Interval ${timerState.currentIntervalIndex + 1}/${timerState.circuit.intervals.size}",
            style = TextStyle(fontSize = 12.sp, color = Color.Gray),
            modifier = Modifier.padding(4.dp)
        )

        // Control buttons
        Row(
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .padding(8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = { viewModel.toggleTimer() },
                modifier = Modifier.size(50.dp)
            ) {
                Text(if (timerState.isRunning) "⏸" else "▶")
            }

            Button(
                onClick = { viewModel.resetCircuit() },
                modifier = Modifier.size(50.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Refresh,
                    contentDescription = "Reset",
                    tint = Color.White
                )
            }
        }

        // Completion message
        if (timerState.isCompleted) {
            Text(
                text = "Circuit Complete!",
                style = TextStyle(fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.Green),
                modifier = Modifier.padding(8.dp)
            )
        }
    }
}

@Composable
fun ProgressBar(
    progress: Float,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .background(Color.DarkGray)
            .padding(2.dp)
            .fillMaxWidth()
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(progress.coerceIn(0f, 1f))
                .background(Color.Cyan)
                .height(6.dp)
        )
    }
}
