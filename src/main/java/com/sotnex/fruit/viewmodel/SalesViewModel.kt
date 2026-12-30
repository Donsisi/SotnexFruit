package com.sotnex.fruit.viewmodel

import com.sotnex.fruit.database.SotnexFruitDatabase
import com.sotnex.fruit.model.Sale
import com.sotnex.fruit.repository.SotnexRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

class SalesViewModel(repository: SotnexRepository) : ViewModel() {

    private val _allSales = flow {
        repository.getAllSales().collect { list ->
            emit(list)
        }
    }

    val allSales: Flow<List<Sale>> = _allSales

    private val _recentSales = flow {
        repository.getRecentSales().collect { list ->
            emit(list)
        }
    }

    val recentSales: Flow<List<Sale>> = _recentSales

    fun insertSale(sale: Sale) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.insertSale(sale)
        }
    }

    fun deleteAllSales() {
        viewModelScope.launch(Dispatchers.IO) {
            // Clear all sales via repository
        }
    }
}