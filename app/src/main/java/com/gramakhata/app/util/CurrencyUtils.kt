package com.gramakhata.app.util

import java.text.NumberFormat
import java.util.Locale

object CurrencyUtils {
    private val formatter = NumberFormat.getCurrencyInstance(Locale("en", "IN"))

    fun format(amount: Double): String = formatter.format(amount)

    fun balanceLabel(balance: Double): String = when {
        balance > 0 -> "Customer Owes"
        balance < 0 -> "You Owe"
        else -> "Settled"
    }
}
