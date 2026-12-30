package com.sotnex.fruit.model

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Ignore
import androidx.room.PrimaryKey

@Entity(tableName = "purchases",
    foreignKeys = ForeignKey(
        entity = Supplier::class,
        parent = ForeignKey.CASCADE,
        onDelete = ForeignKey.CASCADE
    ),
    indices = ["product_id", "supplier_id"]
)
data class Purchase(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val productId: Int,
    val quantity: Double, // kg or crates
    val unitPrice: Double, // price per unit
    val total: Double, // computed total
    val paymentType: PaymentType, // Cash or Credit
    val date: Long = System.currentTimeMillis(),
    val notes: String = ""
)

enum class PaymentType { CASH, CREDIT }