package com.sotnex.fruit.repository

import com.sotnex.fruit.database.SotnexFruitDatabase
import com.sotnex.fruit.model.Expense
import com.sotnex.fruit.model.Fruit
import com.sotnex.fruit.model.PaymentType
import com.sotnex.fruit.model.Purchase
import com.sotnex.fruit.model.Sale
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

/** Thrown when a sale would take a fruit's stock below zero. The UI surfaces this as a real error
 *  rather than silently allowing it, per spec: "جلوگیری از فروش بیشتر از موجودی". */
class InsufficientStockException(val fruitName: String, val available: Double) :
    Exception("موجودی $fruitName کافی نیست (موجودی فعلی: $available)")

class SotnexRepository(private val db: SotnexFruitDatabase) {

    // ---- Fruits ----
    fun observeFruits(): Flow<List<Fruit>> = db.fruitDao().observeAll()
    suspend fun getAllFruits(): List<Fruit> = withContext(Dispatchers.IO) { db.fruitDao().getAll() }
    suspend fun getFruit(id: Long): Fruit? = withContext(Dispatchers.IO) { db.fruitDao().getById(id) }
    suspend fun searchFruits(query: String): List<Fruit> =
        withContext(Dispatchers.IO) { db.fruitDao().searchByName(query) }

    suspend fun addFruit(fruit: Fruit): Long = withContext(Dispatchers.IO) { db.fruitDao().insert(fruit) }

    suspend fun seedDefaultFruitsIfEmpty() = withContext(Dispatchers.IO) {
        if (db.fruitDao().count() == 0) {
            val defaults = listOf(
                Fruit(name = "سیب", emoji = "🍎"),
                Fruit(name = "موز", emoji = "🍌"),
                Fruit(name = "پرتقال", emoji = "🍊"),
                Fruit(name = "هندوانه", emoji = "🍉"),
                Fruit(name = "انگور", emoji = "🍇"),
                Fruit(name = "خیار", emoji = "🥒"),
                Fruit(name = "گوجه فرنگی", emoji = "🍅"),
                Fruit(name = "سیب‌زمینی", emoji = "🥔")
            )
            defaults.forEach { db.fruitDao().insert(it) }
        }
    }

    // ---- Inventory (computed from real purchase/sale rows, never a stored counter) ----
    suspend fun currentStock(fruitId: Long): Double = withContext(Dispatchers.IO) {
        val purchased = db.purchaseDao().totalQuantityForFruit(fruitId)
        val sold = db.saleDao().totalQuantityForFruit(fruitId)
        purchased - sold
    }

    suspend fun stockForAllFruits(): Map<Long, Double> = withContext(Dispatchers.IO) {
        db.fruitDao().getAll().associate { fruit ->
            fruit.id to (db.purchaseDao().totalQuantityForFruit(fruit.id) - db.saleDao().totalQuantityForFruit(fruit.id))
        }
    }

    // ---- Purchases ----
    fun observePurchases(): Flow<List<Purchase>> = db.purchaseDao().observeAll()

    suspend fun addPurchase(
        fruitId: Long,
        quantity: Double,
        unitPrice: Double,
        paymentType: PaymentType,
        supplierName: String = "",
        note: String = ""
    ): Long = withContext(Dispatchers.IO) {
        db.purchaseDao().insert(
            Purchase(
                fruitId = fruitId,
                quantity = quantity,
                unitPrice = unitPrice,
                total = quantity * unitPrice,
                paymentType = paymentType,
                supplierName = supplierName,
                note = note
            )
        )
    }

    // ---- Sales ----
    fun observeSales(): Flow<List<Sale>> = db.saleDao().observeAll()
    suspend fun getRecentSales(limit: Int = 30): List<Sale> =
        withContext(Dispatchers.IO) { db.saleDao().getRecent(limit) }

    /** Throws [InsufficientStockException] if [quantity] exceeds current stock - never allows
     *  overselling (spec: "جلوگیری از فروش بیشتر از موجودی"). */
    suspend fun addSale(
        fruitId: Long,
        quantity: Double,
        unitPrice: Double,
        isCredit: Boolean = false,
        customerName: String = "",
        note: String = ""
    ): Long = withContext(Dispatchers.IO) {
        val fruit = db.fruitDao().getById(fruitId)
        val available = db.purchaseDao().totalQuantityForFruit(fruitId) - db.saleDao().totalQuantityForFruit(fruitId)
        if (quantity > available) {
            throw InsufficientStockException(fruit?.name ?: "این کالا", available)
        }
        db.saleDao().insert(
            Sale(
                fruitId = fruitId,
                quantity = quantity,
                unitPrice = unitPrice,
                total = quantity * unitPrice,
                isCredit = isCredit,
                customerName = customerName,
                note = note
            )
        )
    }

    // ---- Expenses ----
    fun observeExpenses(): Flow<List<Expense>> = db.expenseDao().observeAll()
    suspend fun addExpense(expense: Expense) = withContext(Dispatchers.IO) { db.expenseDao().insert(expense) }
    suspend fun totalExpenses(start: Long, end: Long): Double =
        withContext(Dispatchers.IO) { db.expenseDao().totalInRange(start, end) }

    // ---- Debt (spec 3.5): owed to suppliers vs owed by customers ----
    suspend fun totalOwedToSuppliers(): Double = withContext(Dispatchers.IO) { db.purchaseDao().totalOwedToSuppliers() }
    suspend fun totalOwedByCustomers(): Double = withContext(Dispatchers.IO) { db.saleDao().totalOwedByCustomers() }

    // ---- Analytics: real net profit = revenue - COGS (weighted-avg purchase cost) - expenses.
    // Never "سود خالص را بدون محاسبه معتبر بهای تمام‌شده نمایش نده": COGS is computed per sold
    // unit from actual purchase prices, not guessed from a margin percentage.
    data class PeriodReport(
        val revenue: Double,
        val costOfGoodsSold: Double,
        val expenses: Double,
        val netProfit: Double,
        val cashOwedToSuppliers: Double,
        val cashOwedByCustomers: Double
    )

    suspend fun periodReport(start: Long, end: Long): PeriodReport = withContext(Dispatchers.IO) {
        val sales = db.saleDao().getInRange(start, end)
        val revenue = sales.sumOf { it.total }
        val cogs = sales.sumOf { it.quantity * db.purchaseDao().weightedAverageCost(it.fruitId) }
        val expenses = db.expenseDao().totalInRange(start, end)
        PeriodReport(
            revenue = revenue,
            costOfGoodsSold = cogs,
            expenses = expenses,
            netProfit = revenue - cogs - expenses,
            cashOwedToSuppliers = db.purchaseDao().totalOwedToSuppliers(),
            cashOwedByCustomers = db.saleDao().totalOwedByCustomers()
        )
    }
}
