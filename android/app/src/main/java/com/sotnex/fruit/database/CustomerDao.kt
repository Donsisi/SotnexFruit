package com.sotnex.fruit.database

import com.sotnex.fruit.model.Customer
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface CustomerDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(customer: Customer)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(vararg customers: Customer)

    @Query("SELECT * FROM customers ORDER BY name ASC")
    suspend fun getAll(): List<Customer>

    @Query("SELECT * FROM customers WHERE id = :id")
    suspend fun getById(id: Int): Customer?

    @Query("SELECT * FROM customers WHERE name LIKE :search")
    suspend fun searchByName(search: String): List<Customer>

    @Query("DELETE FROM customers")
    suspend fun clearAll()
}