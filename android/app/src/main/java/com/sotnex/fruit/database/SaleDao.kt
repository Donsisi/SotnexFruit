package com.sotnex.fruit.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.sotnex.fruit.model.Sale
import kotlinx.coroutines.flow.Flow

@Dao
interface SaleDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(sale: Sale): Long

    @Query("SELECT * FROM sales ORDER BY dateMillis DESC")
    fun observeAll(): Flow<List<Sale>>

    @Query("SELECT * FROM sales WHERE fruitId = :fruitId ORDER BY dateMillis DESC")
    suspend fun getByFruit(fruitId: Long): List<Sale>

    @Query("SELECT * FROM sales ORDER BY dateMillis DESC LIMIT :limit")
    suspend fun getRecent(limit: Int = 30): List<Sale>

    @Query("SELECT * FROM sales WHERE dateMillis BETWEEN :start AND :end ORDER BY dateMillis DESC")
    suspend fun getInRange(start: Long, end: Long): List<Sale>

    @Query("SELECT COALESCE(SUM(quantity), 0.0) FROM sales WHERE fruitId = :fruitId")
    suspend fun totalQuantityForFruit(fruitId: Long): Double

    @Query("SELECT COALESCE(SUM(total), 0.0) FROM sales WHERE dateMillis BETWEEN :start AND :end")
    suspend fun totalRevenueInRange(start: Long, end: Long): Double

    @Query("SELECT COALESCE(SUM(quantity), 0.0) FROM sales WHERE fruitId = :fruitId AND dateMillis BETWEEN :start AND :end")
    suspend fun totalQuantityInRange(fruitId: Long, start: Long, end: Long): Double

    @Query("SELECT COALESCE(SUM(total), 0.0) FROM sales WHERE isCredit = 1")
    suspend fun totalOwedByCustomers(): Double
}
