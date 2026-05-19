package com.gramakhata.app.ui.screens.customers

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.gramakhata.app.domain.model.TransactionType
import com.gramakhata.app.ui.components.BalanceCard
import com.gramakhata.app.ui.components.CustomerAvatar
import com.gramakhata.app.ui.components.CustomerRow
import com.gramakhata.app.ui.components.EmptyState
import com.gramakhata.app.ui.components.LargeActionButton
import com.gramakhata.app.ui.components.TransactionRow
import com.gramakhata.app.util.CurrencyUtils
import com.gramakhata.app.viewmodel.AddEditCustomerViewModel
import com.gramakhata.app.viewmodel.CustomerDetailViewModel
import com.gramakhata.app.viewmodel.CustomerListViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomerListScreen(
    onAddCustomer: () -> Unit,
    onCustomerClick: (Long) -> Unit,
    viewModel: CustomerListViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    Scaffold(
        topBar = { TopAppBar(title = { Text("Customers") }) },
        floatingActionButton = {
            FloatingActionButton(onClick = onAddCustomer) {
                Icon(Icons.Default.Add, contentDescription = "Add Customer")
            }
        }
    ) { padding ->
        Column(Modifier.fillMaxSize().padding(padding)) {
            OutlinedTextField(
                value = state.searchQuery,
                onValueChange = viewModel::onSearch,
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                label = { Text("Search by name or phone") },
                singleLine = true
            )
            if (state.customers.isEmpty()) {
                EmptyState("No customers yet. Tap + to add.")
            } else {
                LazyColumn(contentPadding = PaddingValues(horizontal = 16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(state.customers, key = { it.customer.id }) { item ->
                        CustomerRow(
                            customer = item.customer,
                            balance = item.balance,
                            lastTransactionAt = item.lastTransactionAt,
                            onClick = { onCustomerClick(item.customer.id) }
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditCustomerScreen(
    onBack: () -> Unit,
    onSaved: () -> Unit,
    viewModel: AddEditCustomerViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val photoPicker = rememberLauncherForActivityResult(
        ActivityResultContracts.PickVisualMedia()
    ) { uri -> viewModel.onPhotoChange(uri?.toString()) }

    LaunchedEffect(state.saved) { if (state.saved) onSaved() }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (state.id == 0L) "Add Customer" else "Edit Customer") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            Modifier.fillMaxSize().padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            CustomerAvatar(
                com.gramakhata.app.domain.model.Customer(
                    state.id, state.name, state.phone, state.address, state.photoUri, 0, 0
                )
            )
            LargeActionButton("Choose Photo", onClick = {
                photoPicker.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
            })
            OutlinedTextField(
                value = state.name,
                onValueChange = viewModel::onNameChange,
                label = { Text("Customer Name *") },
                isError = state.nameError != null,
                supportingText = state.nameError?.let { { Text(it) } },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = state.phone,
                onValueChange = viewModel::onPhoneChange,
                label = { Text("Phone Number *") },
                isError = state.phoneError != null,
                supportingText = state.phoneError?.let { { Text(it) } },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = state.address,
                onValueChange = viewModel::onAddressChange,
                label = { Text("Address") },
                modifier = Modifier.fillMaxWidth()
            )
            LargeActionButton("Save Customer", viewModel::save)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomerDetailScreen(
    onBack: () -> Unit,
    onEdit: (Long) -> Unit,
    onAddTransaction: (Long, TransactionType) -> Unit,
    viewModel: CustomerDetailViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    var showDeleteDialog by remember { mutableStateOf(false) }
    val customer = state.customer ?: return

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(customer.name) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { onEdit(customer.id) }) {
                        Icon(Icons.Default.Edit, contentDescription = "Edit")
                    }
                    IconButton(onClick = { showDeleteDialog = true }) {
                        Icon(Icons.Default.Delete, contentDescription = "Delete")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item { CustomerAvatar(customer) }
            item { Text(customer.phone) }
            customer.address?.let { item { Text(it) } }
            item {
                BalanceCard(
                    CurrencyUtils.balanceLabel(state.balance),
                    CurrencyUtils.format(state.balance),
                    accentDue = state.balance > 0
                )
            }
            item { Text("Credit: ${CurrencyUtils.format(state.creditTotal)} | Paid: ${CurrencyUtils.format(state.debitTotal)}") }
            item { LargeActionButton("Add Credit", onClick = { onAddTransaction(customer.id, TransactionType.CREDIT) }) }
            item { LargeActionButton("Payment Received", onClick = { onAddTransaction(customer.id, TransactionType.DEBIT) }) }
            item { LargeActionButton("Send SMS Reminder", viewModel::sendSmsReminder) }
            item { LargeActionButton("Send WhatsApp Reminder", viewModel::sendWhatsAppReminder) }
            item { Text("Transaction History", style = androidx.compose.material3.MaterialTheme.typography.titleLarge) }
            items(state.transactions, key = { it.id }) { TransactionRow(it) }
        }
    }

    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            title = { Text("Delete Customer?") },
            text = { Text("This will also delete all transactions.") },
            confirmButton = {
                TextButton(onClick = { viewModel.deleteCustomer(onBack); showDeleteDialog = false }) {
                    Text("Delete")
                }
            },
            dismissButton = { TextButton(onClick = { showDeleteDialog = false }) { Text("Cancel") } }
        )
    }
}
