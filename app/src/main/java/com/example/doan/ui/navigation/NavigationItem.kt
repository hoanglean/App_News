package com.example.doan.ui.navigation

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class NavigationItem(
    @DrawableRes val icon: Int,
    @StringRes val title: Int,
    val route: Route
)
