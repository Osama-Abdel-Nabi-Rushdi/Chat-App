package com.example.app.ui

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object Utils {
    fun formatTimeLikeWhatsApp(timestamp: Long): String {
        val now = System.currentTimeMillis()
        val diff = now - timestamp

        val oneMinute = 60 * 1000
        val oneHour = 60 * oneMinute
        val oneDay = 24 * oneHour

        return when {
            diff < oneMinute -> "Just now"
            diff < oneHour -> "${diff / oneMinute} minutes ago"
            diff < oneDay -> "${diff / oneHour} hours ago"
            diff < oneDay * 2 -> "Yesterday"
            else -> {
                val format = SimpleDateFormat("dd MMM", Locale.ENGLISH) // Output: 01 Jul
                format.format(Date(timestamp))
            }
        }
    }

}