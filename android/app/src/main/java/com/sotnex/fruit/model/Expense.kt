package com.sotnex.fruit.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "expenses")
data class Expense(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val description: String,
    val amount: Double,
    val category: String, // fuel, market_fees, transport, etc.
    val date: Long = System.currentTimeMillis()
)