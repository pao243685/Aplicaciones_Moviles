package com.paola.cuartitoscapp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import coil.request.ImageRequest

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailsView(navController: NavController, id: Long, students: List<Student>){
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text("Details", color = Color(0xFFFFFFFF))
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color(0xFF264653)
                ),
                navigationIcon = {
                    IconButton(
                        onClick = {
                            navController.popBackStack()
                        }
                    ) {
                        Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "", tint = Color(0xFFFFFFFF))
                    }
                }
            )
        }
    ) {

        DetailsContent(it, id, students, navController)
    }
}


@Composable
fun DetailsContent(paddingValues: PaddingValues, id: Long, students: List<Student>, navController: NavController){
    val student = students.find { it.id == id }
    Box(
        modifier = Modifier.fillMaxSize().background(Color(0xFFE9C46A))
    ){
    Column(
        modifier = Modifier
            .padding(paddingValues)
            .fillMaxSize()
    ) {

        if (student != null) {
            Text("ID: ${student.id}")
            Text("Nombre: ${student.name}")
            Text("Descripcion: ${student.descriptor}")
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(student.imagen)
                    .crossfade(true)
                    .build(),
                placeholder = painterResource(R.drawable.carga),
                error = painterResource(R.drawable.perla),
                contentDescription = "Foto de ${student.name}",
                modifier = Modifier
                    .size(150.dp)
                    .padding(8.dp)
            )

        } else {
            Text("Estudiante no encontrado")
        }
        Spacer(Modifier.height(50.dp))
        Button(
            modifier = Modifier.background(Color(0xFF264653)),
            onClick = {
                navController.navigate("DetailsEdit/${student?.id}")
            }
        ){
            Text("Editar", fontSize = 20.sp)
        }
    }
}

}


@Composable
fun DetailsViewEdit(navController: NavController, id: Long, students: List<Student>){
    val student = students.find { it.id == id }
    var  newName by remember { mutableStateOf(student?.name?: "") }
    var newDescriptor  by remember { mutableStateOf(student?.descriptor?: "") }

    Box(
        modifier = Modifier.fillMaxSize()
            .background(Color(0xFFE9C46A))
            .padding(top = 50.dp, start = 20.dp, end = 20.dp)


    ){
        Column {

            OutlinedTextField(
                value = newName,
                onValueChange = { newName = it},
                label = {Text("Nombre")}

            )
            Spacer(Modifier.height(40.dp))
            OutlinedTextField(
                value = newDescriptor,
                onValueChange = { newDescriptor = it},
                label = {Text("Descripción")}

            )
            Spacer(Modifier.height(50.dp))
            Button(
                onClick = {
                    student?.name = newName
                    student?.descriptor = newDescriptor
                    navController.popBackStack()
                }
            ) {
                Text("Guardar")
            }
        }
    }

}
