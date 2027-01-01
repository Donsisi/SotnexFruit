package com.sotnex.fruit.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sotnex.fruit.model.Fruit
import com.sotnex.fruit.repository.SotnexRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SaleViewModel(private val repository: SotnexRepository) : ViewModel() {

    val fruits: StateFlow<List<Fruit>> = repository.observeFruits()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _lastError = MutableStateFlow<String?>(null)
    val lastError: StateFlow<String?> = _lastError

    private val _lastSaved = MutableStateFlow(false)
    val lastSaved: StateFlow<Boolean> = _lastSaved

    /** Current stock for one fruit, recomputed from real purchase/sale rows each call. */
    suspend fun stockFor(fruitId: Long): Double = repository.currentStock(fruitId)

    fun addSale(
        fruitId: Long,
        quantity: Double,
        unitPrice: Double,
        isCredit: Boolean,
        customerName: String,
        note: String
    ) {
        viewModelScope.launch {
            try {
                repository.addSale(fruitId, quantity, unitPrice, isCredit, customerName, note)
                _lastSaved.value = true
                _lastError.value = null
            } catch (e: Exception) {
                // Includes InsufficientStockException - surfaced as a real, user-visible error,
                // never a silently-accepted oversell.
                _lastError.value = e.message
            }
        }
    }

    fun clearSavedFlag() {
        _lastSaved.value = false
    }
}
