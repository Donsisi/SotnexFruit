package com.sotnex.fruit.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.sotnex.fruit.repository.SotnexRepository

/** Simple manual-DI factory (no Hilt in this module) shared by every screen's ViewModel. */
class ViewModelFactory(private val repository: SotnexRepository) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(PurchaseViewModel::class.java) -> PurchaseViewModel(repository) as T
            modelClass.isAssignableFrom(SaleViewModel::class.java) -> SaleViewModel(repository) as T
            modelClass.isAssignableFrom(InventoryViewModel::class.java) -> InventoryViewModel(repository) as T
            modelClass.isAssignableFrom(ExpenseViewModel::class.java) -> ExpenseViewModel(repository) as T
            modelClass.isAssignableFrom(AnalyticsViewModel::class.java) -> AnalyticsViewModel(repository) as T
            else -> throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
        }
    }
}
