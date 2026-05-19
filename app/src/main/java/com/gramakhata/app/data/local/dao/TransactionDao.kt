package com.gramakhata.app.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.gramakhata.app.data.local.entity.TransactionEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface TransactionDao {
    @Insert
    suspend fun insertTransaction(transaction: TransactionEntity): Long

    @Delete
    suspend fun deleteTransaction(transaction: TransactionEntity)

    @Query(
        """
        SELECT * FROM transactions
        WHERE customerId = :customerId
        ORDER BY createdAt DESC
        """
    )
    fun observeTransactionsForCustomer(customerId: Long): Flow<List<TransactionEntity>>

    @Query(
        """
        SELECT COALESCE(SUM(
            CASE
                WHEN type = 'CREDIT' THEN amount
                WHEN type = 'DEBIT' THEN -amount
                ELSE 0
            END
        ), 0)
        FROM transactions
        WHERE customerId = :customerId
        """
    )
    fun observeBalanceForCustomer(customerId: Long): Flow<Double>

    @Query(
        """
        SELECT COALESCE(SUM(
            CASE
                WHEN type = 'CREDIT' THEN amount
                WHEN type = 'DEBIT' THEN -amount
                ELSE 0
            END
        ), 0)
        FROM transactions
        """
    )
    fun observeTotalDue(): Flow<Double>

    @Query(
        """
        SELECT * FROM transactions
        WHERE createdAt BETWEEN :startTime AND :endTime
        ORDER BY createdAt DESC
        """
    )
    fun observeTransactionsBetween(startTime: Long, endTime: Long): Flow<List<TransactionEntity>>

    @Query(
        """
        SELECT COALESCE(SUM(amount), 0) FROM transactions
        WHERE type = 'CREDIT' AND createdAt BETWEEN :startTime AND :endTime
        """
    )
    fun observeCreditTotalBetween(startTime: Long, endTime: Long): Flow<Double>

    @Query(
        """
        SELECT COALESCE(SUM(amount), 0) FROM transactions
        WHERE type = 'DEBIT' AND createdAt BETWEEN :startTime AND :endTime
        """
    )
    fun observeDebitTotalBetween(startTime: Long, endTime: Long): Flow<Double>
}
