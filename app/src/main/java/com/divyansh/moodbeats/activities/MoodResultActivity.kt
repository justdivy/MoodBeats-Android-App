package com.divyansh.moodbeats.activities

import android.graphics.Color
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.divyansh.moodbeats.database.MoodDatabase
import com.divyansh.moodbeats.databinding.ActivityMoodResultBinding
import com.divyansh.moodbeats.models.MoodEntry

class MoodResultActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMoodResultBinding
    private lateinit var db: MoodDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMoodResultBinding.inflate(layoutInflater)
        setContentView(binding.root)

        db = MoodDatabase(this)

        val moodName  = intent.getStringExtra("mood_name") ?: ""
        val moodEmoji = intent.getStringExtra("mood_emoji") ?: ""
        val moodColor = intent.getStringExtra("mood_color") ?: "#000000"
        val moodGenre = intent.getStringExtra("mood_genre") ?: ""
        val moodVibe  = intent.getStringExtra("mood_vibe") ?: ""
        val moodQuote = intent.getStringExtra("mood_quote") ?: ""

        // Set background color
        binding.rootLayout.setBackgroundColor(Color.parseColor(moodColor))

        // Set text
        binding.tvEmoji.text = moodEmoji
        binding.tvMoodName.text = moodName
        binding.tvVibeName.text = moodVibe
        binding.tvQuote.text = "\"$moodQuote\""
        binding.tvGenre.text = moodGenre

        // Save to database
        val entry = MoodEntry(
            mood = moodName,
            emoji = moodEmoji,
            genre = moodGenre,
            vibeName = moodVibe,
            quote = moodQuote,
            color = moodColor
        )
        db.insertMood(entry)

        // Back button
        binding.btnBack.setOnClickListener {
            finish()
        }
    }
}