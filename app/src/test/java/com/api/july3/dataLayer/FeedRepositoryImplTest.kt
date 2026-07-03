package com.api.july3.dataLayer

import app.cash.turbine.test
import com.api.july3.dataLayer.remote.ApiEndPoint
import com.api.july3.domainLayer.model.FeedResponseModel
import com.api.july3.utils.Results
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.flow.flowOf

import kotlinx.coroutines.test.runTest
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.ResponseBody.Companion.toResponseBody
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import retrofit2.Response

class FeedRepositoryImplTest {
    private val apiEndPoint: ApiEndPoint = mockk()
    private lateinit var feedRepositoryImpl: FeedRepositoryImpl


    @Before
    fun setUp(){
        feedRepositoryImpl = FeedRepositoryImpl(apiEndPoint)
    }

    @Test
    fun `fetchFeed when data return successfully` () = runTest{
        val mockList = listOf(FeedResponseModel(spell = "android",use = "android",index = 1))
        coEvery { apiEndPoint.getFeedData() } returns Response.success(mockList)
        feedRepositoryImpl.fetchFeed().test {
            val result =awaitItem()
            assert(result is Results.Success)
            assertEquals(mockList,(result as Results.Success).data)
            awaitComplete()
        }

    }
    @Test
    fun `fetchFeed when data return error` () = runTest {
        coEvery { apiEndPoint.getFeedData() } returns Response.error(400,"Something went to wrong from server side".toResponseBody(  "text/plain".toMediaType()))

        feedRepositoryImpl.fetchFeed().test {
            val result = awaitItem()
            assert(result is Results.Error)
/*
            assertEquals("Something went to wrong from server side",(result as Results.Error).errorMessage)
*/
            awaitComplete()
        }
    }

}