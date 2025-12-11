package com.dscreate_app.notepad.presentation.utils

import android.content.Context
import com.dscreate_app.notepad.R
import java.text.DateFormat
import java.text.SimpleDateFormat
import java.util.concurrent.TimeUnit

object DateFormatter {

    private val millisInHour = TimeUnit.HOURS.toMillis(1)
    private val millisInDay = TimeUnit.DAYS.toMillis(1)
    private val formatter = SimpleDateFormat.getDateInstance(DateFormat.SHORT)

    fun formatCurrentDate(): String {
        return formatter.format(System.currentTimeMillis())
    }

    fun formatDateToString(context: Context, timestamp: Long): String {
        val currentTime = System.currentTimeMillis()
        val diff = currentTime - timestamp

        return when {
            diff < millisInHour -> context.getString(R.string.just_now)
            diff < millisInDay -> {
                val hoursAgo = TimeUnit.MILLISECONDS.toHours(diff)
                context.getString(R.string.h_ago, hoursAgo)
            }

            else -> {
                formatter.format(timestamp)
            }
        }
    }
}