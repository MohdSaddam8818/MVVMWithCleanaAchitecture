package com.api.july3.dataLayer

import coil3.network.HttpException
import com.api.july3.dataLayer.remote.ApiEndPoint
import com.api.july3.di.network.FeedHomeApi
import com.api.july3.domainLayer.model.FeedResponseModel
import com.api.july3.domainLayer.repository.FeedRepository
import com.api.july3.utils.Results
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import okio.IOException
import javax.inject.Inject

class FeedRepositoryImpl @Inject constructor(@param:FeedHomeApi private val apiEndPoint: ApiEndPoint): FeedRepository {
    override fun fetchFeed(): Flow<Results<List<FeedResponseModel>>> = flow<Results<List<FeedResponseModel>>> {
        val response = apiEndPoint.getFeedData()
        if (response.isSuccessful){
            response.body()?.let { emit(Results.Success(it)) }
        }else{
            emit(Results.Error(response.message()))
        }
    }.flowOn(Dispatchers.IO).catch { e->
        val errorMessage = when(e){
            is IOException->"Please check network connection.."
            is HttpException->"Something went wrong from server side.."
            else -> e.message?:"Something went wrong.."
        }
        emit(Results.Error(errorMessage))
    }
}