package com.gramakhata.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gramakhata.app.data.repository.CustomerRepository
import com.gramakhata.app.domain.model.Customer
import com.gramakhata.app.domain.model.CustomerWithBalance
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

data class CustomerListUiState(
    val customers: List<CustomerWithBalance> = emptyList(),
    val searchQuery: String = ""
)

@HiltViewModel
class CustomerListViewModel @Inject constructor(
    private val customerRepository: CustomerRepository
) : ViewModel() {
    private val searchQuery = MutableStateFlow("")

    val uiState: StateFlow<CustomerListUiState> = combine(
        customerRepository.observeCustomersWithBalance(),
        searchQuery
    ) { customers, query ->
        val filtered = if (query.isBlank()) customers else {
            customers.filter {
                it.customer.name.contains(query, ignoreCase = true) ||
                    it.customer.phone.contains(query)
            }
        }
        CustomerListUiState(filtered, query)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), CustomerListUiState())

    fun onSearch(query: String) {
        searchQuery.value = query
    }

    fun deleteCustomer(customer: Customer) {
        viewModelScope.launch {
            customerRepository.deleteCustomer(customer)
        }
    }
}
