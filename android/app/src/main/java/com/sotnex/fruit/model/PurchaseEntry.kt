package com.sotnex.fruit.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ForeignKey
import java.lang.Long

@Entity(tableName = "purchase_entries",
    foreignKeys = ForeignKey(
        entity = Fruit::class,
        parent = ForeignKey.CASCADE,
        onDelete = ForeignKey.CASCADE
    ),
    indices = ["fruit_id"]
)
data class PurchaseEntry(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val fruitId: Int,
    val quantityKg: Double,
    val unitPriceToman: Long,
    val lineTotalToman: Long,
    val dateJalali: String, // Persian date string (e.g., "1403/03/15")
    val note: String = ""
)