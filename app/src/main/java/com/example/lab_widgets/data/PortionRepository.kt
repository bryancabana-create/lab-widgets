package com.example.lab_widgets.data

import android.content.Context
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class PortionRecord(
    val size: String,
    val date: String,
    val time: String
)

object PortionRepository {
    private const val PREFS_NAME = "petmin_prefs"
    private const val KEY_SIZE = "last_size"
    private const val KEY_DATE = "last_date"
    private const val KEY_TIME = "last_time"

    fun getLastPortion(context: Context): PortionRecord? {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val size = prefs.getString(KEY_SIZE, null) ?: return null
        val date = prefs.getString(KEY_DATE, "") ?: ""
        val time = prefs.getString(KEY_TIME, "") ?: ""
        return PortionRecord(size = size, date = date, time = time)
    }

    fun savePortion(context: Context, size: String): PortionRecord {
        val now = Date()
        val dateFormatter = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
        val timeFormatter = SimpleDateFormat("HH:mm", Locale.getDefault())
        val dateStr = dateFormatter.format(now)
        val timeStr = timeFormatter.format(now)

        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit()
            .putString(KEY_SIZE, size)
            .putString(KEY_DATE, dateStr)
            .putString(KEY_TIME, timeStr)
            .commit()

        return PortionRecord(size = size, date = dateStr, time = timeStr)
    }
}
