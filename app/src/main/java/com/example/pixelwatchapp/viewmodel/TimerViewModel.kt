package com.example.pixelwatchapp.viewmodel

import android.app.Application
import android.content.Context
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.pixelwatchapp.data.Circuit
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class TimerState(
    val circuit: Circuit,
    val currentIntervalIndex: Int,
    val timeRemainingMillis: Long,
    val isRunning: Boolean,
    val isCompleted: Boolean
) {
    val currentInterval get() = circuit.intervals.getOrNull(currentIntervalIndex)
    val intervalProgress: Float
        get() {
            val interval = currentInterval ?: return 0f
            return (interval.durationMillis - timeRemainingMillis).toFloat() / interval.durationMillis
        }
}

class TimerViewModel(application: Application) : AndroidViewModel(application) {
    private val vibrator: Vibrator = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
        (application.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as VibratorManager).defaultVibrator
    } else {
        @Suppress("DEPRECATION")
        application.getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
    }

    private val _timerState = MutableStateFlow<TimerState?>(null)
    val timerState: StateFlow<TimerState?> = _timerState

    private var timerJob: Job? = null
    private var lastVibrationTime = 0L

    fun startCircuit(circuit: Circuit) {
        _timerState.value = TimerState(
            circuit = circuit,
            currentIntervalIndex = 0,
            timeRemainingMillis = circuit.intervals[0].durationMillis,
            isRunning = false,
            isCompleted = false
        )
        vibrateOnIntervalChange()
    }

    fun toggleTimer() {
        val state = _timerState.value ?: return
        if (state.isRunning) {
            pauseTimer()
        } else {
            resumeTimer()
        }
    }

    fun pauseTimer() {
        timerJob?.cancel()
        _timerState.value = _timerState.value?.copy(isRunning = false)
    }

    fun resumeTimer() {
        val state = _timerState.value ?: return
        if (state.isCompleted) return

        _timerState.value = state.copy(isRunning = true)

        timerJob = viewModelScope.launch {
            var remainingMillis = state.timeRemainingMillis
            while (remainingMillis > 0 && _timerState.value?.isRunning == true) {
                delay(100)
                remainingMillis -= 100

                val currentState = _timerState.value ?: return@launch
                _timerState.value = currentState.copy(timeRemainingMillis = remainingMillis)

                // Check if interval completed
                if (remainingMillis <= 0) {
                    advanceToNextInterval()
                    remainingMillis = _timerState.value?.timeRemainingMillis ?: 0
                    if (remainingMillis <= 0) {
                        completeCircuit()
                        return@launch
                    }
                }
            }
        }
    }

    private fun advanceToNextInterval() {
        val state = _timerState.value ?: return
        val nextIndex = state.currentIntervalIndex + 1

        if (nextIndex < state.circuit.intervals.size) {
            val nextInterval = state.circuit.intervals[nextIndex]
            _timerState.value = state.copy(
                currentIntervalIndex = nextIndex,
                timeRemainingMillis = nextInterval.durationMillis
            )
            vibrateOnIntervalChange()
        }
    }

    private fun completeCircuit() {
        _timerState.value = _timerState.value?.copy(
            isRunning = false,
            isCompleted = true
        )
        vibrateCompletion()
    }

    fun resetCircuit() {
        timerJob?.cancel()
        _timerState.value = null
    }

    private fun vibrateOnIntervalChange() {
        vibratePattern(longArrayOf(0, 100, 50, 100))
    }

    private fun vibrateCompletion() {
        vibratePattern(longArrayOf(0, 200, 100, 200, 100, 200))
    }

    private fun vibratePattern(pattern: LongArray) {
        val now = System.currentTimeMillis()
        // Throttle vibrations to avoid excessive vibration
        if (now - lastVibrationTime < 500) return
        lastVibrationTime = now

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            vibrator.vibrate(
                VibrationEffect.createWaveform(pattern, -1),
                null
            )
        } else {
            @Suppress("DEPRECATION")
            vibrator.vibrate(pattern, -1)
        }
    }
}
