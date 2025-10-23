package com.example.atividadefilmes.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.atividadefilmes.ui.screens.MovieFormScreen
import com.example.atividadefilmes.ui.screens.MovieListScreen
import com.example.atividadefilmes.ui.viewmodel.MovieViewModel

object Routes {
    const val LIST = "list"
    const val FORM = "form?movieId={movieId}" // -1 => novo
}

@Composable
fun AppNavGraph(sharedVm: MovieViewModel) {
    val nav = rememberNavController()

    NavHost(navController = nav, startDestination = Routes.LIST) {
        composable(Routes.LIST) {
            MovieListScreen(
                vm = sharedVm,                    // 👈 passa o mesmo VM
                onAdd  = { nav.navigate("form?movieId=-1") },
                onEdit = { id -> nav.navigate("form?movieId=$id") },
                onBack = null
            )
        }
        composable(
            route = Routes.FORM,
            arguments = listOf(navArgument("movieId") {
                type = NavType.IntType
                defaultValue = -1
            })
        ) { backStack ->
            val idArg = backStack.arguments?.getInt("movieId") ?: -1
            val id: Int? = if (idArg == -1) null else idArg

            MovieFormScreen(
                vm = sharedVm,                    // 👈 mesmo VM aqui também
                movieId = id,
                onDone = { nav.popBackStack() }
            )
        }
    }
}
