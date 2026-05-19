package com.gramakhata.app.domain.usecase

import com.gramakhata.app.util.CurrencyUtils
import com.gramakhata.app.util.ReminderUtils
import javax.inject.Inject

class GenerateReminderMessageUseCase @Inject constructor() {
    operator fun invoke(
        template: String,
        customerName: String,
        shopName: String,
        balance: Double
    ): String = ReminderUtils.buildMessage(
        template = template,
        customerName = customerName,
        shopName = shopName,
        amount = CurrencyUtils.format(balance)
    )
}
