package com.example.shoestore.ui.screens

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun FavoritesScreen(modifier: Modifier = Modifier) {
    Text(text = "Favorites screen")
}

@Preview
@Composable
private fun FavoritesScreenPreview() {
    FavoritesScreen()
}