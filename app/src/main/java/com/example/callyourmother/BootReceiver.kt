package com.example.callyourmother

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

// Alarms are lost on reboot, so set the reminder again
class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        scheduleReminder(context)
    }
}
