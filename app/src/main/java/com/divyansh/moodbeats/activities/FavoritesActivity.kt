package com.divyansh.moodbeats.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.divyansh.moodbeats.adapters.MoodHistoryAdapter
import com.divyansh.moodbeats.database.MoodDatabase
import com.divyansh.moodbeats.databinding.ActivityFavoritesBinding

class FavoritesActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFavoritesBinding
    private lateinit var db: MoodDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFavoritesBinding.inflate(layoutInflater)
        setContentView(binding.root)

        db = MoodDatabase(this)

        binding.btnBack.setOnClickListener { finish() }

        loadFavorites()
    }

    private fun loadFavorites() {
        val favorites = db.getFavorites().toMutableList()

        if (favorites.isEmpty()) {
            binding.tvEmpty.visibility = android.view.View.VISIBLE
            binding.recyclerFavorites.visibility = android.view.View.GONE
        } else {
            binding.tvEmpty.visibility = android.view.View.GONE
            binding.recyclerFavorites.visibility = android.view.View.VISIBLE

            val adapter = MoodHistoryAdapter(favorites) { entry, isFav ->
                db.toggleFavorite(entry.id, isFav)
            }
            binding.recyclerFavorites.layoutManager = LinearLayoutManager(this)
            binding.recyclerFavorites.adapter = adapter
        }
    }
}