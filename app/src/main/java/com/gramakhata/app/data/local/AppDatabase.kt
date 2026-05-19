package com.gramakhata.app.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.gramakhata.app.data.local.dao.CustomerDao
import com.gramakhata.app.data.local.dao.TransactionDao
import com.gramakhata.app.data.local.entity.CustomerEntity
import com.gramakhata.app.data.local.entity.TransactionEntity

@Database(
    entities = [CustomerEntity::class, TransactionEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(DatabaseConverters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun customerDao(): CustomerDao
    abstract fun transactionDao(): TransactionDao
}
