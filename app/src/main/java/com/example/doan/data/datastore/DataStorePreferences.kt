package com.example.doan.data.datastore

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore
import androidx.datastore.preferences.preferencesDataStoreFile
import kotlinx.coroutines.InternalCoroutinesApi
import kotlinx.coroutines.internal.SynchronizedObject
import kotlinx.coroutines.internal.synchronized

object AppSettings {
    private lateinit var dataStore: DataStore<Preferences>

    @OptIn(InternalCoroutinesApi::class)
    private val lock = SynchronizedObject()

    @OptIn(InternalCoroutinesApi::class)
    fun getDataStore(context: Context): DataStore<Preferences> {
        return synchronized(lock) {
            if (this::dataStore.isInitialized) {
                dataStore
            } else {
                PreferenceDataStoreFactory.create {
                    context.preferencesDataStoreFile("settings")
                }.also { dataStore = it }
            }
        }
    }
}
// Đặt tên cho file DataStore của bạn (ví dụ: "app_settings")
private const val APP_SETTINGS_PREFERENCES = "app_settings"

// Tạo một extension property trên Context để lấy DataStore
val Context.appSettingsDataStore: DataStore<Preferences> by preferencesDataStore(
    name = APP_SETTINGS_PREFERENCES
)
