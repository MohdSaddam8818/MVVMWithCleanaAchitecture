package com.api.july3

import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import coil3.compose.AsyncImage
import com.api.july3.domainLayer.model.FeedResponseModel
import com.api.july3.presentationLayer.FeedIntent
import com.api.july3.presentationLayer.FeedUiState
import com.api.july3.presentationLayer.FeedViewModel
import com.api.july3.ui.theme.July3Theme
import dagger.hilt.android.AndroidEntryPoint
import com.api.july3.manager.NavManager
import com.api.july3.manager.Routes
import com.google.gson.Gson

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            July3Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NavManager(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun FeedHomeScreen(modifier: Modifier = Modifier, navController: NavController) {
    val feedViewModel: FeedViewModel = hiltViewModel()
    val data by feedViewModel.feedList.collectAsStateWithLifecycle()
    LaunchedEffect(Unit) {
        if (data.data.isEmpty()){
            feedViewModel.feedIntent(FeedIntent.LoadFeedData)
        }
    }
    Box(modifier.fillMaxSize()) {
        if (data.isLoading) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
        } else {
            FeedListScreen(feedList = data, navController = navController)
        }
    }

}

@Composable
fun FeedListScreen(feedList: FeedUiState, navController: NavController) {
    Column(modifier = Modifier.fillMaxSize()) {
        if (feedList.errorMessage.isNotEmpty()) {
            Text(
                text = feedList.errorMessage,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.error,
                fontSize = 14.sp
            )
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(
                    items = feedList.data,
                    key = { it.index ?: it.hashCode() }) { feed ->
                    FeedItemScreen(feedItem = feed, navController = navController)
                }
            }
        }
    }
}

@Composable
fun FeedItemScreen(feedItem: FeedResponseModel, navController: NavController) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 10.dp), onClick = {
            val json = Uri.encode(Gson().toJson(feedItem))
            navController.navigate(Routes.Registration.createRoute(json)) {
                popUpTo(Routes.FeedHome.route) {
                    inclusive = false
                }
            }
        }
    ) {
        Row(modifier = Modifier.padding(10.dp), verticalAlignment = Alignment.CenterVertically) {
            AsyncImage(
                model = "https://rickandmortyapi.com/api/character/avatar/1.jpeg",
                contentDescription = feedItem.spell,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(90.dp)
                    .clip(
                        RoundedCornerShape(9.dp)
                    )
            )
            Spacer(modifier = Modifier.width(10.dp))
            Column() {
                Text(
                    text = "Name:${feedItem.spell}",
                    style = MaterialTheme.typography.bodyLarge,
                    color = colorResource(R.color.black),
                    fontSize = 15.sp
                )
                Text(
                    text = "Use:${feedItem.use}",
                    style = MaterialTheme.typography.bodyLarge,
                    color = colorResource(R.color.black),
                    fontSize = 15.sp
                )
            }
        }
    }

}

@Composable
fun RegistrationScreen(
    modifier: Modifier = Modifier,
    navController: NavController,
    feedItem: FeedResponseModel?
) {
    LaunchedEffect(feedItem) {
        feedItem?.let {
            println("Passed Model Data: Spell=${it.spell}, Use=${it.use}, Index=${it.index}")
        }
    }

    var name by rememberSaveable { mutableStateOf(feedItem?.spell ?: "") }
    var email by rememberSaveable { mutableStateOf("") }
    var phone by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var nameError by remember { mutableStateOf(false) }
    var emailError by remember { mutableStateOf(false) }
    var phoneError by remember { mutableStateOf(false) }
    var passwordError by remember { mutableStateOf(false) }
    var isSuccess by remember { mutableStateOf(false) }
 Box(modifier.fillMaxSize()){
     Column(modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
         OutlinedTextField(value = name,
             onValueChange = {name =it
             nameError = false},
             label = {Text("User Name")},
             placeholder = {Text("Enter User Name")},
             singleLine = true,
             modifier = Modifier.fillMaxWidth().padding(horizontal = 10.dp))
          if (nameError){
              Text(text = "Please enter user name", color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodyMedium, fontSize = 15.sp)
          }
          Spacer(modifier = Modifier.height(10.dp))
         OutlinedTextField(value = email,
             onValueChange = {email =it
                 emailError = false},
             label = {Text("Email")},
             placeholder = {Text("Enter email id")},
             singleLine = true,
             modifier = Modifier.fillMaxWidth().padding(horizontal = 10.dp))
         if (emailError){
             Text(text = "Please enter email id", color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodyMedium, fontSize = 15.sp)
         }
         Spacer(modifier = Modifier.height(10.dp))
         OutlinedTextField(value = phone,
             onValueChange = {
                 if (it.all { char -> char.isDigit() } && it.length <= 10) {
                     phone = it
                     phoneError = false
                 }
             },
             label = {Text("Phone")},
             placeholder = {Text("Enter phone number")},
             singleLine = true,
             modifier = Modifier.fillMaxWidth().padding(horizontal = 10.dp))
         if (phoneError){
             Text(text = "Please enter phone number", color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodyMedium, fontSize = 15.sp)
         }
         Spacer(modifier = Modifier.height(10.dp))
         OutlinedTextField(value = password,
             onValueChange = {password =it
                 passwordError = false},
             label = {Text("Password")},
             placeholder = {Text("Enter password")},
             singleLine = true,
             modifier = Modifier.fillMaxWidth().padding(horizontal = 10.dp))
         if (passwordError){
             Text(text = "Please enter password", color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodyMedium, fontSize = 15.sp)
         }
         Button(onClick = {
             var isValid =true
             if (name.isBlank()){
                 nameError = true
                 isValid =false
             }else if (email.isBlank()||!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()){
                 emailError = true
                 isValid =false
             }else if (phone.isBlank()||phone.length!=10){
                 phoneError = true
                 isValid =false
             }else if (password.isBlank()){
                 passwordError = true
                 isValid =false

             }
             if (isValid){
                 isSuccess = true
                 println("Api call successfully")
                 navController.navigate(Routes.FeedHome.route){
                 popUpTo(Routes.Registration.route){
                     inclusive = false
                 }
                 }
             }
         }, modifier = Modifier.fillMaxWidth().padding(vertical = 40.dp, horizontal = 10.dp)) {
             Text(text = "Submit")
         }
         if (isSuccess) {
             Text(text = "Api call successfully")
         }
     }
 }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    July3Theme {
        NavManager()
    }
}