package com.gramakhata.app.ui.screens.settings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.gramakhata.app.viewmodel.SettingsViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(viewModel: SettingsViewModel = hiltViewModel()) {
    val settings by viewModel.settings.collectAsStateWithLifecycle()
    Scaffold(topBar = { TopAppBar(title = { Text("Settings") }) }) { padding ->
        Column(
            Modifier.fillMaxSize().padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("Theme")
            listOf("system", "light", "dark").forEach { mode ->
                FilterChip(
                    selected = settings.themeMode == mode,
                    onClick = { viewModel.updateTheme(mode) },
                    label = { Text(mode.replaceFirstChar { it.uppercase() }) }
                )
            }
            OutlinedTextField(
                value = settings.shopName,
                onValueChange = viewModel::updateShopName,
                label = { Text("Shop Name") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = settings.reminderTemplate,
                onValueChange = viewModel::updateReminderTemplate,
                label = { Text("Reminder Template") },
                modifier = Modifier.fillMaxWidth()
            )
            Text("Use {name}, {shop}, {amount} placeholders")
            Text("Notifications")
            Switch(checked = settings.notificationsEnabled, onCheckedChange = viewModel::updateNotifications)
            Text("Firebase Backup (optional)")
            Switch(checked = settings.firebaseBackupEnabled, onCheckedChange = viewModel::updateFirebaseBackup)
        }
    }
}
