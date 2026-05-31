package com.example.roomdbtesting

import androidx.compose.material3.Text
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsNotDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.navigation.compose.ComposeNavigator
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.testing.TestNavHostController
import com.example.roomdbtesting.ui.theme.RoomDbTestingTheme
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import org.junit.Before
import org.junit.Rule
import org.junit.Test


@HiltAndroidTest
//@UninstallModules(AppModule::class)
class GreetingScreenTest {

    // only if we need hilt/dependency injection
    @get:Rule(order = 0)
    val hiltRule = HiltAndroidRule(this)

    @get:Rule(order = 1)
//    val composeRule = createAndroidComposeRule<MainActivity>() // If not want to run in isolation
    val composeRule = createComposeRule()

    private lateinit var navController : TestNavHostController

    @Before
    fun setUp(){
        hiltRule.inject()

        composeRule.setContent {
            navController = TestNavHostController(LocalContext.current).apply {

                navigatorProvider.addNavigator(ComposeNavigator())
            }

            RoomDbTestingTheme {
                NavHost(
                    navController = navController,
                    startDestination = Screen.GreetScreen.route
                ){
                    composable(route = Screen.GreetScreen.route){

                        GreetingScreen("test", navController)
                    }

                    composable("next"){

                        Text("Text Screen")
                    }
                }
            }
        }

//        composeRule.setContent {
//            val navController = rememberNavController()
//
//            RoomDbTestingTheme {
//                NavHost(
//                    navController = navController,
//                    startDestination = Screen.GreetScreen.route
//                ){
//                    composable(route = Screen.GreetScreen.route){
//
//                        GreetingScreen("test", navController)
//                    }
//
//                    composable("next"){
//
//                        Text("Text Screen")
//                    }
//                }
//            }
//        }
    }


    @Test
    fun clickGreetButton_isVisible(){

        composeRule.onNodeWithText("Greetings test").assertDoesNotExist()
        composeRule.onNodeWithText("Greetings test").assertIsNotDisplayed()
        composeRule.onNodeWithTag(TestTags.GREET_BUTTON).performClick()
        composeRule.onNodeWithText("Greetings test").assertIsDisplayed()
    }

    //  UI-DRIVEN navigation test
    @Test
    fun navigation_isWorking(){

        composeRule.onNodeWithText("next").assertIsDisplayed()

        composeRule.onNodeWithText("next").performClick()

        composeRule.onNodeWithText("Text Screen").assertIsDisplayed()
    }

    // Direct NavController state test (no UI clicks)
    @Test
    fun navigationTestWithoutUI(){

        composeRule.runOnUiThread {
            navController.navigate("next")
        }

        assert(navController.currentBackStackEntry?.destination?.route == "next")
    }

}