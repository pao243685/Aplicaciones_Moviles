package com.paola.myapplication.vistas

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState

import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment

import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

import androidx.navigation.NavController
import com.paola.myapplication.DataStore.DarkMode
import kotlinx.coroutines.launch


@Composable
fun Configuracion(navController: NavController ){
      val context = LocalContext.current
      val scope = rememberCoroutineScope()
      val darkModeStore = DarkMode(context)
      val darkMode = darkModeStore.getDarkMode.collectAsState(initial = false)

    Box(
        modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)
            .padding(20.dp)

    ){
        Column {
            IconButton(
                onClick = { navController.popBackStack() }
            ) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "",
                    tint = MaterialTheme.colorScheme.onBackground
                )
            }
            Spacer(modifier = Modifier.height(20.dp)
            )

            Box(
                modifier = Modifier
                    .fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column {
                    Text("Cambiar de modo", color = MaterialTheme.colorScheme.onBackground)
                    Spacer(modifier = Modifier.height(20.dp))
                    Switch(
                        checked = darkMode.value,
                        onCheckedChange = {
                                isChecked -> scope.launch {
                            darkModeStore.saveDarkMode(isChecked)
                            }
                        }
                    )
                }
            }
            Spacer(modifier = Modifier.width(20.dp))

        }

    }
}