package com.gramakhata.app.ui.screens.dashboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.gramakhata.app.ui.components.BalanceCard
import com.gramakhata.app.ui.components.CustomerRow
import com.gramakhata.app.ui.components.EmptyState
import com.gramakhata.app.ui.components.LargeActionButton
import com.gramakhata.app.util.CurrencyUtils
import com.gramakhata.app.viewmodel.DashboardViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    onAddCustomer: () -> Unit,
    onAddCredit: () -> Unit,
    onPaymentReceived: () -> Unit,
    onCustomerClick: (Long) -> Unit,
    viewModel: DashboardViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    Scaffold(
        topBar = { TopAppBar(title = { Text("Grama-Khata") }) }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                BalanceCard("Total Due", CurrencyUtils.format(state.totalDue), accentDue = state.totalDue > 0)
            }
            item {
                BalanceCard("Customers with Due", state.customersWithDueCount.toString())
            }
            state.todayReport?.let { report ->
                item { BalanceCard("Today's Credit", CurrencyUtils.format(report.totalCredit)) }
                item { BalanceCard("Today's Payment Received", CurrencyUtils.format(report.totalDebit)) }
            }
            item { LargeActionButton("Add Customer", onAddCustomer) }
            item { LargeActionButton("Add Credit", onAddCredit) }
            item { LargeActionButton("Payment Received", onPaymentReceived) }
            item { Text("Highest Pending Balances", style = androidx.compose.material3.MaterialTheme.typography.titleLarge) }
            if (state.topDueCustomers.isEmpty()) {
                item { EmptyState("No pending dues. Add customers to get started.") }
            } else {
                items(state.topDueCustomers, key = { it.customer.id }) { item ->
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
