package com.divyansh.moodbeats.adapters

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.divyansh.moodbeats.databinding.ItemMoodHistoryBinding
import com.divyansh.moodbeats.models.MoodEntry
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MoodHistoryAdapter(
    private val items: MutableList<MoodEntry>,
    private val onFavoriteClick: (MoodEntry, Boolean) -> Unit
) : RecyclerView.Adapter<MoodHistoryAdapter.ViewHolder>() {

    private val favorites = mutableSetOf<Long>()

    inner class ViewHolder(val binding: ItemMoodHistoryBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemMoodHistoryBinding.inflate(
            LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val entry = items[position]
        val b = holder.binding

        b.tvItemEmoji.text = entry.emoji
        b.tvItemMood.text = entry.mood
        b.tvItemGenre.text = "🎵 ${entry.genre} • ${entry.vibeName}"

        val sdf = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault())
        b.tvItemTime.text = sdf.format(Date(entry.timestamp))

        // Color indicator
        try {
            holder.itemView.setBackgroundColor(
                Color.parseColor(entry.color + "33"))
        } catch (e: Exception) { }

        // Favorite toggle
        val isFav = favorites.contains(entry.id)
        b.tvFavorite.text = if (isFav) "❤️" else "🤍"

        b.tvFavorite.setOnClickListener {
            val newFav = !favorites.contains(entry.id)
            if (newFav) favorites.add(entry.id) else favorites.remove(entry.id)
            b.tvFavorite.text = if (newFav) "❤️" else "🤍"
            onFavoriteClick(entry, newFav)
        }
    }

    override fun getItemCount() = items.size
}