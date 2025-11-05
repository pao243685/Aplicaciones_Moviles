package com.paola.cuartitoscapp

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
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
fun Estudiantes(navController: NavController) {
    var students = AllStudents()
  Box(
      modifier = Modifier.fillMaxSize().background(Color(0xFF264653))
  ){
      Scaffold(
          containerColor = Color(0xFF264653),
          topBar = {
              CenterAlignedTopAppBar(
                  title = { Text("Dashboard", color = Color.White) },
                  colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                      containerColor = Color(0xFF264653)
                  )
              )
          }
      ) {
          Content(it, students, navController)
      }
  }
}


@Composable
fun AllStudents(): List<Student>{
    var students = listOf<Student>(
        Student(1L, "Alondra", "estudia medicina","https://i.pinimg.com/736x/e6/e1/0b/e6e10bf01cd703b94e26e35216eeffe8.jpg"),
        Student(2L, "Mayte", " estudia software","https://tse2.mm.bing.net/th/id/OIP.4tSMtoF70pPAHnNyijY80wAAAA?pid=Api&P=0&h=180"),
        Student(3L, "Derek", " estudia software","https://renewannewithane.neocities.org/img/muriel.jpg"),
        Student(4L, "Danielli", "estudia gaastronomia","https://renewannewithane.neocities.org/img/muriel.jpg"),
        Student(5L, "Perla", "no estudia","https://renewannewithane.neocities.org/img/muriel.jpg"),
        Student(6L, "Demian", "estudia artes",""),
        Student(7L, "Alondra", "estudia medicina","https://tse2.mm.bing.net/th/id/OIP.4tSMtoF70pPAHnNyijY80wAAAA?pid=Api&P=0&h=180"),
        Student(8L, "Gilbert", " estudia software","https://i.pinimg.com/736x/58/17/fb/5817fbe6a1887d6f7012e5307a6f98f3.jpg"),
        Student(9L, "Diana", " estudia software","https://www.okchicas.com/wp-content/uploads/2020/06/Anne-With-an-E-3.jpg"),
        Student(10L, "Danielli", "estudia gaastronomia","https://renewannewithane.neocities.org/img/muriel.jpg"),
        Student(11L, "Perla", "no estudia",""),
        Student(12L, "Demian", "estudia artes","https://liferampup.com/wp-content/uploads/2021/05/Cory-Gruter-Andrew-1.jpg"),
        Student(13L, "Danielli", "estudia gaastronomia",""),
        Student(14L, "Perla", "no estudia",""),
        Student(15L, "Demian", "estudia artes","")

    )
    return students
}


@Composable
fun Content(paddingValues: PaddingValues, students: List<Student>,navController: NavController){
    Box(
        modifier = Modifier.fillMaxSize().background(Color(0xFF264653))
    ){
        LazyColumn (
            modifier = Modifier
                .padding(paddingValues)
                .padding(horizontal = 10.dp)
        ) {
            items(students){ student ->
                Box(
                    modifier = Modifier
                        .clickable {
                            navController.navigate("Details/${student.id}")
                        }
                        .height(160.dp)
                        .width(400.dp)
                        .background( color = Color(0xFF2A9D8F), shape = RoundedCornerShape(5.dp))
                        .wrapContentSize(Alignment.Center)
                ){
                    Row {
                        Text(student.name, color = Color.Black, fontSize = 26.sp)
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
                    }
                }
                Spacer(modifier = Modifier.height(10.dp))
            }
        }
    }
}