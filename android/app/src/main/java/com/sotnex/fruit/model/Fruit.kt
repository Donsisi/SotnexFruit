package com.sotnex.fruit.model

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Canonical fruit/vegetable catalogue entry. Every [Purchase] and [Sale] row links back to a
 * Fruit via its stable [id] (per spec: "ارتباط خرید و فروش با شناسه پایدار میوه حفظ شود"),
 * so renaming a fruit never breaks historical records.
 */
@Entity(tableName = "fruits")
data class Fruit(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val emoji: String = "🍏",
    val unit: String = "kg",
    val shelfLifeDays: Int = 7,
    val isCustom: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)
