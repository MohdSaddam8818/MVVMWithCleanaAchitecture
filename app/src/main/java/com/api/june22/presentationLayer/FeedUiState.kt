package com.api.june22.presentationLayer

import com.api.june22.domainLayer.model.FeedResponseModel

data class FeedUiState(
    val isLoading: Boolean = false,
    val data: List<FeedResponseModel> = emptyList(),
    val errorMessage: String = ""
)