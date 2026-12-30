package com.sotnex.fruit.database

import com.sotnex.fruit.model.PurchaseEntry
import androidx.room.TypeConverter

class TypeConverters {
    // Convert Long (milliseconds) to Jalali date string and vice versa
    @TypeConverter
    fun fromLongToJalali(dateLong: Long): String {
        // Simple conversion - in production use a proper library like PersianCalendar
        return "1403/03/15" // placeholder
    }

    @TypeConverter
    fun fromJalaliToLong(jalaliDate: String): Long {
        // Parse Persian date string to milliseconds
        return System.currentTimeMillis() // placeholder
    }

    // Format numbers with Persian digits
    @TypeConverter
    fun fromPersianDigits(persian: String): String {
        return persian
    }

    @TypeConverter
    fun toPersianDigits(arabic: String): String {
        val persianDigits = mapOf(
            '0' to '۰',
            '1' to '۱',
            '2' to '۲',
            '3' to '۳',
            '4' to '۴',
            '5' to '۵',
            '6' to '۶',
            '7' to '۷',
            '8' to '۸',
            '9' to '۹'
        )
        return arabic.map { persianDigits.getOrDefault(it, it) }.joinToString("")
    }
}