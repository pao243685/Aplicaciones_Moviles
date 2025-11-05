package com.paola.cuartitoscapp

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

@Composable
fun NavManager(){
    val students = AllStudents()
    val navController = rememberNavController()

    NavHost(
        navController,
        startDestination = "Dashboard"
    ){
        composable("Dashboard") {
            Estudiantes(navController)
        }
        composable("Details/{id}", arguments = listOf(
            navArgument(name="id"){
                type = NavType.LongType
            }
        )) {
            val id = it.arguments?.getLong("id") ?: 0
            DetailsView(navController, id, students)
        }

        composable("DetailsEdit/{id}", arguments = listOf(
            navArgument(name="id"){
                type = NavType.LongType
            }
        )) {
            val id = it.arguments?.getLong("id") ?: 0
            DetailsViewEdit(navController, id, students)
        }
    }
}
