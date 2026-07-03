package com.api.july3.manager

sealed class Routes(val route: String) {
    data object Registration : Routes("RegistrationScreen/{feedItemJson}") {
        fun createRoute(json: String) = "RegistrationScreen/$json"
    }
    data object FeedHome : Routes("FeedHomeScreen")
}
