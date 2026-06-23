package com.api.june22.presentationLayer

sealed class FeedIntent {
    data object LoadFeedData: FeedIntent()
    data object ReLoadFeedData: FeedIntent()
}