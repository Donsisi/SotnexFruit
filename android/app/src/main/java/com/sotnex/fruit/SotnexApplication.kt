package com.sotnex.fruit

import android.app.Application
import com.sotnex.fruit.database.SotnexFruitDatabase
import com.sotnex.fruit.repository.SotnexRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class SotnexApplication : Application() {

    val repository: SotnexRepository by lazy {
        SotnexRepository(SotnexFruitDatabase.getInstance(this))
    }

    override fun onCreate() {
        super.onCreate()
        CoroutineScope(Dispatchers.IO).launch {
            repository.seedDefaultFruitsIfEmpty()
        }
    }
}
