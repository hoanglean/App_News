package com.example.doan.utils

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.doan.data.database.NewsDatabase
import java.util.UUID

fun shareLink(context: Context, url: String) {
    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, url)
    }
    context.startActivity(Intent.createChooser(intent, "Chia sẻ qua"))
}


fun randomUUIDStr(): String {
    return UUID.randomUUID().toString()
}

@Composable
fun getScreenSize(): DpSize {
    val config = LocalConfiguration.current
    return DpSize(config.screenWidthDp.dp, config.screenHeightDp.dp)
}

fun getDatabaseBuilder(context: Context): RoomDatabase.Builder<NewsDatabase> {
    return Room.databaseBuilder(
        context,
        NewsDatabase::class.java,
        "news_database"
    )
}
