package com.example.shoestore.ui.screens

import HomeWithBottomNavigation
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun CartScreen(modifier: Modifier = Modifier, onProfile: () -> Unit = {}, onHome: () -> Unit = {}, onFavorite: () -> Unit = {}, onNotification: () -> Unit = {}, onCart: () -> Unit = {}) {
    Column(modifier = Modifier.fillMaxSize()) {
        Text(text = "Cart screen")
        Spacer(modifier = Modifier.weight(1f))
        HomeWithBottomNavigation(2, onProfile = onProfile, onHome = onHome, onNotification = onNotification, onFavorite = onFavorite)
    }
}

@Preview
@Composable
private fun CartScreenPreview() {
    CartScreen()
}