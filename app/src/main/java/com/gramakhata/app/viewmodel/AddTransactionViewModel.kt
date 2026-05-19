package com.gramakhata.app.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gramakhata.app.data.repository.CustomerRepository
import com.gramakhata.app.data.repository.TransactionRepository
import com.gramakhata.app.domain.model.Customer
import com.gramakhata.app.domain.model.LedgerTransaction
import com.gramakhata.app.domain.model.TransactionType
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

data class AddTransactionUiState(
    val customers: List<Customer> = emptyList(),
    val selectedCustomerId: Long? = null,
    val type: TransactionType = TransactionType.CREDIT,
    val amount: String = "",
    val note: String = "",
    val amountError: String? = null,
    val customerError: String? = null,
    val saved: Boolean = false
)

@HiltViewModel
class AddTransactionViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    customerRepository: CustomerRepository,
    private val transactionRepository: TransactionRepository
) : ViewModel() {
    private val preselectedId = savedStateHandle.get<String>("customerId")?.toLongOrNull()
    private val _uiState = MutableStateFlow(
        AddTransactionUiState(selectedCustomerId = preselectedId)
    )
    val uiState: StateFlow<AddTransactionUiState> = _uiState.asStateFlow()

    val customers: StateFlow<List<Customer>> = customerRepository.observeCustomers()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    init {
        viewModelScope.launch {
            customers.collect { list ->
                _uiState.value = _uiState.value.copy(customers = list)
            }
        }
    }

    fun onCustomerSelected(id: Long) {
        _uiState.value = _uiState.value.copy(selectedCustomerId = id, customerError = null)
    }

    fun onTypeSelected(type: TransactionType) {
        _uiState.value = _uiState.value.copy(type = type)
    }

    fun onAmountChange(value: String) {
        _uiState.value = _uiState.value.copy(amount = value, amountError = null)
    }

    fun onNoteChange(value: String) {
        _uiState.value = _uiState.value.copy(note = value)
    }

    fun save() {
        val state = _uiState.value
        val amount = state.amount.toDoubleOrNull()
        var hasError = false
        if (state.selectedCustomerId == null) {
            _uiState.value = state.copy(customerError = "Select a customer")
            hasError = true
        }
        if (amount == null || amount <= 0) {
            _uiState.value = _uiState.value.copy(amountError = "Enter a valid amount")
            hasError = true
        }
        if (hasError) return
        viewModelScope.launch {
            transactionRepository.insertTransaction(
                LedgerTransaction(
                    id = 0,
                    customerId = state.selectedCustomerId!!,
                    type = state.type,
                    amount = amount!!,
                    note = state.note.ifBlank { null },
                    createdAt = System.currentTimeMillis()
                )
            )
            _uiState.value = state.copy(saved = true)
        }
    }
}
