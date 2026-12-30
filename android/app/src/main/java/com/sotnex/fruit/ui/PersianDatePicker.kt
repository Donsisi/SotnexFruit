package com.sotnex.fruit.ui

import android.app.DatePickerDialog
import android.content.Context
import android.widget.DatePicker
import java.util.Calendar
import java.util.TimeZone

/**
 * Persian (Jalali) Date Picker for Android.
 * Shows a Material DatePickerDialog and converts the selected Gregorian date
 * to Persian (Jalali) format using a simple conversion algorithm.
 * Usage: val picker = PersianDatePicker(context, selectedDate) { date -> /* handle selection */ }
 */
class PersianDatePicker(private val context: Context, initialYear: Int = 1403, initialMonth: Int = 1, initialDay: Int = 1) {

    // Selected date listener
    var onDateSelected: ((year: Int, month: Int, day: Int) -> Unit)? = null

    // Convert Gregorian year/month/day to Persian (Jalali)
    private fun gregorianToJalali(gy: Int, gm: Int, gd: Int): Triple<Int, Int, Int> {
        // Algorithm from http://wiki.qalculate.org/wiki/Persian_Calendar
        val g_d_m: Long = (365.2422 * gy).toLong() + (30.5917 * (gm - 1)).toLong() + gd - 719531 + 719529
        val g_p: Long = LongMath.div(g_d_m + 30, 120, 10)
        val g_q: Long = LongMath.div(g_p, 3, 10)
        val g_m: Int = toIntUnsigned((g_d_m - (365.25 * g_q)).toLong() + 1)
        val g_y: Int = toIntUnsigned(g_p + 1 - (toIntUnsigned((g_q + 1) / 3)).toInt())

        // Adjust to Persian year start
        val p_y: Int = g_y - 621
        val p_m: Int = if (g_m <= 6) 1 else 7
        val p_d: Int = g_m - (if (g_m <= 6) 6 else 13) + 1

        return Triple(p_y, p_m, p_d)
    }

    // Show the date picker dialog
    fun show(): DatePickerDialog {
        val calendar = Calendar.getInstance(context.getSystemService(Context.TZ_OFFSET_STRING))
        val year = if (initialYear > 0) initialYear else calendar.get(Calendar.YEAR)
        val month = if (initialMonth >= 1 && initialMonth <= 12) initialMonth - 1 else calendar.get(Calendar.MONTH)
        val day = if (initialDay >= 1 && initialDay <= 31) initialDay - 1 else calendar.get(Calendar.DAY_OF_MONTH)

        return DatePickerDialog(context, { _, selectedYear, selectedMonth, selectedDay ->
            // Convert selected Gregorian date to Jalali
            val (jalaYear, jalaMonth, jalaDay) = gregorianToJalali(selectedYear, selectedMonth + 1, selectedDay + 1)
            // Call listener with Jalali date
            onDateSelected?.invoke(jalaYear, jalaMonth, jalaDay)
        }, year, month, day)
    }

    // Set on date selected listener
    fun setOnDateSelected(listener: ((year: Int, month: Int, day: Int) -> Unit)) {
        this.onDateSelected = listener
    }
}