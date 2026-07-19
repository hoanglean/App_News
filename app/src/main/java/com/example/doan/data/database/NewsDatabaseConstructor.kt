package com.example.doan.data.database

import android.content.Context
import androidx.room.Room

object NewsDatabaseConstructor {
    fun initialize(context: Context): NewsDatabase {
        return Room.databaseBuilder(
            context.applicationContext,
            NewsDatabase::class.java,
            "news_database"
        ).build()
    }
}
