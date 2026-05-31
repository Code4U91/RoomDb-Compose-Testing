package com.example.roomdbtesting

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.roomdbtesting.ui.theme.RoomDbTestingTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RoomDbTestingTheme {
                Surface (color = MaterialTheme.colorScheme.background) {

                    val navController = rememberNavController()

                    NavHost(
                        navController = navController,
                        startDestination = Screen.GreetScreen.route
                    ) {

                        composable(route = Screen.GreetScreen.route){

                            GreetingScreen(name = "Android", navController )
                        }

                        composable("next"){

                            Text("Next Screen")
                        }
                    }
                }
            }
        }
    }
}

sealed class Screen(val route : String){
    object GreetScreen : Screen("greetScreen")
}