package com.api.july3.presentationLayer

sealed class FeedIntent {
    data object LoadFeedData: FeedIntent()
    data object ReLoadFeedData: FeedIntent()
}