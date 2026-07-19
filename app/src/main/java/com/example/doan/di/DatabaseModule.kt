package com.example.doan.di

import androidx.room.RoomDatabase
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import com.example.doan.data.database.NewsDatabase
import com.example.doan.data.datastore.AppSettings
import com.example.doan.utils.AppPreferences
import com.example.doan.utils.getDatabaseBuilder
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import org.koin.dsl.module
import org.koin.android.ext.koin.androidContext
import androidx.datastore.core.DataStore // QUAN TRỌNG
import androidx.datastore.preferences.core.Preferences // QUAN TRỌNG
import com.example.doan.data.datastore.appSettingsDataStore // Import extension bạn vừa tạo

val databaseModule = module {
    // Cung cấp DataStore<Preferences>
    single<DataStore<Preferences>> {
        androidContext().appSettingsDataStore // Sử dụng extension property đã tạo
    }

    // Database
    single {
        getRoomDatabase(getDatabaseBuilder(get()))
    }

    single { AppPreferences(get()) } // Koin sẽ inject DataStore<Preferences> từ định nghĩa ở trên
}

fun getRoomDatabase(
    builder: RoomDatabase.Builder<NewsDatabase>
): NewsDatabase {
    return builder
        .setDriver(BundledSQLiteDriver())
        .setQueryCoroutineContext(Dispatchers.IO)
        .build()
}
