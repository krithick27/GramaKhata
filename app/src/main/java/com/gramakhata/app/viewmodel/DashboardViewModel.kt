package com.gramakhata.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gramakhata.app.data.repository.ReportRepository
import com.gramakhata.app.data.repository.TransactionRepository
import com.gramakhata.app.domain.model.CustomerWithBalance
import com.gramakhata.app.domain.model.DailyReport
import com.gramakhata.app.util.DateUtils
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

data class DashboardUiState(
    val totalDue: Double = 0.0,
    val customersWithDueCount: Int = 0,
    val todayReport: DailyReport? = null,
    val topDueCustomers: List<CustomerWithBalance> = emptyList(),
    val isLoading: Boolean = true
)

@HiltViewModel
class DashboardViewModel @Inject constructor(
    transactionRepository: TransactionRepository,
    customerRepository: com.gramakhata.app.data.repository.CustomerRepository,
    reportRepository: ReportRepository
) : ViewModel() {
    private val dayStart = DateUtils.startOfDay()
    private val dayEnd = DateUtils.endOfDay()

    val uiState: StateFlow<DashboardUiState> = combine(
        transactionRepository.observeTotalDue(),
        customerRepository.observeCustomersWithBalance(),
        reportRepository.observeDailyReport(dayStart, dayEnd)
    ) { totalDue, customers, todayReport ->
        val withDue = customers.filter { it.balance > 0 }
        DashboardUiState(
            totalDue = totalDue,
            customersWithDueCount = withDue.size,
            todayReport = todayReport,
            topDueCustomers = withDue.sortedByDescending { it.balance }.take(5),
            isLoading = false
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), DashboardUiState())
}
