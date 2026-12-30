package com.sotnex.fruit.viewmodel

import com.sotnex.fruit.database.SotnexFruitDatabase
import com.sotnex.fruit.model.Fruit
import com.sotnex.fruit.model.PurchaseEntry
import com.sotnex.fruit.repository.SotnexRepository
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.async
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch
import java.text.DecimalFormat

class PurchaseViewModel(repository: SotnexRepository) : ViewModel() {

    // StateFlows for UI
    val allFruits: List<Fruit> = repository.allFruitsFlow.value ?: emptyList()
    val todayPurchases: List<PurchaseEntry> = repository.todayPurchasesFlow.value ?: emptyList()

    // Summary state
    private val _todayTotalKg = MutableStateFlow(0.0)
    val todayTotalKg: StateFlow<Double> = _todayTotalKg

    private val _todayTotalPrice = MutableStateFlow(0L)
    val todayTotalPrice: StateFlow<Long> = _todayTotalPrice

    initViewModelScope {
        // Collect and compute summaries on init
        viewModelScope.launch {
            computeSummaries()
        }
    }

    private fun computeSummaries() {
        val purchases = todayPurchases
        val totalKg = purchases.sumByOrNull { it.quantityKg } ?: 0.0
        val totalPrice = purchases.sumByOrNull { it.lineTotalToman } ?: 0L

        _todayTotalKg.value = totalKg
        _todayTotalPrice.value = totalPrice
    }

    // Action: Add new purchase entry
    fun addPurchase(fruitId: Int, quantityKg: Double, unitPriceToman: Long, note: String) {
        val entry = PurchaseEntry(
            fruitId = fruitId,
            quantityKg = quantityKg,
            unitPriceToman = unitPriceToman,
            lineTotalToman = (quantityKg * unitPriceToman).toLong(),
            dateJalali = java.text.SimpleDateFormat("yyyy/MM/dd").format(java.util.Date()),
            note = note
        )
        repository.insertPurchaseEntry(entry)
        computeSummaries()
    }

    // Action: Delete purchase entry
    fun deletePurchase(entry: PurchaseEntry) {
        repository.deletePurchaseEntry(entry)
        computeSummaries()
    }

    // Action: Refresh data
    fun refresh() {
        repository.refreshFruits()
        repository.refreshTodayPurchases()
        computeSummaries()
    }
}