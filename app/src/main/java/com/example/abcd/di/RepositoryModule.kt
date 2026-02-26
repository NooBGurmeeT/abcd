package com.example.abcd.di

import com.example.abcd.data.repository.NewsRepositoryImpl
import com.example.abcd.domain.repository.NewsRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindAppRepository(
        impl: NewsRepositoryImpl
    ): NewsRepository

}