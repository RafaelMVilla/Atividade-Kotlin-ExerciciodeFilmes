package com.example.atividadefilmes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import com.example.atividadefilmes.ui.navigation.AppNavGraph
import com.example.atividadefilmes.ui.viewmodel.MovieViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // 1️⃣ Cria UMA instância para o app todo
            val sharedVm: MovieViewModel = viewModel()

            MaterialTheme {
                Surface {
                    // 2️⃣ Passa o VM para o NavGraph e telas
                    AppNavGraph(sharedVm = sharedVm)
                }
            }
        }
    }
}
