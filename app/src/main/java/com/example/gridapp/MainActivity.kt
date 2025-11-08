package com.example.gridapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.gridapp.screens.GridScreen
import com.example.gridapp.screens.InsertColumnsScreen
import com.example.gridapp.screens.InsertRowsScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val navController = rememberNavController()
            Surface(color = MaterialTheme.colors.background) {
                NavHost(navController = navController, startDestination = "insert_rows") {
                    composable("insert_rows") {
                        InsertRowsScreen(navController)
                    }
                    composable(
                        "insert_columns/{rows}",
                        arguments = listOf()
                    ) { backStackEntry ->
                        val rows = backStackEntry.arguments?.getString("rows")?.toIntOrNull() ?: 0
                        InsertColumnsScreen(navController, rows)
                    }
                    composable(
                        "grid_screen/{rows}/{columns}"
                    ) { backStackEntry ->
                        GridScreen(backStackEntry)
                    }
                }
            }
        }
    }
}
