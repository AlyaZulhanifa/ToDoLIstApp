package com.example.todolistapp.navigation

import androidx.compose.animation.*
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.todolistapp.ui.TaskViewModel
import com.example.todolistapp.ui.screens.AddTaskScreen
import com.example.todolistapp.ui.screens.TaskDetailScreen
import com.example.todolistapp.ui.screens.TaskListScreen

sealed class Screen(val route: String) {
    object List : Screen("task_list")
    object Add : Screen("add_task")
    object Detail : Screen("task_detail/{taskId}") {
        fun createRoute(taskId: Int) = "task_detail/$taskId"
    }
}

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun NavGraph(navController: NavHostController, viewModel: TaskViewModel) {
    NavHost(
        navController = navController,
        startDestination = Screen.List.route
    ) {
        composable(
            route = Screen.List.route,
            enterTransition = { slideInHorizontally { it } + fadeIn() },
            exitTransition = { slideOutHorizontally { -it } + fadeOut() },
            popEnterTransition = { slideInHorizontally { -it } + fadeIn() },
            popExitTransition = { slideOutHorizontally { it } + fadeOut() }
        ) {
            TaskListScreen(navController, viewModel)
        }

        composable(
            route = Screen.Add.route,
            enterTransition = { slideInHorizontally { it } + fadeIn() },
            exitTransition = { slideOutHorizontally { -it } + fadeOut() },
            popEnterTransition = { slideInHorizontally { -it } + fadeIn() },
            popExitTransition = { slideOutHorizontally { it } + fadeOut() }
        ) {
            AddTaskScreen(navController, viewModel)
        }

        composable(
            route = Screen.Detail.route,
            enterTransition = { slideInHorizontally { it } + fadeIn() },
            exitTransition = { slideOutHorizontally { -it } + fadeOut() },
            popEnterTransition = { slideInHorizontally { -it } + fadeIn() },
            popExitTransition = { slideOutHorizontally { it } + fadeOut() }
        ) { backStackEntry ->
            val taskId = backStackEntry.arguments?.getString("taskId")?.toInt() ?: 0
            TaskDetailScreen(navController, viewModel, taskId)
        }
    }
}
