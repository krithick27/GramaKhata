package com.gramakhata.app.ui.screens.reports

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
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
import com.gramakhata.app.ui.components.EmptyState
import com.gramakhata.app.ui.components.LargeActionButton
import com.gramakhata.app.util.CurrencyUtils
import com.gramakhata.app.viewmodel.ReportsViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReportsScreen(viewModel: ReportsViewModel = hiltViewModel()) {
    val report by viewModel.report.collectAsStateWithLifecycle()
    Scaffold(topBar = { TopAppBar(title = { Text("Today Report") }) }) { padding ->
        Column(
            Modifier.fillMaxSize().padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            val r = report
            if (r == null) {
                EmptyState("Loading report...")
            } else {
                Text("Date: ${r.dateLabel}")
                BalanceCard("Total Credit Given", CurrencyUtils.format(r.totalCredit))
                BalanceCard("Total Payment Received", CurrencyUtils.format(r.totalDebit))
                BalanceCard("Net Due Added", CurrencyUtils.format(r.netDueAdded))
                BalanceCard("Transactions", r.transactionCount.toString())
                r.customerSummaries.forEach { summary ->
                    Text("${summary.customerName}: Credit ${CurrencyUtils.format(summary.creditTotal)}, Paid ${CurrencyUtils.format(summary.debitTotal)}")
                }
                LargeActionButton("Share Report", onClick = { viewModel.shareReport(r) })
            }
        }
    }
}
