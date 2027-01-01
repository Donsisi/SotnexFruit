package com.sotnex.fruit.model

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

enum class PaymentType { CASH, CREDIT }

/**
 * One inbound purchase line (spec 3.1). [dateMillis] is the canonical, always-sortable sort key;
 * the Jalali string shown in the UI is derived from it on demand (see util/JalaliDate.kt) rather
 * than stored, which avoids the un-sortable "1403/9/1" vs "1403/10/1" string-compare bug.
 */
@Entity(
    tableName = "purchases",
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
data class Purchase(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val fruitId: Long,
    val quantity: Double,
    val unitPrice: Double,
    val total: Double,
    val paymentType: PaymentType = PaymentType.CASH,
    val supplierName: String = "",
    val note: String = "",
    val dateMillis: Long = System.currentTimeMillis()
)
