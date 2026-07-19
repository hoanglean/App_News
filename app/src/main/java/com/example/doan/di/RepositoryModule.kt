package com.example.doan.di

import com.example.doan.data.database.NewsDatabase
import com.example.doan.data.repository.LocalNewsRepository
import com.example.doan.data.repository.OnlineNewsRepository
import org.koin.dsl.module

val repositoryModule = module {
    single {
        LocalNewsRepository(get<NewsDatabase>().newsDao())
    }
    single {
        OnlineNewsRepository(get())
    }
}