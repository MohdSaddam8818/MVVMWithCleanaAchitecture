package com.api.june22

import android.R
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import dagger.hilt.android.AndroidEntryPoint
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import com.api.june22.domainLayer.model.FeedResponseModel
import com.api.june22.presentationLayer.FeedIntent
import com.api.june22.presentationLayer.FeedUiState
import com.api.june22.presentationLayer.FeedViewModel
import com.api.june22.ui.theme.June22Theme

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            June22Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    FeedHomeScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}


@Composable
fun FeedHomeScreen(modifier: Modifier = Modifier, feedViewModel: FeedViewModel = hiltViewModel()) {
    val data by feedViewModel.feedList.collectAsStateWithLifecycle()
    LaunchedEffect(Unit) {
        feedViewModel.feedIntent(FeedIntent.LoadFeedData)
    }
    Box(modifier.fillMaxSize()) {
        if (data.isLoading) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
        } else {
            FeedList(feedList = data)
        }
    }

}

@Composable
fun FeedList(feedList: FeedUiState) {

    Column(modifier = Modifier.padding(10.dp)) {
        if (feedList.errorMessage.isNotEmpty()) {
            Text(
                text = feedList.errorMessage,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onError,
                fontSize = 15.sp
            )
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(
                    items = feedList.data,
                    key = { it.index ?: it.hashCode() }
                ) {feed->
                    FeedItem(feed)
                }
            }
        }
    }

}

@Composable
fun FeedItem(feedItem: FeedResponseModel) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 10.dp)
    ) {
        Row(modifier = Modifier.padding(10.dp)) {
                 AsyncImage(model = "https://yavuzceliker.github.io/sample-images/image-1021.jpg",
                     contentDescription = feedItem.spell, modifier = Modifier.size(90.dp).clip(
                         RoundedCornerShape(10.dp)
                     ))
            Spacer(modifier = Modifier.width(10.dp))
            Column(modifier = Modifier.padding()) {
                Text(
                    text = "Name: ${feedItem.spell}",
                    style = MaterialTheme.typography.bodyLarge,
                    color = colorResource(R.color.black),
                    fontSize = 15.sp
                )
                Text(
                    text = "User: ${feedItem.use}",
                    style = MaterialTheme.typography.bodyLarge,
                    color = colorResource(R.color.black),
                    fontSize = 15.sp
                )
            }
        }
    }

}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    val feedItem = FeedResponseModel(index = 0, spell = "android", use = "Android developer")

    June22Theme {
        FeedItem(feedItem = feedItem)
    }
}