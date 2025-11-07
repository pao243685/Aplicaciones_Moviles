package com.paola.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels

import androidx.compose.runtime.collectAsState

import com.paola.myapplication.DataStore.DarkMode
import com.paola.myapplication.Navegation.NavManager
import com.paola.myapplication.ViewModel.UserViewModel
import com.paola.myapplication.ui.theme.MyApplicationTheme
import dagger.hilt.android.AndroidEntryPoint


@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        val viewModel: UserViewModel by viewModels()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
             val darkModeStore = DarkMode(this)
             val darkMode = darkModeStore.getDarkMode.collectAsState(initial = false)
            MyApplicationTheme(darkTheme = darkMode.value) {
            NavManager(viewModel)
              }
        }
    }
}

