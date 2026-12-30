package com.sotnex.fruit.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "sales")
data class Sale(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val productId: Int,
    val quantity: Double, // kg sold
    val unitPrice: Double, // price per kg/crate
    val total: Double, // computed total
    val date: Long = System.currentTimeMillis(),
    val customerName: String = ""
)