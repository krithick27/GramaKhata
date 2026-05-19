package com.gramakhata.app

import android.app.Application
import com.gramakhata.app.data.local.dao.CustomerDao
import com.gramakhata.app.data.local.dao.TransactionDao
import com.gramakhata.app.data.local.seedDemoDataIfEmpty
import dagger.hilt.android.HiltAndroidApp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltAndroidApp
class GramaKhataApp : Application() {
    @Inject lateinit var customerDao: CustomerDao
    @Inject lateinit var transactionDao: TransactionDao

    private val appScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    override fun onCreate() {
        super.onCreate()
        if (BuildConfig.SEED_DEMO_DATA) {
            appScope.launch {
                seedDemoDataIfEmpty(customerDao, transactionDao)
            }
        }
    }
}
