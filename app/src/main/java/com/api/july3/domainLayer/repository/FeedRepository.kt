package com.api.july3.domainLayer.repository

import com.api.july3.domainLayer.model.FeedResponseModel
import com.api.july3.utils.Results
import kotlinx.coroutines.flow.Flow

interface FeedRepository  {
    fun fetchFeed(): Flow<Results<List<FeedResponseModel>>>
}