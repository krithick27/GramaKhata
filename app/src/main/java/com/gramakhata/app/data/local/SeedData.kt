package com.gramakhata.app.data.local

import com.gramakhata.app.data.local.dao.CustomerDao
import com.gramakhata.app.data.local.dao.TransactionDao
import com.gramakhata.app.data.local.entity.CustomerEntity
import com.gramakhata.app.data.local.entity.TransactionEntity
import com.gramakhata.app.domain.model.TransactionType
import kotlinx.coroutines.flow.first

suspend fun seedDemoDataIfEmpty(
    customerDao: CustomerDao,
    transactionDao: TransactionDao
) {
    if (customerDao.observeCustomers().first().isNotEmpty()) return

    val rameshId = customerDao.insertCustomer(
        CustomerEntity(name = "Ramesh Kirana", phone = "9876543210")
    )
    val lakshmiId = customerDao.insertCustomer(
        CustomerEntity(name = "Lakshmi Stores", phone = "9123456780")
    )
    val sureshId = customerDao.insertCustomer(
        CustomerEntity(name = "Suresh Tea Stall", phone = "9988776655")
    )
    val meenaId = customerDao.insertCustomer(
        CustomerEntity(name = "Meena Vegetables", phone = "9090909090")
    )

    transactionDao.insertTransaction(
        TransactionEntity(customerId = rameshId, type = TransactionType.CREDIT, amount = 500.0, note = "Monthly groceries")
    )
    transactionDao.insertTransaction(
        TransactionEntity(customerId = rameshId, type = TransactionType.DEBIT, amount = 50.0, note = "Partial payment")
    )
    transactionDao.insertTransaction(
        TransactionEntity(customerId = sureshId, type = TransactionType.CREDIT, amount = 300.0, note = "Tea powder")
    )
    transactionDao.insertTransaction(
        TransactionEntity(customerId = sureshId, type = TransactionType.DEBIT, amount = 70.0, note = "Paid cash")
    )
    transactionDao.insertTransaction(
        TransactionEntity(customerId = meenaId, type = TransactionType.CREDIT, amount = 120.0, note = "Supplies")
    )
    // Lakshmi Stores stays settled (no transactions)
}
