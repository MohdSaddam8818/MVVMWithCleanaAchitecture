package com.api.july3.dataLayer.remote

import com.api.july3.domainLayer.model.FeedResponseModel
import retrofit2.Response
import retrofit2.http.GET

interface ApiEndPoint {
    @GET("spells")
    suspend fun getFeedData(): Response<List<FeedResponseModel>>
}