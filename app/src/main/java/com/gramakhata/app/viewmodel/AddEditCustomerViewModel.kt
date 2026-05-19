package com.gramakhata.app.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gramakhata.app.data.repository.CustomerRepository
import com.gramakhata.app.domain.model.Customer
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

data class AddEditCustomerUiState(
    val id: Long = 0,
    val name: String = "",
    val phone: String = "",
    val address: String = "",
    val photoUri: String? = null,
    val nameError: String? = null,
    val phoneError: String? = null,
    val saved: Boolean = false
)

@HiltViewModel
class AddEditCustomerViewModel @Inject constructor(
    private val customerRepository: CustomerRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {
    private val customerId: Long? = savedStateHandle.get<String>("customerId")?.toLongOrNull()
    private val _uiState = MutableStateFlow(AddEditCustomerUiState())
    val uiState: StateFlow<AddEditCustomerUiState> = _uiState.asStateFlow()

    init {
        customerId?.let { id ->
            viewModelScope.launch {
                val customer = customerRepository.observeCustomerById(id).filterNotNull().first()
                _uiState.value = AddEditCustomerUiState(
                    id = customer.id,
                    name = customer.name,
                    phone = customer.phone,
                    address = customer.address.orEmpty(),
                    photoUri = customer.photoUri
                )
            }
        }
    }

    fun onNameChange(value: String) {
        _uiState.value = _uiState.value.copy(name = value, nameError = null)
    }

    fun onPhoneChange(value: String) {
        _uiState.value = _uiState.value.copy(phone = value, phoneError = null)
    }

    fun onAddressChange(value: String) {
        _uiState.value = _uiState.value.copy(address = value)
    }

    fun onPhotoChange(uri: String?) {
        _uiState.value = _uiState.value.copy(photoUri = uri)
    }

    fun save() {
        val state = _uiState.value
        var hasError = false
        var nameError: String? = null
        var phoneError: String? = null
        if (state.name.isBlank()) {
            nameError = "Name is required"
            hasError = true
        }
        val digits = state.phone.filter { it.isDigit() }
        if (digits.length < 10) {
            phoneError = "Enter a valid phone number"
            hasError = true
        }
        if (hasError) {
            _uiState.value = state.copy(nameError = nameError, phoneError = phoneError)
            return
        }
        viewModelScope.launch {
            val customer = Customer(
                id = state.id,
                name = state.name.trim(),
                phone = digits,
                address = state.address.ifBlank { null },
                photoUri = state.photoUri,
                createdAt = System.currentTimeMillis(),
                updatedAt = System.currentTimeMillis()
            )
            if (state.id == 0L) {
                customerRepository.insertCustomer(customer)
            } else {
                customerRepository.updateCustomer(customer)
            }
            _uiState.value = state.copy(saved = true)
        }
    }
}
