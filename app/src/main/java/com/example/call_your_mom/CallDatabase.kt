package com.example.callyourmother

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

// One table, one row per day: called is 0 or 1
class CallDatabase(context: Context) : SQLiteOpenHelper(context, "calls.db", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL("CREATE TABLE calls (day TEXT PRIMARY KEY, called INTEGER NOT NULL)")
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {}

    // Adds the day as "not called" unless it already exists
    fun addDay(day: String = today()) {
        writableDatabase.execSQL("INSERT OR IGNORE INTO calls VALUES (?, 0)", arrayOf(day))
    }

    fun markCalled(day: String) {
        writableDatabase.execSQL("INSERT OR REPLACE INTO calls VALUES (?, 1)", arrayOf(day))
    }

    fun wasCalled(day: String = today()): Boolean =
        readableDatabase.rawQuery("SELECT 1 FROM calls WHERE day = ? AND called = 1", arrayOf(day))
            .use { it.moveToFirst() }

    // Newest first
    fun history(): List<Pair<String, Boolean>> =
        readableDatabase.rawQuery("SELECT day, called FROM calls ORDER BY day DESC LIMIT 30", null)
            .use { c ->
                val rows = mutableListOf<Pair<String, Boolean>>()
                while (c.moveToNext()) rows.add(c.getString(0) to (c.getInt(1) == 1))
                rows
            }

    companion object {
        fun today(): String = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())
    }
}
