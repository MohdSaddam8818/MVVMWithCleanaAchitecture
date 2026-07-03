package com.api.july3.presentationLayer

import com.api.july3.domainLayer.model.FeedResponseModel

data class FeedUiState(
    val isLoading: Boolean = false,
    val data: List<FeedResponseModel> = emptyList(),
    val errorMessage: String = ""
)
