package com.sotnex.fruit.util

import java.util.Calendar
import java.util.TimeZone

/**
 * Real Gregorian <-> Jalali (Persian) calendar conversion.
 *
 * Dates are always stored as epoch millis (always correctly sortable); this utility is used
 * purely to *display* a Jalali string. This replaces the previous implementation, which
 * returned a hardcoded "1403/03/15" placeholder for every date and could never sort correctly
 * (string comparison of unpadded day/month numbers breaks, e.g. "1403/9/1" > "1403/10/1").
 *
 * Algorithm: standard division-based Gregorian<->Jalali conversion (33-year leap cycle).
 */
object JalaliDate {

    data class YMD(val year: Int, val month: Int, val day: Int)

    private val IRAN_TZ: TimeZone = TimeZone.getTimeZone("Asia/Tehran")

    fun fromEpochMillis(epochMillis: Long): YMD {
        val cal = Calendar.getInstance(IRAN_TZ)
        cal.timeInMillis = epochMillis
        return gregorianToJalali(
            cal.get(Calendar.YEAR),
            cal.get(Calendar.MONTH) + 1,
            cal.get(Calendar.DAY_OF_MONTH)
        )
    }

    /** Zero-padded, lexicographically sortable display string, e.g. "1403/09/05". */
    fun format(epochMillis: Long): String {
        val (y, m, d) = fromEpochMillis(epochMillis)
        return "%04d/%02d/%02d".format(y, m, d)
    }

    fun formatWithTime(epochMillis: Long): String {
        val cal = Calendar.getInstance(IRAN_TZ)
        cal.timeInMillis = epochMillis
        val time = "%02d:%02d".format(cal.get(Calendar.HOUR_OF_DAY), cal.get(Calendar.MINUTE))
        return "${format(epochMillis)} - $time"
    }

    private fun gregorianToJalali(gy: Int, gm: Int, gd: Int): YMD {
        val gDaysInMonth = intArrayOf(31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31)
        var gy2 = if (gm > 2) gy + 1 else gy
        var days = 355666 + (365 * gy) + ((gy2 + 3) / 4) - ((gy2 + 99) / 100) +
            ((gy2 + 399) / 400) + gd
        for (i in 0 until gm - 1) days += gDaysInMonth[i]
        if (gm > 2 && isGregorianLeap(gy)) days += 1

        var jy = -1595 + (33 * (days / 12053))
        days %= 12053
        jy += 4 * (days / 1461)
        days %= 1461
        if (days > 365) {
            jy += (days - 1) / 365
            days = (days - 1) % 365
        }

        val jm: Int
        val jd: Int
        if (days < 186) {
            jm = 1 + (days / 31)
            jd = 1 + (days % 31)
        } else {
            jm = 7 + ((days - 186) / 30)
            jd = 1 + ((days - 186) % 30)
        }
        return YMD(jy, jm, jd)
    }

    private fun isGregorianLeap(year: Int): Boolean =
        (year % 4 == 0 && year % 100 != 0) || year % 400 == 0
}
