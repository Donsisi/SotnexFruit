package com.sotnex.fruit.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sotnex.fruit.repository.SotnexRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.Calendar

enum class AnalyticsPeriod { TODAY, WEEK, MONTH }

class AnalyticsViewModel(private val repository: SotnexRepository) : ViewModel() {

    private val _period = MutableStateFlow(AnalyticsPeriod.TODAY)
    val period: StateFlow<AnalyticsPeriod> = _period.asStateFlow()

    private val _report = MutableStateFlow<SotnexRepository.PeriodReport?>(null)
    val report: StateFlow<SotnexRepository.PeriodReport?> = _report.asStateFlow()

    init {
        load()
    }

    fun setPeriod(p: AnalyticsPeriod) {
        _period.value = p
        load()
    }

    private fun rangeFor(p: AnalyticsPeriod): Pair<Long, Long> {
        val cal = Calendar.getInstance()
        cal.set(Calendar.HOUR_OF_DAY, 0); cal.set(Calendar.MINUTE, 0)
        cal.set(Calendar.SECOND, 0); cal.set(Calendar.MILLISECOND, 0)
        val end = System.currentTimeMillis()
        when (p) {
            AnalyticsPeriod.TODAY -> {}
            AnalyticsPeriod.WEEK -> cal.add(Calendar.DAY_OF_YEAR, -7)
            AnalyticsPeriod.MONTH -> cal.add(Calendar.DAY_OF_YEAR, -30)
        }
        return cal.timeInMillis to end
    }

    private fun load() {
        viewModelScope.launch {
            val (start, end) = rangeFor(_period.value)
            _report.value = repository.periodReport(start, end)
        }
    }
}
