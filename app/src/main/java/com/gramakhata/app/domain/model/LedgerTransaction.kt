package com.gramakhata.app.domain.model

import com.gramakhata.app.data.local.entity.TransactionEntity

data class LedgerTransaction(
    val id: Long,
    val customerId: Long,
    val type: TransactionType,
    val amount: Double,
    val note: String?,
    val createdAt: Long
)

fun TransactionEntity.toDomain() = LedgerTransaction(
    id = id,
    customerId = customerId,
    type = type,
    amount = amount,
    note = note,
    createdAt = createdAt
)

fun LedgerTransaction.toEntity() = TransactionEntity(
    id = id,
    customerId = customerId,
    type = type,
    amount = amount,
    note = note,
    createdAt = createdAt
)
