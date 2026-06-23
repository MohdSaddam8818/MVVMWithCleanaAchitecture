package com.api.june22.dataLayer.remote

import com.api.june22.domainLayer.model.FeedResponseModel
import retrofit2.Response
import retrofit2.http.GET

interface ApiEndPoint {
    @GET("spells")
    suspend fun getFeedData(): Response<List<FeedResponseModel>>
}