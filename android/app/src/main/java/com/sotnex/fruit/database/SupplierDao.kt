package com.sotnex.fruit.database

import com.sotnex.fruit.model.Supplier
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface SupplierDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(supplier: Supplier)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(vararg suppliers: Supplier)

    @Query("SELECT * FROM suppliers ORDER BY name ASC")
    suspend fun getAll(): List<Supplier>

    @Query("SELECT * FROM suppliers WHERE id = :id")
    suspend fun getById(id: Int): Supplier?

    @Query("SELECT * FROM suppliers WHERE name LIKE :search")
    suspend fun searchByName(search: String): List<Supplier>

    @Query("DELETE FROM suppliers")
    suspend fun clearAll()
}