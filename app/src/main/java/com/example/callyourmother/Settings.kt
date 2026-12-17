package com.example.callyourmother

import android.content.Context

// Small saved values (not history)
class Settings(context: Context) {
    private val prefs = context.getSharedPreferences("settings", Context.MODE_PRIVATE)

    var phone: String
        get() = prefs.getString("phone", "") ?: ""
        set(value) = prefs.edit().putString("phone", value).apply()

    // -1 means no reminder set
    var hour: Int
        get() = prefs.getInt("hour", -1)
        set(value) = prefs.edit().putInt("hour", value).apply()

    var minute: Int
        get() = prefs.getInt("minute", 0)
        set(value) = prefs.edit().putInt("minute", value).apply()

    // Day on which the dialer was opened and we still need to ask about the call
    var pendingDay: String?
        get() = prefs.getString("pendingDay", null)
        set(value) = prefs.edit().putString("pendingDay", value).apply()
}
