package com.gramakhata.app.viewmodel

import android.content.Context
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gramakhata.app.data.repository.CustomerRepository
import com.gramakhata.app.data.repository.TransactionRepository
import com.gramakhata.app.data.settings.SettingsDataStore
import com.gramakhata.app.domain.model.Customer
import com.gramakhata.app.domain.model.LedgerTransaction
import com.gramakhata.app.domain.model.TransactionType
import com.gramakhata.app.domain.usecase.GenerateReminderMessageUseCase
import com.gramakhata.app.util.ReminderUtils
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

data class CustomerDetailUiState(
    val customer: Customer? = null,
    val balance: Double = 0.0,
    val transactions: List<LedgerTransaction> = emptyList(),
    val creditTotal: Double = 0.0,
    val debitTotal: Double = 0.0
)

@HiltViewModel
class CustomerDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val customerRepository: CustomerRepository,
    transactionRepository: TransactionRepository,
    private val settingsDataStore: SettingsDataStore,
    private val reminderMessageUseCase: GenerateReminderMessageUseCase,
    @ApplicationContext private val context: Context
) : ViewModel() {
    private val customerId: Long = savedStateHandle.get<String>("customerId")!!.toLong()

    val uiState: StateFlow<CustomerDetailUiState> = combine(
        customerRepository.observeCustomerById(customerId),
        transactionRepository.observeBalanceForCustomer(customerId),
        transactionRepository.observeTransactionsForCustomer(customerId)
    ) { customer, balance, transactions ->
        val credit = transactions.filter { it.type == TransactionType.CREDIT }.sumOf { it.amount }
        val debit = transactions.filter { it.type == TransactionType.DEBIT }.sumOf { it.amount }
        CustomerDetailUiState(customer, balance, transactions, credit, debit)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), CustomerDetailUiState())

    fun deleteCustomer(onDone: () -> Unit) {
        viewModelScope.launch {
            uiState.value.customer?.let { customerRepository.deleteCustomer(it) }
            onDone()
        }
    }

    fun sendSmsReminder() {
        viewModelScope.launch {
            val customer = uiState.value.customer ?: return@launch
            val settings = settingsDataStore.settings.first()
            val message = reminderMessageUseCase(
                settings.reminderTemplate,
                customer.name,
                settings.shopName,
                uiState.value.balance
            )
            ReminderUtils.sendSmsReminder(context, customer.phone, message)
        }
    }

    fun sendWhatsAppReminder() {
        viewModelScope.launch {
            val customer = uiState.value.customer ?: return@launch
            val settings = settingsDataStore.settings.first()
            val message = reminderMessageUseCase(
                settings.reminderTemplate,
                customer.name,
                settings.shopName,
                uiState.value.balance
            )
            ReminderUtils.sendWhatsAppReminder(context, customer.phone, message)
        }
    }
}
