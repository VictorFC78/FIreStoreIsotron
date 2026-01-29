package com.example.firestore.auxs

import android.os.Build
import androidx.annotation.RequiresApi
import java.time.Instant
import java.time.LocalDateTime
import java.time.ZoneId
import java.time.format.DateTimeFormatter

object Time {
@RequiresApi(Build.VERSION_CODES.O)
private val format =DateTimeFormatter.ofPattern("dd/MM/yyyy")
    @RequiresApi(Build.VERSION_CODES.O)
    private val formatL =DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")
    @RequiresApi(Build.VERSION_CODES.O)
    fun actualDate(): String {
        return LocalDateTime.now().format(format)
    }
    @RequiresApi(Build.VERSION_CODES.O)
    fun actualDateTimeOnMillis(): Long {
        return Instant.now().toEpochMilli()
    }
    @RequiresApi(Build.VERSION_CODES.O)
    fun convertStringDateToLong(date:String): Long {
        val localDateTime = LocalDateTime.parse("$date 00:00", formatL)
        return localDateTime.atZone(ZoneId.systemDefault())
            .toInstant()
            .toEpochMilli()
    }
    @RequiresApi(Build.VERSION_CODES.O)
    fun convertLongDateToString(date:Long): String {
        val instant = Instant.ofEpochMilli(date)
        val longDate = instant.atZone(ZoneId.systemDefault()).toLocalDate()
        return longDate.format(format)
    }
}