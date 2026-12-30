package com.sotnex.fruit.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "fruits")
data class Fruit(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String, // Persian name (e.g., "سیب", "پرتقال")
    val emoji: String, // emoji representation (e.g., "🍎")
    val category: String, // e.g., "جadu", "حرفه", "بسیار популярные"
    val isCustom: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)