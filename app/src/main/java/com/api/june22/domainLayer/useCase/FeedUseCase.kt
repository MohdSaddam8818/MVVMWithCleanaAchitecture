package com.api.june22.domainLayer.useCase

import com.api.june22.domainLayer.model.FeedResponseModel
import com.api.june22.domainLayer.repository.FeedRepository
import com.api.june22.utils.Results
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class FeedUseCase @Inject constructor(private val feedRepository: FeedRepository) {

    suspend operator fun invoke(): Flow<Results<List<FeedResponseModel>>> {
        return feedRepository.fetchFeedData().map { response ->
            when (response) {
                is Results.Success -> {
                    val filterData = response.data.filter {
                        it.spell?.any { char ->
                            char.lowercase() in "aeiou"
                        } == true
                    }
                    Results.Success(filterData)
                }

                is Results.Error -> response
                is Results.Loading -> response
            }
        }
    }
}