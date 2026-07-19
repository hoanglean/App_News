package com.example.doan

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.example.doan.theme.NewsAppTheme
import com.example.doan.ui.MainScreen
import com.example.doan.ui.setting.SettingViewModel
import org.koin.androidx.compose.koinViewModel
import androidx.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun NewsApp() {
    // Sử dụng koinViewModel để lấy SettingViewModel
    val settingViewModel = koinViewModel<SettingViewModel>()
    val currentTheme by settingViewModel.currentTheme.collectAsState()

    // Áp dụng theme cho ứng dụng
    NewsAppTheme(currentTheme) {
        MainScreen(settingViewModel)
    }
}
