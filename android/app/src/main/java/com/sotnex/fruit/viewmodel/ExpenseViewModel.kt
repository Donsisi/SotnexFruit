package com.sotnex.fruit.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sotnex.fruit.model.Expense
import com.sotnex.fruit.repository.SotnexRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ExpenseViewModel(private val repository: SotnexRepository) : ViewModel() {

    val expenses: StateFlow<List<Expense>> = repository.observeExpenses()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun addExpense(description: String, amount: Double, category: String) {
        viewModelScope.launch {
            repository.addExpense(Expense(description = description, amount = amount, category = category))
        }
    }
}
