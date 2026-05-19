package com.gramakhata.app.data.repository

import com.gramakhata.app.domain.model.CustomerDailySummary
import com.gramakhata.app.domain.model.DailyReport
import com.gramakhata.app.domain.model.TransactionType
import com.gramakhata.app.util.DateUtils
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ReportRepository @Inject constructor(
    private val transactionRepository: TransactionRepository,
    private val customerRepository: CustomerRepository
) {
    fun observeDailyReport(dayStart: Long, dayEnd: Long): Flow<DailyReport> {
        val dateLabel = DateUtils.formatDate(dayStart)
        return combine(
            transactionRepository.observeCreditTotalBetween(dayStart, dayEnd),
            transactionRepository.observeDebitTotalBetween(dayStart, dayEnd),
            transactionRepository.observeTransactionsBetween(dayStart, dayEnd),
            customerRepository.observeCustomers()
        ) { credit, debit, transactions, customers ->
            val customerMap = customers.associateBy { it.id }
            val summaries = transactions
                .groupBy { it.customerId }
                .map { (customerId, txns) ->
                    val name = customerMap[customerId]?.name ?: "Unknown"
                    CustomerDailySummary(
                        customerName = name,
                        creditTotal = txns.filter { it.type == TransactionType.CREDIT }.sumOf { it.amount },
                        debitTotal = txns.filter { it.type == TransactionType.DEBIT }.sumOf { it.amount }
                    )
                }
            DailyReport(
                dateLabel = dateLabel,
                totalCredit = credit,
                totalDebit = debit,
                netDueAdded = credit - debit,
                transactionCount = transactions.size,
                customerSummaries = summaries
            )
        }
    }
}
