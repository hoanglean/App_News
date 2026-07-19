package com.example.doan.di

import com.example.doan.ui.article_detail.ArticleDetailViewModel
import com.example.doan.ui.bookmark.BookmarkViewModel
import com.example.doan.ui.headline.HeadlineViewModel
import com.example.doan.ui.search.SearchViewModel
import com.example.doan.ui.setting.SettingViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

import com.example.doan.utils.AppPreferences // Import AppPreferences
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val viewmodelModule = module {
    viewModelOf(::HeadlineViewModel)
    viewModelOf(::SearchViewModel)
    viewModelOf(::BookmarkViewModel)
    viewModelOf(::ArticleDetailViewModel)
    viewModelOf(::SettingViewModel )

}