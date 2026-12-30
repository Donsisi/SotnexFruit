package com.sotnex.fruit.viewmodel

import com.sotnex.fruit.database.SotnexFruitDatabase
import com.sotnex.fruit.model.Expense
import com.sotnex.fruit.repository.SotnexRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

class ExpenseViewModel(repository: SotnexRepository) : ViewModel() {

    private val _allExpenses = flow {
        repository.getAllExpenses().collect { list ->
            emit(list)
        }
    }

    val allExpenses: Flow<List<Expense>> = _allExpenses

    private val _expensesByCategory = flow {
        repository.getExpensesByCategory("fuel").collect { list ->
            emit(list)
        }
        repository.getExpensesByCategory("market_fees").collect { list ->
            emit(list)
        }
        repository.getExpensesByCategory("transport").collect { list ->
            emit(list)
        }
    }

    val expensesByCategory: Flow<List<List<Expense>>> = _expensesByCategory

    fun insertExpense(expense: Expense) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.insertExpense(expense)
        }
    }

    fun getTotalExpenses(): Double {
        return repository.getTotalExpenses()
    }
}