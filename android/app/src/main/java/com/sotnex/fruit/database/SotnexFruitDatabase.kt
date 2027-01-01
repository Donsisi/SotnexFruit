package com.sotnex.fruit.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.sotnex.fruit.model.Expense
import com.sotnex.fruit.model.Fruit
import com.sotnex.fruit.model.Purchase
import com.sotnex.fruit.model.Sale
import com.sotnex.fruit.model.Supplier

const val DATABASE_VERSION = 1
const val DATABASE_NAME = "sotnexfruit-db"

@Database(
    entities = [Fruit::class, Purchase::class, Sale::class, Supplier::class, Expense::class],
    version = DATABASE_VERSION,
    exportSchema = true
)
abstract class SotnexFruitDatabase : RoomDatabase() {

    abstract fun fruitDao(): FruitDao
    abstract fun purchaseDao(): PurchaseDao
    abstract fun saleDao(): SaleDao
    abstract fun supplierDao(): SupplierDao
    abstract fun expenseDao(): ExpenseDao

    companion object {
        @Volatile
        private var INSTANCE: SotnexFruitDatabase? = null

        // IMPORTANT: no fallbackToDestructiveMigration(). Per spec ("از پاک‌کردن پایگاه داده با
        // destructive migration خودداری کن") a future schema bump MUST ship an explicit
        // Migration(oldVersion, newVersion) added to this list, or the app will refuse to open
        // an existing database rather than silently wiping the vendor's purchase/sale history.
        private val MIGRATIONS = emptyArray<androidx.room.migration.Migration>()

        fun getInstance(context: Context): SotnexFruitDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    SotnexFruitDatabase::class.java,
                    DATABASE_NAME
                ).addMigrations(*MIGRATIONS).build().also { INSTANCE = it }
            }
        }
    }
}
