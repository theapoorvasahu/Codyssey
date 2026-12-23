package com.example.codyssey.ui.navigation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.codyssey.ui.screens.home.HomeScreen
import com.example.codyssey.ui.screens.journey.JourneyScreen
import com.example.codyssey.ui.screens.lesson.LessonScreen
import com.example.codyssey.ui.screens.lesson.LessonViewModel
import com.example.codyssey.ui.screens.profile.ProfileScreen
import com.example.codyssey.ui.screens.projects.ProjectsScreen
import com.example.codyssey.ui.screens.welcome.WelcomeScreen
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavType
import androidx.navigation.navArgument
import com.example.codyssey.ui.screens.journey.JourneyViewModel

@Composable
fun AppNavHost(
    navController: NavHostController,
    innerPadding: PaddingValues
){
    val lessonViewModel: LessonViewModel = hiltViewModel()

    NavHost(
        navController = navController,
        startDestination = Screen.Welcome.route
    ) {

        composable(Screen.Welcome.route){
            WelcomeScreen(
                onGetStarted = {
                    navController.navigate(Screen.Home.route){
                        popUpTo(Screen.Welcome.route) {
                            inclusive = true
                        }
                    }
                }
            )
        }
        composable(Screen.Home.route) {
            HomeScreen(
                innerPadding = innerPadding,
                onQuestClick = { questId ->
                    navController.navigate(Screen.Journey.createRoute(questId))
                }
            )
        }

        composable(
            route = Screen.Journey.route,
            arguments = listOf(navArgument("questId") {
                type = NavType.IntType
                defaultValue = 1
            })
        ) {
            val journeyViewModel: JourneyViewModel = hiltViewModel()
            JourneyScreen(
                onLessonClick = { lessonId ->
                    navController.navigate(Screen.Lesson.createRoute(lessonId))
                },
                journeyViewModel = journeyViewModel,
                innerPadding = innerPadding
            )
        }
        composable(Screen.Projects.route) {
            ProjectsScreen(
                innerPadding = innerPadding
            )
        }
        composable(Screen.Profile.route) {
            ProfileScreen(
                innerPadding = innerPadding
            )
        }
        composable(
            route = Screen.Lesson.route
        ) { backStackEntry ->

            val lessonId =
                backStackEntry.arguments
                    ?.getString("lessonId")
                    ?.toIntOrNull() ?: 0

            LessonScreen(
                lessonId = lessonId,
                lessonViewModel = lessonViewModel,
                innerPadding = innerPadding,
                onLessonCompleted = {
                    navController.popBackStack()
                }
            )
        }

    }
}