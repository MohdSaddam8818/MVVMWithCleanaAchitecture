package com.api.july3.registrationForm

import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.api.july3.RegistrationScreen
import com.api.july3.domainLayer.model.FeedResponseModel
import com.api.july3.manager.Routes
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class RegistrationScreenTest {
    @get:Rule
    val composeTestRule = createComposeRule()
    
    @Before
    fun setUp(){
        composeTestRule.setContent {
            val navController = rememberNavController()
            val dummyFeedItem = FeedResponseModel(spell = "Expelliarmus", use = "Disarm", index = 1)
            
            // Wrap in NavHost so that navigation clicks (Submit) don't crash the test
            NavHost(navController = navController, startDestination = Routes.Registration.route) {
                composable(Routes.Registration.route) {
                    RegistrationScreen(navController = navController, feedItem = dummyFeedItem)
                }
                composable(Routes.FeedHome.route) {
                    androidx.compose.material3.Text("Api call successfully")
                }
            }
        }
    }
    @Test
    fun testRegistrationSuccessfully_showSuccessMessage(){
        composeTestRule.onNodeWithText("User Name").performTextInput("android")
        composeTestRule.onNodeWithText("Email").performTextInput("Android@gmail.com")
        composeTestRule.onNodeWithText("Phone").performTextInput("9898787676")
        composeTestRule.onNodeWithText("Password").performTextInput("9898787676")
        composeTestRule.onNodeWithText("Submit").performClick()
        composeTestRule.onNodeWithText("Api call successfully").assertExists()
    }


}