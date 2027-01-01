package com.sotnex.fruit.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.sotnex.fruit.model.Purchase
import kotlinx.coroutines.flow.Flow

@Dao
interface PurchaseDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(purchase: Purchase): Long

    @Query("SELECT * FROM purchases ORDER BY dateMillis DESC")
    fun observeAll(): Flow<List<Purchase>>

    @Query("SELECT * FROM purchases WHERE fruitId = :fruitId ORDER BY dateMillis DESC")
    suspend fun getByFruit(fruitId: Long): List<Purchase>

    @Query("SELECT * FROM purchases WHERE dateMillis BETWEEN :start AND :end ORDER BY dateMillis DESC")
    suspend fun getInRange(start: Long, end: Long): List<Purchase>

    @Query("SELECT COALESCE(SUM(quantity), 0.0) FROM purchases WHERE fruitId = :fruitId")
    suspend fun totalQuantityForFruit(fruitId: Long): Double

    @Query("SELECT COALESCE(SUM(total), 0.0) FROM purchases WHERE dateMillis BETWEEN :start AND :end")
    suspend fun totalCostInRange(start: Long, end: Long): Double

    @Query(
        """
        SELECT COALESCE(SUM(quantity), 0.0) FROM purchases
        WHERE fruitId = :fruitId AND dateMillis <= :asOf
        """
    )
    suspend fun totalQuantityForFruitAsOf(fruitId: Long, asOf: Long): Double

    /** Weighted-average cost per unit for a fruit, for real COGS calculation (not a guessed margin). */
    @Query(
        """
        SELECT CASE WHEN SUM(quantity) > 0 THEN SUM(total) / SUM(quantity) ELSE 0.0 END
        FROM purchases WHERE fruitId = :fruitId
        """
    )
    suspend fun weightedAverageCost(fruitId: Long): Double

    @Query("SELECT COALESCE(SUM(total), 0.0) FROM purchases WHERE paymentType = 'CREDIT'")
    suspend fun totalOwedToSuppliers(): Double
}
