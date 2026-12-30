package com.sotnex.fruit.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "products")
data class Product(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val unit: String, // "kg" or "crate"
    val shelfLifeDays: Int, // for perishability alerts
    createdAt: Long = System.currentTimeMillis()
)