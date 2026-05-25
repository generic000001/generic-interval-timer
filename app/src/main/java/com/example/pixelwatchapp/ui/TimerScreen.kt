package com.example.pixelwatchapp.ui

import android.widget.NumberPicker
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.wear.compose.foundation.lazy.ScalingLazyColumn
import androidx.wear.compose.foundation.lazy.itemsIndexed
import androidx.wear.compose.foundation.lazy.rememberScalingLazyListState
import androidx.wear.compose.material.Button
import androidx.wear.compose.material.Chip
import androidx.wear.compose.material.ChipDefaults
import androidx.wear.compose.material.Icon
import androidx.wear.compose.material.PositionIndicator
import androidx.wear.compose.material.Text
import androidx.wear.compose.material.TimeText
import androidx.wear.compose.material.Vignette
import androidx.wear.compose.material.VignettePosition
import com.example.pixelwatchapp.data.Circuit
import com.example.pixelwatchapp.data.Interval
import com.example.pixelwatchapp.viewmodel.TimerState
import com.example.pixelwatchapp.viewmodel.TimerViewModel

private const val MIN_INTERVAL_SECONDS = 1L
private const val MAX_HOURS = 99
private const val MAX_PHASE_NAME_LENGTH = 24

@Composable
fun TimerScreen(
    timerState: TimerState?,
    viewModel: TimerViewModel,
    selectedCircuit: Circuit,
    onStartCircuit: (Circuit) -> Unit,
    onCircuitUpdate: (Circuit) -> Unit
) {
    var isEditing by remember { mutableStateOf(false) }
    var editingIntervalIndex by remember { mutableStateOf<Int?>(null) }
    var renamingIntervalIndex by remember { mutableStateOf<Int?>(null) }

    LaunchedEffect(timerState) {
        if (timerState != null) {
            isEditing = false
            editingIntervalIndex = null
            renamingIntervalIndex = null
        }
    }

    BackHandler(enabled = renamingIntervalIndex != null || editingIntervalIndex != null || isEditing || timerState != null) {
        when {
            renamingIntervalIndex != null -> renamingIntervalIndex = null
            editingIntervalIndex != null -> editingIntervalIndex = null
            isEditing -> isEditing = false
            else -> viewModel.resetCircuit()
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black),
        contentAlignment = Alignment.Center
    ) {
        val selectedRenameIndex = renamingIntervalIndex
        val selectedDurationIndex = editingIntervalIndex

        if (timerState == null) {
            when {
                selectedRenameIndex != null -> {
                    RenamePhaseScreen(
                        interval = selectedCircuit.intervals[selectedRenameIndex],
                        onSaveName = { updatedName ->
                            renameInterval(
                                circuit = selectedCircuit,
                                intervalIndex = selectedRenameIndex,
                                name = updatedName,
                                onCircuitUpdate = onCircuitUpdate
                            )
                        },
                        onDone = { renamingIntervalIndex = null }
                    )
                }

                selectedDurationIndex != null -> {
                    DurationWheelScreen(
                        interval = selectedCircuit.intervals[selectedDurationIndex],
                        onSaveDuration = { updatedDurationMillis ->
                            setIntervalDuration(
                                circuit = selectedCircuit,
                                intervalIndex = selectedDurationIndex,
                                durationMillis = updatedDurationMillis,
                                onCircuitUpdate = onCircuitUpdate
                            )
                        },
                        onDone = { editingIntervalIndex = null }
                    )
                }

                isEditing -> {
                    IntervalEditorScreen(
                        circuit = selectedCircuit,
                        onEditInterval = { index -> editingIntervalIndex = index },
                        onRenameInterval = { index -> renamingIntervalIndex = index },
                        onAddInterval = {
                            addInterval(
                                circuit = selectedCircuit,
                                onCircuitUpdate = onCircuitUpdate
                            )
                        },
                        onRemoveInterval = { index ->
                            removeInterval(
                                circuit = selectedCircuit,
                                intervalIndex = index,
                                onCircuitUpdate = onCircuitUpdate
                            )
                        }
                    )
                }

                else -> {
                    CircuitSelectScreen(
                        onStartCircuit = { onStartCircuit(selectedCircuit) },
                        onEditCircuit = { isEditing = true }
                    )
                }
            }
        } else {
            TimerDisplayScreen(timerState, viewModel)
        }

        Vignette(vignettePosition = VignettePosition.TopAndBottom)
        val isInEditFlow = timerState == null && (isEditing || editingIntervalIndex != null || renamingIntervalIndex != null)
        if (!isInEditFlow) {
            TimeText()
        }
    }
}

