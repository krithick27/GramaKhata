package com.gramakhata.app.data.local

import androidx.room.TypeConverter
import com.gramakhata.app.domain.model.TransactionType

class DatabaseConverters {
    @TypeConverter
    fun fromTransactionType(value: TransactionType): String = value.name

    @TypeConverter
    fun toTransactionType(value: String): TransactionType =
        TransactionType.valueOf(value)
}
