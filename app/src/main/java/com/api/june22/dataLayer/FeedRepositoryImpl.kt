package com.api.june22.dataLayer

import com.api.june22.dataLayer.remote.ApiEndPoint
import com.api.june22.di.IoDispatcher
import com.api.june22.di.network.FeedHomeApi
import com.api.june22.domainLayer.model.FeedResponseModel
import com.api.june22.domainLayer.repository.FeedRepository
import com.api.june22.utils.Results
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

class FeedRepositoryImpl @Inject constructor(
    @param:FeedHomeApi private val apiEndPoint: ApiEndPoint,
    @param:IoDispatcher private val ioDispatcher: CoroutineDispatcher
) : FeedRepository {
    override suspend fun fetchFeedData(): Flow<Results<List<FeedResponseModel>>> =
        flow<Results<List<FeedResponseModel>>> {
            emit(Results.Loading)
            val response = apiEndPoint.getFeedData()
            if (response.isSuccessful) {
                response.body()?.let { emit(Results.Success(it)) }
                    ?: emit(Results.Error("Response body is empty"))
            } else {
                emit(Results.Error("Error ${response.code()}: ${response.message()}"))
            }
        }.flowOn(ioDispatcher).catch { e ->
            val errorMessage = when (e) {
                is IOException -> "No internet connection"
                is HttpException -> "Something went wrong on the server"
                else -> e.message ?: "An unexpected error occurred"
            }
            emit(Results.Error(errorMessage))
        }
}
