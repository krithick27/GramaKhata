package com.gramakhata.app.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.gramakhata.app.domain.model.Customer
import com.gramakhata.app.domain.model.LedgerTransaction
import com.gramakhata.app.domain.model.TransactionType
import com.gramakhata.app.ui.theme.DueRed
import com.gramakhata.app.ui.theme.SettledGreen
import com.gramakhata.app.util.CurrencyUtils
import com.gramakhata.app.util.DateUtils

@Composable
fun BalanceCard(title: String, amount: String, modifier: Modifier = Modifier, accentDue: Boolean = false) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = if (accentDue) DueRed.copy(alpha = 0.12f) else MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(title, style = MaterialTheme.typography.labelLarge)
            Text(
                amount,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = if (accentDue) DueRed else MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
fun LargeActionButton(text: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Button(onClick = onClick, modifier = modifier.fillMaxWidth()) {
        Text(text, style = MaterialTheme.typography.labelLarge, modifier = Modifier.padding(vertical = 8.dp))
    }
}

@Composable
fun CustomerAvatar(customer: Customer, modifier: Modifier = Modifier) {
    if (customer.photoUri != null) {
        AsyncImage(
            model = customer.photoUri,
            contentDescription = customer.name,
            modifier = modifier.size(48.dp).clip(CircleShape),
            contentScale = ContentScale.Crop
        )
    } else {
        Surface(
            modifier = modifier.size(48.dp),
            shape = CircleShape,
            color = MaterialTheme.colorScheme.primaryContainer
        ) {
            Text(
                customer.name.firstOrNull()?.uppercase() ?: "?",
                modifier = Modifier.padding(12.dp),
                style = MaterialTheme.typography.titleLarge
            )
        }
    }
}

@Composable
fun CustomerRow(
    customer: Customer,
    balance: Double,
    lastTransactionAt: Long?,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(onClick = onClick, modifier = modifier.fillMaxWidth()) {
        Row(
            Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            CustomerAvatar(customer)
            Column(Modifier.weight(1f)) {
                Text(customer.name, style = MaterialTheme.typography.titleLarge)
                Text(customer.phone, style = MaterialTheme.typography.bodyMedium)
                lastTransactionAt?.let {
                    Text("Last: ${DateUtils.formatDateTime(it)}", style = MaterialTheme.typography.bodyMedium)
                }
            }
            Text(
                CurrencyUtils.format(balance),
                color = when {
                    balance > 0 -> DueRed
                    balance < 0 -> SettledGreen
                    else -> MaterialTheme.colorScheme.onSurfaceVariant
                },
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun TransactionRow(transaction: LedgerTransaction) {
    val label = if (transaction.type == TransactionType.CREDIT) "Credit Given" else "Payment Received"
    val color = if (transaction.type == TransactionType.CREDIT) DueRed else SettledGreen
    Card(Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(label, fontWeight = FontWeight.SemiBold, color = color)
                transaction.note?.let { Text(it) }
                Text(DateUtils.formatDateTime(transaction.createdAt), style = MaterialTheme.typography.bodyMedium)
            }
            Text(CurrencyUtils.format(transaction.amount), style = MaterialTheme.typography.titleLarge, color = color)
        }
    }
}

@Composable
fun EmptyState(message: String) {
    Text(
        message,
        modifier = Modifier.padding(32.dp),
        style = MaterialTheme.typography.bodyLarge,
        color = MaterialTheme.colorScheme.onSurfaceVariant
    )
}
