package com.example.lyricslens.di

import com.example.lyricslens.data.remote.LyricsApiService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    fun provideLyricsApiService(): LyricsApiService = LyricsApiService()
}