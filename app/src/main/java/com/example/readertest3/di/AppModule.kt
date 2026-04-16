package com.example.readertest3.di

import com.example.readertest3.data.EpubRepositoryImpl
import com.example.readertest3.data.PagePositionRepositoryImpl
import com.example.readertest3.domain.repository.EpubRepository
import com.example.readertest3.domain.repository.PagePositionRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
interface AppModule {

    @Binds
    fun bindEpubRepository(epubRepositoryImpl: EpubRepositoryImpl): EpubRepository

    @Binds
    fun bindPagePositionRepository(pagePositionRepositoryImpl: PagePositionRepositoryImpl): PagePositionRepository
}