@Composable
fun CircuitSelectScreen(
    onStartCircuit: () -> Unit,
    onEditCircuit: () -> Unit
) {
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

        Row(
            modifier = Modifier
                .padding(top = 12.dp)
                .fillMaxWidth(0.82f),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = onStartCircuit,
                modifier = Modifier.size(56.dp)
            ) {
                Text(
                    "Start",
                    style = TextStyle(fontSize = 10.sp, fontWeight = FontWeight.Bold)
                )
            }

            Button(
                onClick = onEditCircuit,
                modifier = Modifier.size(56.dp)
            ) {
                Text(
                    "Edit",
                    style = TextStyle(fontSize = 10.sp, fontWeight = FontWeight.Bold)
                )
            }
        }

        Text(
            text = "Tap Edit to set intervals",
            style = TextStyle(fontSize = 10.sp, color = Color.Gray),
            modifier = Modifier.padding(top = 8.dp)
        )
    }
}

@Composable
fun IntervalEditorScreen(
    circuit: Circuit,
    onEditInterval: (Int) -> Unit,
    onRenameInterval: (Int) -> Unit,
    onAddInterval: () -> Unit,
    onRemoveInterval: (Int) -> Unit
) {
    val listState = rememberScalingLazyListState()

    Box(modifier = Modifier.fillMaxSize()) {
        ScalingLazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 8.dp),
            state = listState,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item {
                Text(
                    text = "Edit Intervals",
                    style = TextStyle(fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color.White),
                    modifier = Modifier.padding(bottom = 4.dp)
                )
            }
            item {
                Text(
                    text = "Tap phase to edit",
                    style = TextStyle(fontSize = 10.sp, color = Color.Gray),
                    modifier = Modifier.padding(bottom = 6.dp)
                )
            }

            itemsIndexed(circuit.intervals) { index, interval ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 2.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Chip(
                        onClick = { onEditInterval(index) },
                        label = { Text(interval.name) },
                        secondaryLabel = { Text(formatDuration(interval.durationMillis)) },
                        colors = ChipDefaults.secondaryChipColors(),
                        modifier = Modifier.fillMaxWidth(0.62f)
                    )
                    Button(
                        onClick = { onRenameInterval(index) },
                        modifier = Modifier.size(34.dp)
                    ) {
                        Text("Aa", style = TextStyle(fontSize = 8.sp, fontWeight = FontWeight.Bold))
                    }
                    Button(
                        onClick = { onRemoveInterval(index) },
                        enabled = circuit.intervals.size > 1,
                        modifier = Modifier.size(34.dp)
                    ) {
                        Text("-", style = TextStyle(fontSize = 12.sp, fontWeight = FontWeight.Bold))
                    }
                }
            }

            item {
                Button(
                    onClick = onAddInterval,
                    modifier = Modifier
                        .padding(top = 4.dp)
                        .size(64.dp)
                ) {
                    Text("Add", style = TextStyle(fontSize = 10.sp, fontWeight = FontWeight.Bold))
                }
            }

            item {
                Spacer(modifier = Modifier.height(14.dp))
            }
        }

        PositionIndicator(scalingLazyListState = listState)
    }
}

@Composable
fun RenamePhaseScreen(
    interval: Interval,
    onSaveName: (String) -> Unit,
    onDone: () -> Unit
) {
    var phaseName by remember(interval.name) { mutableStateOf(interval.name) }
    val trimmedName = phaseName.trim()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Rename phase",
            style = TextStyle(fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color.White),
            modifier = Modifier.padding(bottom = 6.dp)
        )
        BasicTextField(
            value = phaseName,
            onValueChange = { next ->
                phaseName = next.take(MAX_PHASE_NAME_LENGTH)
            },
            singleLine = true,
            textStyle = TextStyle(
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            ),
            modifier = Modifier
                .fillMaxWidth(0.88f)
                .background(Color.DarkGray, RoundedCornerShape(10.dp))
                .padding(horizontal = 10.dp, vertical = 8.dp),
            decorationBox = { innerTextField ->
                if (phaseName.isBlank()) {
                    Text("Phase name", style = TextStyle(fontSize = 12.sp, color = Color.Gray))
                }
                innerTextField()
            }
        )
        Text(
            text = "Swipe back to cancel",
            style = TextStyle(fontSize = 10.sp, color = Color.Gray),
            modifier = Modifier.padding(top = 6.dp)
        )
        Button(
            onClick = {
                onSaveName(trimmedName)
                onDone()
            },
            enabled = trimmedName.isNotEmpty(),
            modifier = Modifier
                .padding(top = 8.dp)
                .size(62.dp)
        ) {
            Text("Save", style = TextStyle(fontSize = 10.sp, fontWeight = FontWeight.Bold))
        }
    }
}

