package com.example.splashscreen.Domain.di

import com.example.splashscreen.Domain.bookusecase
import com.example.splashscreen.Domain.repositry.bookrepositry
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@InstallIn(SingletonComponent::class)
@Module
object di {
    @Provides
    fun provideusecase(bookrepositry: bookrepositry): bookusecase {
        return bookusecase(bookrepositry)
    }
}