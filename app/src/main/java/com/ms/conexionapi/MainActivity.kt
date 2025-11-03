package com.ms.conexionapi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ms.conexionapi.ui.screens.PostScreen
import com.ms.conexionapi.ui.theme.ConexionAPITheme
import com.ms.conexionapi.viewmodel.PostViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ConexionAPITheme {
                val postViewModel: PostViewModel = viewModel()
                PostScreen(postViewModel)
            }
        }
    }
}
