package com.example.gridapp.screens

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.navigation.NavController
import com.example.gridapp.elements.AppButton
import com.example.gridapp.elements.AppTitle
import com.example.gridapp.elements.NumberTextField

@Composable
fun InsertRowsScreen(navController: NavController) {
    var rows by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding() // Ensures content starts below status bar
            .padding(16.dp)
    ) {
        AppTitle(text = "Insert Rows")

        NumberTextField(
            value = rows,
            onValueChange = { rows = it }
        )

        Spacer(modifier = Modifier.height(16.dp))

        AppButton(
            text = "Next",
            onClick = {
                val rowNumber = rows.toIntOrNull()
                if (rowNumber != null) {
                    navController.navigate("insert_columns/$rowNumber")
                }
            }
        )
    }
}
