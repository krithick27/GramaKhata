package com.gramakhata.app.data.settings

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore("grama_khata_settings")

data class AppSettings(
    val themeMode: String = "system",
    val shopName: String = "My Shop",
    val reminderTemplate: String =
        "Namaste {name}, your pending balance at {shop} is {amount}. Please pay when possible. - Grama-Khata",
    val dailyReminderHour: Int = 20,
    val notificationsEnabled: Boolean = true,
    val firebaseBackupEnabled: Boolean = false
)

@Singleton
class SettingsDataStore @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private object Keys {
        val THEME = stringPreferencesKey("theme_mode")
        val SHOP_NAME = stringPreferencesKey("shop_name")
        val REMINDER_TEMPLATE = stringPreferencesKey("reminder_template")
        val REMINDER_HOUR = intPreferencesKey("reminder_hour")
        val NOTIFICATIONS = booleanPreferencesKey("notifications_enabled")
        val FIREBASE_BACKUP = booleanPreferencesKey("firebase_backup_enabled")
    }

    val settings: Flow<AppSettings> = context.dataStore.data.map { prefs ->
        AppSettings(
            themeMode = prefs[Keys.THEME] ?: "system",
            shopName = prefs[Keys.SHOP_NAME] ?: "My Shop",
            reminderTemplate = prefs[Keys.REMINDER_TEMPLATE]
                ?: "Namaste {name}, your pending balance at {shop} is {amount}. Please pay when possible. - Grama-Khata",
            dailyReminderHour = prefs[Keys.REMINDER_HOUR] ?: 20,
            notificationsEnabled = prefs[Keys.NOTIFICATIONS] ?: true,
            firebaseBackupEnabled = prefs[Keys.FIREBASE_BACKUP] ?: false
        )
    }

    suspend fun updateTheme(mode: String) {
        context.dataStore.edit { it[Keys.THEME] = mode }
    }

    suspend fun updateShopName(name: String) {
        context.dataStore.edit { it[Keys.SHOP_NAME] = name }
    }

    suspend fun updateReminderTemplate(template: String) {
        context.dataStore.edit { it[Keys.REMINDER_TEMPLATE] = template }
    }

    suspend fun updateReminderHour(hour: Int) {
        context.dataStore.edit { it[Keys.REMINDER_HOUR] = hour }
    }

    suspend fun updateNotificationsEnabled(enabled: Boolean) {
        context.dataStore.edit { it[Keys.NOTIFICATIONS] = enabled }
    }

    suspend fun updateFirebaseBackupEnabled(enabled: Boolean) {
        context.dataStore.edit { it[Keys.FIREBASE_BACKUP] = enabled }
    }
}
