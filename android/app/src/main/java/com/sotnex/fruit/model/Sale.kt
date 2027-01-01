package com.sotnex.fruit.model

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

/** One outbound sale line (spec 3.3), linked to [Fruit] by stable id, same rationale as [Purchase]. */
@Entity(
    tableName = "sales",
    foreignKeys = [
        ForeignKey(
            entity = Fruit::class,
            parentColumns = ["id"],
            childColumns = ["fruitId"],
            onDelete = ForeignKey.RESTRICT
        )
    ],
    indices = [Index("fruitId"), Index("dateMillis")]
)
data class Sale(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val fruitId: Long,
    val quantity: Double,
    val unitPrice: Double,
    val total: Double,
    val isCredit: Boolean = false,
    val customerName: String = "",
    val note: String = "",
    val dateMillis: Long = System.currentTimeMillis()
)
