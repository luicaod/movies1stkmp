package com.example.movies

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.movies.navigation.AppRoutes
import com.example.movies.ui.movies.MoviesListRoute

@Composable
@Preview
fun App() {
    MaterialTheme {
        val navController = rememberNavController()
        NavHost(navController, startDestination = AppRoutes.MoviesList) {
            composable<AppRoutes.MoviesList>{
                MoviesListRoute()
            }
            composable<AppRoutes.MovieDetails>{
                //MovieDetailsScreen()
            }
        }
    }
}