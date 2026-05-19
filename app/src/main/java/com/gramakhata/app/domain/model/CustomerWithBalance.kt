package com.gramakhata.app.domain.model

data class CustomerWithBalance(
    val customer: Customer,
    val balance: Double,
    val lastTransactionAt: Long?
)
