package com.example.roomdbtesting

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun GreetingScreen(name: String, navController: NavController) {

    var show  by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier.fillMaxSize()
            .padding(8.dp),

        contentAlignment = Alignment.Center
    ) {

        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally

        ) {

            if(show){
                Text("Greetings $name")
            }

            Spacer(modifier = Modifier.height(18.dp))

            Button(
                onClick = {
                show = !show
            },
                modifier = Modifier
                    .testTag(TestTags.GREET_BUTTON) // Does not need to use tag if the compose
                    // has text/content description which could be used to find the compose during test instead
            ) {
                Text("Click to show greetings text")
            }

            Button(
                onClick = {
                    navController.navigate("next")
                }
            ) {
                Text("next")
            }


        }
    }

}

object TestTags {

    const val GREET_BUTTON = "greetButton"
}
