package com.paola.examenc3.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.paola.examenc3.ui.screens.*
import com.paola.examenc3.ui.viewmodel.PokemonViewModel

sealed class Screen(val route: String) {
    object Loading : Screen("loading")
    object Search : Screen("search")
    object Detail : Screen("detail/{pokemonName}") {
        fun createRoute(pokemonName: String) = "detail/$pokemonName"
    }
    object Favorites : Screen("favorites")
}

@Composable
fun NavGraph(
    navController: NavHostController,
    viewModel: PokemonViewModel
) {
    NavHost(navController = navController, startDestination = Screen.Loading.route) {
        composable(Screen.Loading.route) {
            LoadingScreen(
                viewModel = viewModel,
                onPokemonClick = { name ->
                    navController.navigate(Screen.Detail.createRoute(name))
                },
                onSearchClick = { navController.navigate(Screen.Search.route) },
                onFavoritesClick = { navController.navigate(Screen.Favorites.route) }

            )
        }

        composable(Screen.Search.route) {
            SearchScreen(
                viewModel = viewModel,
                onPokemonClick = { name ->
                    navController.navigate(Screen.Detail.createRoute(name))
                },
                onFavoritesClick = {
                    navController.navigate(Screen.Favorites.route)
                },
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(
            route = Screen.Detail.route,
            arguments = listOf(navArgument("pokemonName") { type = NavType.StringType })
        ) { backStackEntry ->
            val pokemonName = backStackEntry.arguments?.getString("pokemonName") ?: ""
            DetailScreen(
                viewModel = viewModel,
                pokemonName = pokemonName,
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(Screen.Favorites.route) {
            FavoritesScreen(
                viewModel = viewModel,
                onPokemonClick = { name ->
                    navController.navigate(Screen.Detail.createRoute(name))
                },
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
