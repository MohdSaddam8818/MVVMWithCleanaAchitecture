package com.api.june22.domainLayer.repository

import com.api.june22.domainLayer.model.FeedResponseModel
import com.api.june22.utils.Results
import kotlinx.coroutines.flow.Flow

interface FeedRepository {
    suspend fun fetchFeedData(): Flow<Results<List<FeedResponseModel>>>
}