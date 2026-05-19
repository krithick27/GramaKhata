package com.gramakhata.app.data.repository

import com.gramakhata.app.data.local.dao.CustomerDao
import com.gramakhata.app.data.local.dao.TransactionDao
import com.gramakhata.app.data.local.entity.CustomerEntity
import com.gramakhata.app.domain.model.Customer
import com.gramakhata.app.domain.model.CustomerWithBalance
import com.gramakhata.app.domain.model.toDomain
import com.gramakhata.app.domain.model.toEntity
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CustomerRepository @Inject constructor(
    private val customerDao: CustomerDao,
    private val transactionDao: TransactionDao
) {
    fun observeCustomers(): Flow<List<Customer>> =
        customerDao.observeCustomers().map { list -> list.map { it.toDomain() } }

    fun searchCustomers(query: String): Flow<List<Customer>> =
        if (query.isBlank()) {
            observeCustomers()
        } else {
            customerDao.searchCustomers(query).map { list -> list.map { it.toDomain() } }
        }

    fun observeCustomerById(customerId: Long): Flow<Customer?> =
        customerDao.observeCustomerById(customerId).map { it?.toDomain() }

    @OptIn(ExperimentalCoroutinesApi::class)
    fun observeCustomersWithBalance(): Flow<List<CustomerWithBalance>> =
        customerDao.observeCustomers().flatMapLatest { customers ->
            if (customers.isEmpty()) {
                flowOf(emptyList())
            } else {
                combine(
                    customers.map { customer ->
                        combine(
                            transactionDao.observeBalanceForCustomer(customer.id),
                            transactionDao.observeTransactionsForCustomer(customer.id)
                        ) { balance, transactions ->
                            CustomerWithBalance(
                                customer = customer.toDomain(),
                                balance = balance,
                                lastTransactionAt = transactions.firstOrNull()?.createdAt
                            )
                        }
                    }
                ) { rows -> rows.toList() }
            }
        }

    suspend fun insertCustomer(customer: Customer): Long =
        customerDao.insertCustomer(customer.copy(updatedAt = System.currentTimeMillis()).toEntity())

    suspend fun updateCustomer(customer: Customer) {
        customerDao.updateCustomer(
            customer.copy(updatedAt = System.currentTimeMillis()).toEntity()
        )
    }

    suspend fun deleteCustomer(customer: Customer) {
        customerDao.deleteCustomer(customer.toEntity())
    }
}
