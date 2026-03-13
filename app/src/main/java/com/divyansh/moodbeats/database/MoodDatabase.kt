package com.divyansh.moodbeats.database

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.divyansh.moodbeats.models.MoodEntry

class MoodDatabase(context: Context) : SQLiteOpenHelper(context, "MoodBeats.db", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL("""
            CREATE TABLE mood_history (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                mood TEXT, emoji TEXT, genre TEXT,
                vibeName TEXT, quote TEXT, color TEXT,
                timestamp INTEGER, isFavorite INTEGER DEFAULT 0
            )
        """.trimIndent())
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS mood_history")
        onCreate(db)
    }

    fun insertMood(entry: MoodEntry): Long {
        val cv = ContentValues()
        cv.put("mood", entry.mood)
        cv.put("emoji", entry.emoji)
        cv.put("genre", entry.genre)
        cv.put("vibeName", entry.vibeName)
        cv.put("quote", entry.quote)
        cv.put("color", entry.color)
        cv.put("timestamp", entry.timestamp)
        cv.put("isFavorite", 0)
        return writableDatabase.insert("mood_history", null, cv)
    }

    fun getAllHistory(): List<MoodEntry> {
        val list = mutableListOf<MoodEntry>()
        val cursor = readableDatabase.rawQuery(
            "SELECT * FROM mood_history ORDER BY timestamp DESC", null)
        while (cursor.moveToNext()) {
            list.add(MoodEntry(
                id = cursor.getLong(0),
                mood = cursor.getString(1),
                emoji = cursor.getString(2),
                genre = cursor.getString(3),
                vibeName = cursor.getString(4),
                quote = cursor.getString(5),
                color = cursor.getString(6),
                timestamp = cursor.getLong(7)
            ))
        }
        cursor.close()
        return list
    }

    fun getFavorites(): List<MoodEntry> {
        val list = mutableListOf<MoodEntry>()
        val cursor = readableDatabase.rawQuery(
            "SELECT * FROM mood_history WHERE isFavorite=1 ORDER BY timestamp DESC", null)
        while (cursor.moveToNext()) {
            list.add(MoodEntry(
                id = cursor.getLong(0),
                mood = cursor.getString(1),
                emoji = cursor.getString(2),
                genre = cursor.getString(3),
                vibeName = cursor.getString(4),
                quote = cursor.getString(5),
                color = cursor.getString(6),
                timestamp = cursor.getLong(7)
            ))
        }
        cursor.close()
        return list
    }

    fun toggleFavorite(id: Long, isFav: Boolean) {
        val cv = ContentValues()
        cv.put("isFavorite", if (isFav) 1 else 0)
        writableDatabase.update("mood_history", cv, "id=?", arrayOf(id.toString()))
    }

    fun deleteMood(id: Long) {
        writableDatabase.delete("mood_history", "id=?", arrayOf(id.toString()))
    }
}