package com.divyansh.moodbeats

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.divyansh.moodbeats.activities.FavoritesActivity
import com.divyansh.moodbeats.activities.HistoryActivity
import com.divyansh.moodbeats.activities.MoodResultActivity
import com.divyansh.moodbeats.databinding.ActivityMainBinding
import com.divyansh.moodbeats.utils.MoodData

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupMoodButtons()

        binding.btnHistory.setOnClickListener {
            startActivity(Intent(this, HistoryActivity::class.java))
        }

        binding.btnFavorites.setOnClickListener {
            startActivity(Intent(this, FavoritesActivity::class.java))
        }
    }

    private fun setupMoodButtons() {
        val moods = MoodData.moods

        binding.btnHappy.setOnClickListener    { openResult(moods[0]) }
        binding.btnSad.setOnClickListener      { openResult(moods[1]) }
        binding.btnAngry.setOnClickListener    { openResult(moods[2]) }
        binding.btnChill.setOnClickListener    { openResult(moods[3]) }
        binding.btnRomantic.setOnClickListener { openResult(moods[4]) }
        binding.btnEnergetic.setOnClickListener{ openResult(moods[5]) }
        binding.btnAnxious.setOnClickListener  { openResult(moods[6]) }
        binding.btnSleepy.setOnClickListener   { openResult(moods[7]) }
    }

    private fun openResult(mood: MoodData.Mood) {
        Intent(this, MoodResultActivity::class.java).also {
            it.putExtra("mood_name",  mood.name)
            it.putExtra("mood_emoji", mood.emoji)
            it.putExtra("mood_color", mood.color)
            it.putExtra("mood_genre", mood.genre)
            it.putExtra("mood_vibe",  mood.vibeName)
            it.putExtra("mood_quote", mood.quotes.random())
            startActivity(it)
        }
    }
}