private fun addInterval(
    circuit: Circuit,
    onCircuitUpdate: (Circuit) -> Unit
) {
    val updatedIntervals = circuit.intervals + Interval(
        name = nextPhaseName(circuit),
        durationMillis = 30_000L
    )
    onCircuitUpdate(circuit.copy(intervals = updatedIntervals))
}

private fun removeInterval(
    circuit: Circuit,
    intervalIndex: Int,
    onCircuitUpdate: (Circuit) -> Unit
) {
    if (circuit.intervals.size <= 1) {
        return
    }
    val updatedIntervals = circuit.intervals.filterIndexed { index, _ -> index != intervalIndex }
    onCircuitUpdate(circuit.copy(intervals = updatedIntervals))
}

private fun renameInterval(
    circuit: Circuit,
    intervalIndex: Int,
    name: String,
    onCircuitUpdate: (Circuit) -> Unit
) {
    val normalizedName = name.trim().take(MAX_PHASE_NAME_LENGTH)
    if (normalizedName.isEmpty()) {
        return
    }
    val updatedIntervals = circuit.intervals.mapIndexed { index, interval ->
        if (index != intervalIndex) interval else interval.copy(name = normalizedName)
    }
    onCircuitUpdate(circuit.copy(intervals = updatedIntervals))
}

private fun nextPhaseName(circuit: Circuit): String {
    val phaseRegex = Regex("^Phase\\s+(\\d+)$")
    val maxNumber = circuit.intervals.mapNotNull { interval ->
        phaseRegex.matchEntire(interval.name)?.groupValues?.getOrNull(1)?.toIntOrNull()
    }.maxOrNull() ?: 0
    return "Phase ${maxNumber + 1}"
}

@Composable
fun DurationWheelScreen(
    interval: Interval,
    onSaveDuration: (Long) -> Unit,
    onDone: () -> Unit
) {
    val initialTotalSeconds = (interval.durationMillis / 1000).coerceAtLeast(MIN_INTERVAL_SECONDS)
    var hours by remember(interval.durationMillis) { mutableStateOf((initialTotalSeconds / 3600).toInt()) }
    var minutes by remember(interval.durationMillis) { mutableStateOf(((initialTotalSeconds % 3600) / 60).toInt()) }
    var seconds by remember(interval.durationMillis) { mutableStateOf((initialTotalSeconds % 60).toInt()) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = interval.name,
            style = TextStyle(fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.White),
            modifier = Modifier.padding(bottom = 4.dp)
        )
        Text(
            text = "Scroll to set duration",
            style = TextStyle(fontSize = 10.sp, color = Color.Gray),
            modifier = Modifier.padding(bottom = 6.dp)
        )

        Row(
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            NumberWheel(
                label = "H",
                value = hours,
                range = 0..MAX_HOURS,
                onValueChange = { hours = it }
            )
            NumberWheel(
                label = "M",
                value = minutes,
                range = 0..59,
                onValueChange = { minutes = it }
            )
            NumberWheel(
                label = "S",
                value = seconds,
                range = 0..59,
                onValueChange = { seconds = it }
            )
        }

        Button(
            onClick = {
                val totalSeconds = (hours * 3600L) + (minutes * 60L) + seconds
                onSaveDuration(totalSeconds.coerceAtLeast(MIN_INTERVAL_SECONDS) * 1000L)
                onDone()
            },
            modifier = Modifier
                .padding(top = 8.dp)
                .size(62.dp)
        ) {
            Text("Save", style = TextStyle(fontSize = 10.sp, fontWeight = FontWeight.Bold))
        }
    }
}

