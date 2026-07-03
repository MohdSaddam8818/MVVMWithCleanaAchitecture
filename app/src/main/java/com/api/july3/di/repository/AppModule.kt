package com.api.july3.di.repository

import com.api.july3.dataLayer.FeedRepositoryImpl
import com.api.july3.domainLayer.repository.FeedRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class AppModule {

    @Binds
    abstract fun bindsFeedRepository(impl: FeedRepositoryImpl): FeedRepository
}