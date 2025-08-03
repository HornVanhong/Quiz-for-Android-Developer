package com.example.user_manager_app.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.user_manager_app.viewmodel.UserViewModel
import com.example.user_manager_app.ui.screens.AddUserScreen
import com.example.user_manager_app.ui.screens.EditUserScreen
import com.example.user_manager_app.ui.screens.UserListScreen
@Composable
fun AppNavGraph(viewModel: UserViewModel) {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "user_list") {
        composable("user_list") {
            UserListScreen(viewModel, navController)
        }
        composable("add_user") {
            AddUserScreen(viewModel, navController)
        }
        composable("edit_user/{userId}") { backStackEntry ->
            val userId = backStackEntry.arguments?.getString("userId")?.toIntOrNull()
            if (userId != null) {
                EditUserScreen(viewModel, navController, userId)
            }
        }
    }
}
