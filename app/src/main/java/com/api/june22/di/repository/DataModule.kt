package com.api.june22.di.repository

import com.api.june22.dataLayer.FeedRepositoryImpl
import com.api.june22.domainLayer.repository.FeedRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent


@Module
@InstallIn(SingletonComponent::class)
abstract class DataModule {
    @Binds
    abstract fun bindFeedRepository(impl: FeedRepositoryImpl): FeedRepository
}