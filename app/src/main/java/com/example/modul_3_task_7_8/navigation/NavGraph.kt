package com.example.modul_3_task_7_8.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.modul_3_task_7_8.presentation.ui.screen.TodoDetailScreen
import com.example.modul_3_task_7_8.presentation.ui.screen.TodoListScreen
import com.example.modul_3_task_7_8.presentation.viewmodel.TodoListViewModel
import com.example.modul_3_task_7_8.presentation.viewmodel.TodoViewModelFactory


@Composable
fun NavGraph(
    navController: NavHostController = rememberNavController()
) {
    val context = LocalContext.current
    val viewModelFactory = remember { TodoViewModelFactory(context) }

    NavHost(
        navController = navController,
        startDestination = "list"
    ) {
        composable("list") { backStackEntry ->
            val viewModel: TodoListViewModel = viewModel(
                backStackEntry,
                factory = viewModelFactory
            )

            TodoListScreen(
                navController = navController,
                viewModel = viewModel
            )
        }

        composable("detail/{taskId}") { backStackEntry ->
            val taskId = backStackEntry.arguments?.getString("taskId")?.toIntOrNull()

            if (taskId != null) {
                val parentEntry = remember(backStackEntry) {
                    navController.getBackStackEntry("list")
                }

                val viewModel: TodoListViewModel = viewModel(
                    parentEntry,
                    factory = viewModelFactory
                )

                TodoDetailScreen(
                    navController = navController,
                    taskId = taskId,
                    viewModel = viewModel
                )
            }
        }
    }
}