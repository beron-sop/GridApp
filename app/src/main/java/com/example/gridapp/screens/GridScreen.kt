package com.example.gridapp.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.navigation.NavBackStackEntry
import com.example.gridapp.elements.GridItem

@Composable
fun GridScreen(backStackEntry: NavBackStackEntry) {
    // Get rows and columns from navigation arguments
    val rows = backStackEntry.arguments?.getString("rows")?.toIntOrNull() ?: 0
    val columns = backStackEntry.arguments?.getString("columns")?.toIntOrNull() ?: 0

    // Screen width in dp
    val screenWidth = LocalConfiguration.current.screenWidthDp.dp
    val spacing = 12.dp

    // Calculate dynamic item width so all columns fit evenly
    val itemWidth = if (columns > 0) (screenWidth - (spacing * (columns + 1))) / columns else 0.dp

    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(spacing),
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(horizontal = spacing, vertical = spacing)
    ) {
        items(rows) { rowIndex ->
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(spacing),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(columns) { columnIndex ->
                    GridItem(
                        row = rowIndex,
                        column = columnIndex,
                        modifier = Modifier.width(itemWidth) // Responsive width
                    )
                }
            }
        }
    }
}
