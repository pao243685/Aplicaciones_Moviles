package com.paola.myapplication.vistas

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.paola.myapplication.Room.Entity.User
import com.paola.myapplication.ViewModel.UserViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun vistaUsuarios(navController: NavController,viewModel: UserViewModel){
    val userList by viewModel.userList.collectAsState()
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(text = "Usuarios")
                },
                navigationIcon = {
                    IconButton(onClick = {navController.popBackStack()}) {
                        Icon(imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Arrow Back",
                            tint = MaterialTheme.colorScheme.onBackground
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ){
            LazyColumn(
                modifier = Modifier.weight(1f).fillMaxSize().height(20.dp).padding(5.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ){
                items(userList){ user ->
                    Text(text = user.name,
                        modifier = Modifier.padding(start = 16.dp)
                        )
                }
            }

            Button(onClick = {
                navController.navigate("Agregar")
            }) {
                Text(text = "Agregar usuario")
            }
        }
    }
}

@Composable
fun addUser(navController: NavController, UserViewModel: UserViewModel){

    var name by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(30.dp)
    ){
       Column {
           IconButton(
               onClick = { navController.popBackStack() }
           ) {
               Icon(
                   imageVector = Icons.Default.ArrowBack,
                   contentDescription = "Regresar",
                   tint = MaterialTheme.colorScheme.onBackground
               )
           }
           Spacer(modifier = Modifier.height(20.dp))
           Text("Añadir Usuario", fontSize = 30.sp, color = MaterialTheme.colorScheme.onBackground)
           Spacer(modifier = Modifier.height(30.dp))
           OutlinedTextField(
               value = name,
               onValueChange = { name = it },
               label = { Text("Nombre", color = MaterialTheme.colorScheme.onBackground) },
               singleLine = true

           )
           OutlinedTextField(
               value = password,
               onValueChange = { password = it },
               label = { Text("Contraseña", color = MaterialTheme.colorScheme.onBackground) },
               singleLine = true
           )
           Spacer(modifier = Modifier.height(30.dp))
           Button(onClick = {
               UserViewModel.addUser(User(name = name, password = password))
               navController.popBackStack()
           }) {

               Text(text = "Añadir")
           }
       }

    }
}