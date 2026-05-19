package com.gramakhata.app.domain.model

data class DailyReport(
    val dateLabel: String,
    val totalCredit: Double,
    val totalDebit: Double,
    val netDueAdded: Double,
    val transactionCount: Int,
    val customerSummaries: List<CustomerDailySummary>
)

data class CustomerDailySummary(
    val customerName: String,
    val creditTotal: Double,
    val debitTotal: Double
)
