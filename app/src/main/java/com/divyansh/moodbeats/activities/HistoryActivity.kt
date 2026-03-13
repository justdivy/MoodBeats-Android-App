package com.divyansh.moodbeats.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.divyansh.moodbeats.adapters.MoodHistoryAdapter
import com.divyansh.moodbeats.database.MoodDatabase
import com.divyansh.moodbeats.databinding.ActivityHistoryBinding

class HistoryActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHistoryBinding
    private lateinit var db: MoodDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHistoryBinding.inflate(layoutInflater)
        setContentView(binding.root)

        db = MoodDatabase(this)

        binding.btnBack.setOnClickListener { finish() }

        loadHistory()
    }

    private fun loadHistory() {
        val history = db.getAllHistory().toMutableList()

        if (history.isEmpty()) {
            binding.tvEmpty.visibility = android.view.View.VISIBLE
            binding.recyclerHistory.visibility = android.view.View.GONE
        } else {
            binding.tvEmpty.visibility = android.view.View.GONE
            binding.recyclerHistory.visibility = android.view.View.VISIBLE

            val adapter = MoodHistoryAdapter(history) { entry, isFav ->
                db.toggleFavorite(entry.id, isFav)
            }
            binding.recyclerHistory.layoutManager = LinearLayoutManager(this)
            binding.recyclerHistory.adapter = adapter
        }
    }
}