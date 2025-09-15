package com.example.marvel.ui.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.marvel.ui.screens.CharacterDetailScreen
import com.example.marvel.ui.screens.CharacterListScreen
import com.example.marvel.ui.viewmodels.CharacterDetailViewModel
import com.example.marvel.ui.viewmodels.CharacterListViewModel

sealed class Screen(val route: String) {
    object List : Screen("list")
    object Detail : Screen("detail/{id}") {
        fun createRoute(id: Int) = "detail/$id"
    }
}

@Composable
fun MarvelNavigation(navController: NavHostController) {
    NavHost(navController = navController, startDestination = Screen.List.route) {

        // List screen
        composable(Screen.List.route) {
            val listViewModel: CharacterListViewModel = hiltViewModel()
            CharacterListScreen(
                viewModel = listViewModel,
                onOpenDetails = { id ->
                    navController.navigate(Screen.Detail.createRoute(id))
                }
            )
        }

        // Detail screen
        composable(
            route = Screen.Detail.route,
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("id") ?: 0
            val detailViewModel: CharacterDetailViewModel = hiltViewModel()
            CharacterDetailScreen(
                viewModel = detailViewModel, 
                id = id,
                onNavigateBack = { navController.popBackStack() } // Add this!
            )
        }
    }
}
