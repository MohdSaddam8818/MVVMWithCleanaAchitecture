package com.api.july3.manager

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.api.july3.FeedHomeScreen
import com.api.july3.RegistrationScreen
import com.api.july3.domainLayer.model.FeedResponseModel
import com.google.gson.Gson

@Composable
fun NavManager(navController: NavHostController = rememberNavController(), modifier: Modifier = Modifier) {
    NavHost(navController = navController, startDestination = Routes.FeedHome.route) {
        composable(
            route = Routes.Registration.route,
            arguments = listOf(navArgument("feedItemJson") { type = NavType.StringType })
        ) { backStackEntry ->
            val json = backStackEntry.arguments?.getString("feedItemJson")
            val feedItem = json?.let { Gson().fromJson(it, FeedResponseModel::class.java) }
            RegistrationScreen(modifier = modifier, navController = navController, feedItem = feedItem)
        }
        composable(Routes.FeedHome.route) {
            FeedHomeScreen(modifier = modifier, navController = navController)
        }
    }
}
