package com.example.callyourmother

import android.app.Activity
import android.app.AlertDialog
import android.app.TimePickerDialog
import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.text.format.DateFormat
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import java.util.Locale

// The only screen
class MainActivity : Activity() {
    private lateinit var settings: Settings
    private lateinit var db: CallDatabase
    private var dialog: AlertDialog? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        settings = Settings(this)
        db = CallDatabase(this)

        val phoneInput = findViewById<EditText>(R.id.phoneInput)
        if (savedInstanceState == null) phoneInput.setText(settings.phone)

        findViewById<Button>(R.id.saveButton).setOnClickListener {
            settings.phone = phoneInput.text.toString().trim()
            toast(R.string.saved)
        }
        findViewById<Button>(R.id.callButton).setOnClickListener { call() }
        findViewById<Button>(R.id.timeButton).setOnClickListener { pickTime() }

        // Android 13+ asks before showing notifications
        if (Build.VERSION.SDK_INT >= 33) {
            requestPermissions(arrayOf(android.Manifest.permission.POST_NOTIFICATIONS), 1)
        }
        scheduleReminder(this)
    }

    override fun onResume() {
        super.onResume()
        db.addDay()
        refresh()
        askAboutCall()
    }

    override fun onPause() {
        super.onPause()
        dialog?.dismiss()
    }

    override fun onDestroy() {
        db.close()
        super.onDestroy()
    }

    // Opens the phone's dialer with the number filled in
    private fun call() {
        if (settings.phone.isEmpty()) return toast(R.string.no_number)
        try {
            settings.pendingDay = CallDatabase.today()
            startActivity(Intent(Intent.ACTION_DIAL, Uri.fromParts("tel", settings.phone, null)))
        } catch (e: ActivityNotFoundException) {
            settings.pendingDay = null
            toast(R.string.no_dialer)
        }
    }

    // The dialer does not report back, so ask the user
    private fun askAboutCall() {
        val day = settings.pendingDay ?: return
        dialog = AlertDialog.Builder(this)
            .setMessage(R.string.did_you_talk)
            .setCancelable(false)
            .setPositiveButton(R.string.yes) { _, _ ->
                db.markCalled(day)
                settings.pendingDay = null
                refresh()
            }
            .setNegativeButton(R.string.no) { _, _ -> settings.pendingDay = null }
            .show()
    }

    private fun pickTime() {
        val hour = if (settings.hour < 0) 18 else settings.hour
        TimePickerDialog(this, { _, h, m ->
            settings.hour = h
            settings.minute = m
            scheduleReminder(this)
            refresh()
        }, hour, settings.minute, DateFormat.is24HourFormat(this)).show()
    }

    private fun refresh() {
        findViewById<TextView>(R.id.timeText).text =
            if (settings.hour < 0) getString(R.string.no_reminder)
            else getString(R.string.reminder_at,
                String.format(Locale.getDefault(), "%02d:%02d", settings.hour, settings.minute))

        findViewById<TextView>(R.id.historyText).text = db.history().joinToString("\n") { (day, called) ->
            "$day   " + getString(if (called) R.string.called else R.string.not_called)
        }
    }

    private fun toast(text: Int) = Toast.makeText(this, text, Toast.LENGTH_SHORT).show()
}
