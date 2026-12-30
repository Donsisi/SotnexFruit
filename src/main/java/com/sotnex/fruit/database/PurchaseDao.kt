package com.sotnex.fruit.database

import com.sotnex.fruit.model.Purchase
import com.sotnex.fruit.model.PaymentType
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface PurchaseDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(purchase: Purchase)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(vararg purchases: Purchase)

    @Query("SELECT * FROM purchases ORDER BY date DESC")
    suspend fun getAll(): List<Purchase>

    @Query("SELECT * FROM purchases WHERE productId = :productId ORDER BY date DESC")
    suspend fun getByProduct(productId: Int): List<Purchase>

    @Query("SELECT * FROM purchases WHERE paymentType = :type ORDER BY date DESC")
    suspend fun getByPaymentType(type: PaymentType): List<Purchase>

    @Query("SELECT * FROM purchases WHERE date >= :startDate AND date <= :endDate ORDER BY date DESC")
    suspend fun getInDateRange(startDate: Long, endDate: Long): List<Purchase>

    @Query("DELETE FROM purchases")
    suspend fun clearAll()
}