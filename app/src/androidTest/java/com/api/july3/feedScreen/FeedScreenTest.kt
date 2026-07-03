package com.api.july3.feedScreen

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.api.july3.FeedItemScreen
import com.api.july3.FeedListScreen
import com.api.july3.domainLayer.model.FeedResponseModel
import com.api.july3.manager.Routes
import com.api.july3.presentationLayer.FeedUiState
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class FeedScreenTest {
    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun testFeedList_showFeedItem(){
        val feedList= FeedUiState(data = listOf(FeedResponseModel(spell = "android",use = "android",index = 1),FeedResponseModel(spell = "Ios",use = "Ios",index = 2)))
        composeTestRule.setContent {
            FeedListScreen(feedList = feedList,navController = rememberNavController())
        }
        composeTestRule.onNodeWithText("Name:android").assertIsDisplayed()
        composeTestRule.onNodeWithText("Use:android").assertIsDisplayed()

        composeTestRule.onNodeWithText("Name:Ios").assertIsDisplayed()
        composeTestRule.onNodeWithText("Use:Ios").assertIsDisplayed()


    }
    @Test
    fun testFeedItem_showFeedItem(){
        val feedItem = FeedResponseModel(spell = "android",use = "android",index = 1)

        composeTestRule.setContent {
            FeedItemScreen(feedItem = feedItem,navController = rememberNavController())
        }
        composeTestRule.onNodeWithText("Name:android").assertIsDisplayed()
        composeTestRule.onNodeWithText("Use:android").assertIsDisplayed()
    }
}