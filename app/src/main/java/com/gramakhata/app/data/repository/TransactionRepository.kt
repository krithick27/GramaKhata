package com.gramakhata.app.data.repository

import com.gramakhata.app.data.local.dao.TransactionDao
import com.gramakhata.app.domain.model.LedgerTransaction
import com.gramakhata.app.domain.model.toDomain
import com.gramakhata.app.domain.model.toEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TransactionRepository @Inject constructor(
    private val transactionDao: TransactionDao
) {
    fun observeTransactionsForCustomer(customerId: Long): Flow<List<LedgerTransaction>> =
        transactionDao.observeTransactionsForCustomer(customerId)
            .map { list -> list.map { it.toDomain() } }

    fun observeBalanceForCustomer(customerId: Long): Flow<Double> =
        transactionDao.observeBalanceForCustomer(customerId)

    fun observeTotalDue(): Flow<Double> = transactionDao.observeTotalDue()

    fun observeTransactionsBetween(startTime: Long, endTime: Long): Flow<List<LedgerTransaction>> =
        transactionDao.observeTransactionsBetween(startTime, endTime)
            .map { list -> list.map { it.toDomain() } }

    fun observeCreditTotalBetween(startTime: Long, endTime: Long): Flow<Double> =
        transactionDao.observeCreditTotalBetween(startTime, endTime)

    fun observeDebitTotalBetween(startTime: Long, endTime: Long): Flow<Double> =
        transactionDao.observeDebitTotalBetween(startTime, endTime)

    suspend fun insertTransaction(transaction: LedgerTransaction): Long =
        transactionDao.insertTransaction(transaction.toEntity())

    suspend fun deleteTransaction(transaction: LedgerTransaction) {
        transactionDao.deleteTransaction(transaction.toEntity())
    }
}
