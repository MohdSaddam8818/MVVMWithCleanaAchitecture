package com.api.june22.presentationLayer

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.api.june22.domainLayer.useCase.FeedUseCase
import com.api.june22.utils.Results
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FeedViewModel @Inject constructor(private val feedUseCase: FeedUseCase) : ViewModel() {

    private val _feedList = MutableStateFlow(FeedUiState(isLoading = true))
    val feedList = _feedList.asStateFlow()


    fun feedIntent(feedIntent: FeedIntent) {
        when (feedIntent) {
            FeedIntent.LoadFeedData -> {
                getFeedData()
            }

            FeedIntent.ReLoadFeedData -> {
                getFeedData()
            }
        }
    }

    fun getFeedData() {
        viewModelScope.launch {
            feedUseCase().collect { response ->
                when (response) {
                    is Results.Success -> {
                        _feedList.update {
                            it.copy(
                                isLoading = false, data = response.data,
                                errorMessage = ""
                            )
                        }
                    }

                    is Results.Loading -> {
                        _feedList.update { it.copy(isLoading = true) }
                    }

                    is Results.Error -> {
                        _feedList.update {
                            it.copy(
                                isLoading = false, data = emptyList(),
                                errorMessage = response.errorMessage
                            )
                        }
                    }
                }

            }
        }
    }
}