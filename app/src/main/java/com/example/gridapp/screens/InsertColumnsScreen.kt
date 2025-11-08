package com.example.gridapp.screens

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material.MaterialTheme
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.gridapp.elements.AppButton
import com.example.gridapp.elements.AppTitle
import com.example.gridapp.elements.NumberTextField

// -------------------------
// Main Screen Composable
// -------------------------
@Composable
fun InsertColumnsScreen(navController: NavController, rows: Int) {
    var columns by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(16.dp)
    ) {
        AppTitle(text = "Insert Columns")

        NumberTextField(
            value = columns,
            onValueChange = { columns = it }
        )

        Spacer(modifier = Modifier.height(16.dp))

        AppButton(
            text = "Next",
            onClick = {
                val colNumber = columns.toIntOrNull()
                if (colNumber != null) {
                    navController.navigate("grid_screen/$rows/$colNumber")
                }
            }
        )
    }
}

// -------------------------
// Preview Composable
// -------------------------
@Preview(showBackground = true)
@Composable
fun InsertColumnsScreenPreview() {
    // For preview, we create a dummy NavController
    val navController = rememberNavController()
    MaterialTheme {
        InsertColumnsScreen(navController = navController, rows = 3)
    }
}
