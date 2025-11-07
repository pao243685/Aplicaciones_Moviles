package com.paola.myapplication.Navegation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.paola.myapplication.ViewModel.UserViewModel
import com.paola.myapplication.vistas.Configuracion
import com.paola.myapplication.vistas.VistaPrincipal
import com.paola.myapplication.vistas.addUser
import com.paola.myapplication.vistas.vistaUsuarios


@Composable
fun NavManager(viewModel: UserViewModel){
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "Inicio"){
        composable ("Inicio"){
            VistaPrincipal(navController)
        }
        composable ("Config"){
            Configuracion(navController)
        }
        composable("Usuarios"){
            vistaUsuarios(navController,viewModel)
        }
        composable("Agregar") {
            addUser(navController, viewModel)

        }
    }
}