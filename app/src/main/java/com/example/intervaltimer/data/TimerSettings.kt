package com.example.intervaltimer.data

data class TimerSettings(
    val interval1Seconds: Int,
    val interval2Seconds: Int,
    val cycleCount: Int
) {
    companion object {
        val DEFAULT = TimerSettings(
            interval1Seconds = 30,
            interval2Seconds = 30,
            cycleCount = 5
        )
    }
}
