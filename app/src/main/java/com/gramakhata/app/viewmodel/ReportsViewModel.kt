package com.gramakhata.app.viewmodel

import android.content.Context
import android.content.Intent
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gramakhata.app.data.repository.ReportRepository
import com.gramakhata.app.domain.model.DailyReport
import com.gramakhata.app.util.CurrencyUtils
import com.gramakhata.app.util.DateUtils
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class ReportsViewModel @Inject constructor(
  reportRepository: ReportRepository,
  @ApplicationContext private val context: Context
) : ViewModel() {
    private val selectedDay = MutableStateFlow(System.currentTimeMillis())

    @OptIn(ExperimentalCoroutinesApi::class)
    val report: StateFlow<DailyReport?> = selectedDay
        .flatMapLatest { day ->
            reportRepository.observeDailyReport(
                DateUtils.startOfDay(day),
                DateUtils.endOfDay(day)
            )
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    fun setDate(dayMillis: Long) {
        selectedDay.value = dayMillis
    }

    fun shareReport(report: DailyReport) {
        val text = buildString {
            appendLine("Grama-Khata Daily Report")
            appendLine("Date: ${report.dateLabel}")
            appendLine()
            appendLine("Total Credit Given: ${CurrencyUtils.format(report.totalCredit)}")
            appendLine("Total Payment Received: ${CurrencyUtils.format(report.totalDebit)}")
            appendLine("Net Due Added: ${CurrencyUtils.format(report.netDueAdded)}")
            appendLine("Transactions: ${report.transactionCount}")
        }
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, text)
        }
        context.startActivity(Intent.createChooser(intent, "Share Report"))
    }
}
