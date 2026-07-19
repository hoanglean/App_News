package com.example.doan

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import coil.Coil
import coil.ImageLoader
import coil.util.DebugLogger
import com.example.doan.di.initKoin
import org.koin.android.ext.koin.androidContext


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Coil.setImageLoader(
            ImageLoader.Builder(this)
                .logger(DebugLogger()) // <-- Thêm dòng này
                .build()
        )
        initKoin { androidContext(applicationContext) } // Truyền application context
        setContent {
            NewsApp()
        }

    }
}