@Composable
fun NumberWheel(
    label: String,
    value: Int,
    range: IntRange,
    onValueChange: (Int) -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = label,
            style = TextStyle(fontSize = 10.sp, color = Color.Gray),
            modifier = Modifier.padding(bottom = 2.dp)
        )
        AndroidView(
            factory = { context ->
                NumberPicker(context).apply {
                    minValue = range.first
                    maxValue = range.last
                    wrapSelectorWheel = true
                    descendantFocusability = NumberPicker.FOCUS_BLOCK_DESCENDANTS
                    setOnValueChangedListener { _, _, newVal ->
                        onValueChange(newVal)
                    }
                }
            },
            update = { picker ->
                if (picker.minValue != range.first) {
                    picker.minValue = range.first
                }
                if (picker.maxValue != range.last) {
                    picker.maxValue = range.last
                }
                if (picker.value != value) {
                    picker.value = value
                }
            },
            modifier = Modifier.size(width = 56.dp, height = 100.dp)
        )
    }
}

private fun setIntervalDuration(
    circuit: Circuit,
    intervalIndex: Int,
    durationMillis: Long,
    onCircuitUpdate: (Circuit) -> Unit
) {
    val updatedIntervals = circuit.intervals.mapIndexed { index, interval ->
        if (index != intervalIndex) {
            interval
        } else {
            interval.copy(durationMillis = durationMillis.coerceAtLeast(MIN_INTERVAL_SECONDS * 1000L))
        }
    }

    onCircuitUpdate(circuit.copy(intervals = updatedIntervals))
}

private fun formatDuration(durationMillis: Long): String {
    val totalSeconds = durationMillis / 1000
    val hours = totalSeconds / 3600
    val minutes = (totalSeconds % 3600) / 60
    val seconds = totalSeconds % 60
    return if (hours > 0) {
        "${hours}h ${minutes}m ${seconds}s"
    } else if (minutes > 0) {
        "${minutes}m ${seconds}s"
    } else {
        "${seconds}s"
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
            .padding(start = 8.dp, end = 8.dp, top = 8.dp, bottom = 18.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceEvenly
    ) {
        Text(
            text = timerState.currentInterval?.name ?: "Ready",
            style = TextStyle(
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = if (timerState.isCompleted) Color.Green else Color.White
            ),
            modifier = Modifier.padding(top = 8.dp)
        )

        val minutes = timerState.timeRemainingMillis / 60000
        val seconds = (timerState.timeRemainingMillis % 60000) / 1000
        Text(
            text = String.format("%02d:%02d", minutes, seconds),
            style = TextStyle(fontSize = 32.sp, fontWeight = FontWeight.Bold, color = Color.White),
            modifier = Modifier.padding(8.dp)
        )

        IntervalSegmentsBar(
            totalIntervals = timerState.circuit.intervals.size,
            currentIntervalIndex = timerState.currentIntervalIndex,
            isCompleted = timerState.isCompleted,
            modifier = Modifier
                .fillMaxWidth(0.8f)
                .padding(vertical = 4.dp)
        )

        if (timerState.isCompleted) {
            Text(
                text = "Circuit Complete!",
                style = TextStyle(fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color.Green),
                modifier = Modifier.padding(vertical = 2.dp)
            )
        }

        Row(
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .padding(8.dp),
            horizontalArrangement = if (timerState.isCompleted) Arrangement.Center else Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (!timerState.isCompleted) {
                Button(
                    onClick = { viewModel.toggleTimer() },
                    modifier = Modifier.size(50.dp)
                ) {
                    Text(if (timerState.isRunning) "⏸" else "▶")
                }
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
    }
}

@Composable
fun IntervalSegmentsBar(
    totalIntervals: Int,
    currentIntervalIndex: Int,
    isCompleted: Boolean,
    modifier: Modifier = Modifier
) {
    if (totalIntervals <= 0) return

    val segmentSpacing = 2.dp
    BoxWithConstraints(modifier = modifier) {
        val segmentWidth = if (totalIntervals == 1) {
            maxWidth
        } else {
            (maxWidth - (segmentSpacing * (totalIntervals - 1))) / totalIntervals
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(segmentSpacing),
            verticalAlignment = Alignment.CenterVertically
        ) {
            repeat(totalIntervals) { index ->
                val segmentColor = when {
                    isCompleted -> Color(0xFF4CAF50)
                    index == currentIntervalIndex -> Color(0xFF64B5F6)
                    else -> Color(0xFF4A4A4A)
                }
                Box(
                    modifier = Modifier
                        .width(segmentWidth)
                        .height(6.dp)
                        .background(segmentColor, RoundedCornerShape(3.dp))
                )
            }
        }
    }
}
