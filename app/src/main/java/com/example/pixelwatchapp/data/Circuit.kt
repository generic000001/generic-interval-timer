package com.example.pixelwatchapp.data

data class Interval(
    val name: String,
    val durationMillis: Long
)

data class Circuit(
    val name: String,
    val intervals: List<Interval>
) {
    val totalDurationMillis: Long
        get() = intervals.sumOf { it.durationMillis }
}

// Pre-configured circuits
object CircuitTemplates {
    fun highIntensityCircuit() = Circuit(
        name = "High Intensity",
        intervals = listOf(
            Interval("Work", 10 * 60 * 1000L),      // 10 mins
            Interval("Rest", 15 * 60 * 1000L),      // 15 mins
            Interval("Work", 10 * 60 * 1000L),      // 10 mins
            Interval("Rest", 10 * 60 * 1000L)       // 10 mins
        )
    )

    fun quickCircuit() = Circuit(
        name = "Quick Workout",
        intervals = listOf(
            Interval("Warmup", 30 * 1000L),
            Interval("Cardio", 60 * 1000L),
            Interval("Rest", 30 * 1000L),
            Interval("Strength", 60 * 1000L),
            Interval("Cool Down", 30 * 1000L)
        )
    )
}
