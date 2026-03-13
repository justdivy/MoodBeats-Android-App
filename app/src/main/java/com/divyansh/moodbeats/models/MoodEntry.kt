package com.divyansh.moodbeats.models

data class MoodEntry(
    val id: Long = 0,
    val mood: String = "",
    val emoji: String = "",
    val genre: String = "",
    val vibeName: String = "",
    val quote: String = "",
    val color: String = "",
    val timestamp: Long = System.currentTimeMillis()
)