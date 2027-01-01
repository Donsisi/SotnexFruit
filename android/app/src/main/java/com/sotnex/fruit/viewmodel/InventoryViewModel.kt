package com.sotnex.fruit.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sotnex.fruit.model.Fruit
import com.sotnex.fruit.repository.SotnexRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch

data class InventoryRow(val fruit: Fruit, val stock: Double)

class InventoryViewModel(private val repository: SotnexRepository) : ViewModel() {

    private val _rows = MutableStateFlow<List<InventoryRow>>(emptyList())
    val rows: StateFlow<List<InventoryRow>> = _rows.asStateFlow()

    private val _query = MutableStateFlow("")
    val query: StateFlow<String> = _query.asStateFlow()

    init {
        refresh()
        viewModelScope.launch {
            combine(repository.observePurchases(), repository.observeSales()) { _, _ -> Unit }
                .collect { refresh() }
        }
    }

    fun setQuery(q: String) {
        _query.value = q
    }

    fun refresh() {
        viewModelScope.launch {
            val stocks = repository.stockForAllFruits()
            val fruits = repository.getAllFruits()
            val q = _query.value.trim()
            _rows.value = fruits
                .filter { q.isEmpty() || it.name.contains(q) }
                .map { InventoryRow(it, stocks[it.id] ?: 0.0) }
                .sortedBy { it.fruit.name }
        }
    }
}
