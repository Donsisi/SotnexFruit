package com.sotnex.fruit.database

import com.sotnex.fruit.model.Sale
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface SaleDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(sale: Sale)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(vararg sales: Sale)

    @Query("SELECT * FROM sales ORDER BY date DESC")
    suspend fun getAll(): List<Sale>

    @Query("SELECT * FROM sales WHERE productId = :productId ORDER BY date DESC")
    suspend fun getByProduct(productId: Int): List<Sale>

    @Query("SELECT * FROM sales ORDER BY date DESC LIMIT 30")
    suspend fun getRecent(): List<Sale>

    @Query("DELETE FROM sales")
    suspend fun clearAll()
}