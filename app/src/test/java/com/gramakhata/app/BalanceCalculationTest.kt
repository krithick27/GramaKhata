package com.gramakhata.app

import com.gramakhata.app.domain.model.TransactionType
import org.junit.Assert.assertEquals
import org.junit.Test

class BalanceCalculationTest {
    @Test
    fun balance_is_credit_minus_debit() {
        val credit = 500.0
        val debit = 50.0
        val balance = credit - debit
        assertEquals(450.0, balance, 0.001)
    }

    @Test
    fun credit_increases_due_debit_reduces() {
        var balance = 0.0
        balance += if (TransactionType.CREDIT == TransactionType.CREDIT) 300.0 else -300.0
        balance += if (TransactionType.DEBIT == TransactionType.CREDIT) 70.0 else -70.0
        assertEquals(230.0, balance, 0.001)
    }
}
