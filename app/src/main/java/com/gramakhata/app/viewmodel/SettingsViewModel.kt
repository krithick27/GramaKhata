package com.gramakhata.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gramakhata.app.data.settings.AppSettings
import com.gramakhata.app.data.settings.SettingsDataStore
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val settingsDataStore: SettingsDataStore
) : ViewModel() {
    val settings: StateFlow<AppSettings> = settingsDataStore.settings
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), AppSettings())

    fun updateTheme(mode: String) = viewModelScope.launch { settingsDataStore.updateTheme(mode) }
    fun updateShopName(name: String) = viewModelScope.launch { settingsDataStore.updateShopName(name) }
    fun updateReminderTemplate(template: String) =
        viewModelScope.launch { settingsDataStore.updateReminderTemplate(template) }
    fun updateNotifications(enabled: Boolean) =
        viewModelScope.launch { settingsDataStore.updateNotificationsEnabled(enabled) }
    fun updateFirebaseBackup(enabled: Boolean) =
        viewModelScope.launch { settingsDataStore.updateFirebaseBackupEnabled(enabled) }
}
