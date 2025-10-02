package com.example.wristtabata.presentation

data class WorkoutState(
    val currentTime: Int = 20,
    val totalTime: Int = 20,
    val phase: TimerPhase = TimerPhase.WORK,
    val round: Int = 1,
    val totalRounds: Int = 8,
    val set: Int = 1,
    val totalSets: Int = 1
)

enum class TimerPhase {
    PREP, WORK, REST, INTER_SET_REST, COMPLETED
}
