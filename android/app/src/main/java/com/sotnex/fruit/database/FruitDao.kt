package com.sotnex.fruit.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.sotnex.fruit.model.Fruit
import kotlinx.coroutines.flow.Flow

@Dao
interface FruitDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(fruit: Fruit): Long

    @Query("SELECT * FROM fruits ORDER BY name ASC")
    fun observeAll(): Flow<List<Fruit>>

    @Query("SELECT * FROM fruits ORDER BY name ASC")
    suspend fun getAll(): List<Fruit>

    @Query("SELECT * FROM fruits WHERE id = :id")
    suspend fun getById(id: Long): Fruit?

    @Query("SELECT * FROM fruits WHERE name LIKE '%' || :search || '%' ORDER BY name ASC")
    suspend fun searchByName(search: String): List<Fruit>

    @Query("SELECT COUNT(*) FROM fruits")
    suspend fun count(): Int
}
