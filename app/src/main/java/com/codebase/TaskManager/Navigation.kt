package com.codebase.TaskManager

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController


@Composable
fun Navigation() {

    val navController = rememberNavController()


    NavHost(navController = navController, startDestination = "TaskDetails") {
        composable("TaskDetails") {

            TaskDetails(
                NavigateToAddItems = { navController.navigate("AddItems") },
                navcontroller = navController
            )
        }
    }
}