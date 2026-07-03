package com.api.july3.presentationLayer

import com.api.july3.domainLayer.model.FeedResponseModel
import com.api.july3.domainLayer.useCase.FeedUseCase
import com.api.july3.utils.Results
import io.mockk.coEvery
import io.mockk.mockk
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertFalse
import junit.framework.TestCase.assertTrue
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class FeedViewModelTest {

    private val testDispatcher = StandardTestDispatcher()
    private val feedUseCase : FeedUseCase = mockk()
    private lateinit var feedViewModel: FeedViewModel


    @Before
    fun setUp(){
        Dispatchers.setMain(testDispatcher)
        feedViewModel = FeedViewModel(feedUseCase)
    }

    @Test
    fun `getFeedData when data return successfully`() = runTest {
        val mockData = listOf(FeedResponseModel(spell = "android", use = "android", index = 1))
        coEvery { feedUseCase.invokeFeed() } returns flowOf(Results.Success(mockData))
        feedViewModel.getFeedData()
        testDispatcher.scheduler.advanceUntilIdle()
        val result =feedViewModel.feedList.value
        assertFalse(result.isLoading)
        assertEquals(mockData,result.data)
        assertEquals("",result.errorMessage)
    }
    @Test
    fun `getFeedData when data return error`() =runTest {
        val errorMessage = "Something went wrong"
        coEvery { feedUseCase.invokeFeed() } returns flowOf(Results.Error(errorMessage))
        feedViewModel.getFeedData()
        testDispatcher.scheduler.advanceUntilIdle()
        val result =feedViewModel.feedList.value
        assertFalse(result.isLoading)
        assertTrue(result.data.isEmpty())
        assertEquals(errorMessage, result.errorMessage)
    }
}