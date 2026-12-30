package com.sotnex.fruit

import android.app.Application
import com.sotnex.fruit.database.SotnexFruitDatabase

class SotnexApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        // Initialize the database on application startup
        // The database is lazily created on first use via SotnexFruitDatabase.getInstance()
    }
}