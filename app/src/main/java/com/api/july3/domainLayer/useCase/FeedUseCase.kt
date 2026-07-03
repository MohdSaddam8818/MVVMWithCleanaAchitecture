package com.api.july3.domainLayer.useCase

import com.api.july3.domainLayer.model.FeedResponseModel
import com.api.july3.domainLayer.repository.FeedRepository
import com.api.july3.utils.Results
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class FeedUseCase @Inject constructor(private val feedRepository: FeedRepository) {
    fun invokeFeed(): Flow<Results<List<FeedResponseModel>>>{
        return feedRepository.fetchFeed().map { response->
            when(response){
                is Results.Success->{
                    val filterData= response.data.filter {
                        it.spell?.any { char->
                            char.lowercase() in "AEIOUY".lowercase()
                        }== true
                    }
                    Results.Success(filterData)
                }
                is Results.Error->response
                is Results.Loading->response
            }
        }
    }
}