package com.api.july3.presentationLayer

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.api.july3.domainLayer.useCase.FeedUseCase
import com.api.july3.utils.Results
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FeedViewModel @Inject constructor(private val feedUseCase: FeedUseCase): ViewModel(){
    private  val _feedList = MutableStateFlow(FeedUiState(isLoading = true))
    val feedList =_feedList.asStateFlow()

    fun feedIntent(intent: FeedIntent){
        when(intent){
            is FeedIntent.LoadFeedData->getFeedData()
            is FeedIntent.ReLoadFeedData->getFeedData()
        }
    }

    fun getFeedData(){
        viewModelScope.launch {
            feedUseCase.invokeFeed().collect { response->
                when(response){
                    is Results.Success->{
                        _feedList.value = FeedUiState(isLoading = false, data = response.data, errorMessage = "")
                    }
                    is Results.Error->{
                        _feedList.value = FeedUiState(isLoading = false, data = emptyList(), errorMessage = response.errorMessage)
                    }
                    is Results.Loading->{
                        _feedList.value = FeedUiState(isLoading = true)
                    }
                }
            }
        }
    }
}