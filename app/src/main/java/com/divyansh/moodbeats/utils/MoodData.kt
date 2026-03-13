package com.divyansh.moodbeats.utils

object MoodData {

    data class Mood(
        val name: String,
        val emoji: String,
        val color: String,
        val genre: String,
        val vibeName: String,
        val quotes: List<String>
    )

    val moods = listOf(
        Mood(
            name = "Happy",
            emoji = "😊",
            color = "#FFD700",
            genre = "Pop",
            vibeName = "Sunshine Mix",
            quotes = listOf(
                "Happiness is a choice, not a result!",
                "Keep smiling, it suits you!",
                "Good vibes only! ☀️"
            )
        ),
        Mood(
            name = "Sad",
            emoji = "😢",
            color = "#4A90D9",
            genre = "Acoustic",
            vibeName = "Rainy Day Mix",
            quotes = listOf(
                "It's okay to not be okay.",
                "Every storm runs out of rain.",
                "This too shall pass. 🌧️"
            )
        ),
        Mood(
            name = "Angry",
            emoji = "😠",
            color = "#E74C3C",
            genre = "Rock",
            vibeName = "Thunder Mix",
            quotes = listOf(
                "Take a deep breath. You got this.",
                "Channel that energy into something great!",
                "Breathe in, breathe out. 🔥"
            )
        ),
        Mood(
            name = "Chill",
            emoji = "😎",
            color = "#2ECC71",
            genre = "Lo-fi",
            vibeName = "Sunset Chill",
            quotes = listOf(
                "Just go with the flow.",
                "Peace is the best feeling.",
                "Relax. Everything is fine. 🌿"
            )
        ),
        Mood(
            name = "Romantic",
            emoji = "💕",
            color = "#E91E8C",
            genre = "R&B",
            vibeName = "Love Vibes",
            quotes = listOf(
                "Love is the music of the heart.",
                "You deserve all the love.",
                "Feel the love tonight. 💕"
            )
        ),
        Mood(
            name = "Energetic",
            emoji = "⚡",
            color = "#FF6B35",
            genre = "EDM",
            vibeName = "Power Hour",
            quotes = listOf(
                "You are unstoppable!",
                "Chase the feeling!",
                "Full power mode ON! ⚡"
            )
        ),
        Mood(
            name = "Anxious",
            emoji = "😰",
            color = "#9B59B6",
            genre = "Classical",
            vibeName = "Calm Storm",
            quotes = listOf(
                "Breathe. You are safe.",
                "One step at a time.",
                "You are stronger than you think. 💜"
            )
        ),
        Mood(
            name = "Sleepy",
            emoji = "😴",
            color = "#7F8C8D",
            genre = "Jazz",
            vibeName = "Midnight Jazz",
            quotes = listOf(
                "Rest is productive too.",
                "Sweet dreams ahead.",
                "Let the music carry you to sleep. 🌙"
            )
        )
    )

    fun getMoodByName(name: String): Mood? {
        return moods.find { it.name == name }
    }
}