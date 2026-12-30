package com.sotnex.fruit.repository

import com.sotnex.fruit.database.SotnexFruitDatabase
import com.sotnex.fruit.model.Fruit
import com.sotnex.fruit.model.PurchaseEntry
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.stateFlow
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import android.content.Context

class SotnexRepository(private val database: SotnexFruitDatabase) {

    // Fruit operations
    suspend fun insertFruit(fruit: Fruit) {
        CoroutineScope(Dispatchers.IO).launch {
            database.fruitDao().insert(fruit)
        }
    }

    suspend fun getAllFruits(): List<Fruit> {
        return withContext(Dispatchers.IO) { database.fruitDao().getAll() }
    }

    suspend fun searchFruits(query: String): List<Fruit> {
        return withContext(Dispatchers.IO) { database.fruitDao().searchByName(query) }
    }

    // Purchase Entry operations
    suspend fun insertPurchaseEntry(entry: PurchaseEntry) {
        CoroutineScope(Dispatchers.IO).launch {
            database.purchaseEntryDao().insert(entry)
        }
    }

    suspend fun getPurchaseEntriesByFruit(fruitId: Int): List<PurchaseEntry> {
        return withContext(Dispatchers.IO) {
            database.purchaseEntryDao().getByFruit(fruitId)
        }
    }

    suspend fun getTodayPurchaseEntries(): List<PurchaseEntry> {
        val today = java.text.SimpleDateFormat("yyyy/MM/dd").format(java.util.Date())
        return withContext(Dispatchers.IO) {
            database.purchaseEntryDao().getByDateRange(today, today)
        }
    }

    // StateFlows for UI
    val allFruitsFlow = MutableStateFlow(getAllFruits())
    val todayPurchasesFlow = MutableStateFlow(getTodayPurchaseEntries())

    fun refreshFruits() {
        allFruitsFlow.value = getAllFruits()
    }

    fun refreshTodayPurchases() {
        todayPurchasesFlow.value = getTodayPurchaseEntries()
    }
}