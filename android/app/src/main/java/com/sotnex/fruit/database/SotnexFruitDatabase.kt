package com.sotnex.fruit.database

import androidx.room.Database
import androidx.room.TypeConverters
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportPackage
import com.sotnex.fruit.model.Fruit
import com.sotnex.fruit.model.PurchaseEntry
import com.sotnex.fruit.model.Expense
import com.sotnex.fruit.model.Product
import com.sotnex.fruit.model.Purchase
import com.sotnex.fruit.model.Sale
import com.sotnex.fruit.model.Supplier

const val DATABASE_VERSION = 1
const val DATABASE_NAME = "sotnexfruit-db"

@Database(entities = [Fruit::class, PurchaseEntry::class, Product::class, Purchase::class, Sale::class, Supplier::class, Expense::class], version = DATABASE_VERSION, exportSchema = false)
@TypeConverters(TypeConverters::class)
abstract class SotnexFruitDatabase : RoomDatabase() {

    abstract fun fruitDao(): FruitDao
    abstract fun purchaseEntryDao(): PurchaseEntryDao
    abstract fun productDao(): ProductDao
    abstract fun purchaseDao(): PurchaseDao
    abstract fun saleDao(): SaleDao
    abstract fun supplierDao(): SupplierDao
    abstract fun expenseDao(): ExpenseDao

    // Migration placeholder - in production would handle schema updates
    companion object {
        @Volatile
        private var INSTANCE: SotnexFruitDatabase? = null

        fun getInstance(context: android.content.Context): SotnexFruitDatabase {
            return synchronized(this) {
                INSTANCE ?: run {
                    INSTANCE = Room.databaseBuilder(
                        context.applicationContext,
                        SotnexFruitDatabase::class.java,
                        DATABASE_NAME
                    ).fallbackToDestructiveMigration().build()
                }
            }
        }
    }
}