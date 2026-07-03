package com.api.july3.domainLayer

import app.cash.turbine.test
import com.api.july3.domainLayer.model.FeedResponseModel
import com.api.july3.domainLayer.repository.FeedRepository
import com.api.july3.domainLayer.useCase.FeedUseCase
import com.api.july3.utils.Results
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class FeedUseCaseTest {
    private val feedRepository: FeedRepository = mockk()
    private lateinit var feedUseCase: FeedUseCase

    @Before
    fun setUo(){
        feedUseCase = FeedUseCase(feedRepository)
    }

    @Test
    fun `invokeFeed when Data return successfully` () = runTest {
        val mockData = listOf(FeedResponseModel(spell = "android", use = "android", index = 1))
        coEvery { feedRepository.fetchFeed() } returns flowOf(Results.Success(mockData))
        feedUseCase.invokeFeed().test {
            val result = awaitItem()
            assert(result is Results.Success)
            assertEquals(mockData,(result as Results.Success).data)
            awaitComplete()
        }
    }

    @Test
    fun `invokeFeed when data return error` () = runTest {
        coEvery { feedRepository.fetchFeed() } returns flowOf(Results.Error("Something went wrong"))
        feedUseCase.invokeFeed().test {
            val result = awaitItem()
            assert(result is Results.Error)
            assertEquals("Something went wrong",(result as Results.Error).errorMessage)
            awaitComplete()

        }
    }
}