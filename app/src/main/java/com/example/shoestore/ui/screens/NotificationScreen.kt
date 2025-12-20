package com.example.shoestore.ui.screens

import HomeWithBottomNavigation
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.shoestore.ui.theme.TypographyApplication

@Composable
fun NotificationScreen(modifier: Modifier = Modifier, onProfile: () -> Unit = {}, onHome: () -> Unit = {}, onFavorite: () -> Unit = {}, onNotification: () -> Unit = {}, onCart: () -> Unit = {}) {
    Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
        Spacer(modifier = Modifier.weight(1f))
        Text(text = "Notification screen", style = TypographyApplication.headingBold30)
        Spacer(modifier = Modifier.weight(1f))
        HomeWithBottomNavigation(1, onProfile = onProfile, onHome = onHome, onFavorite = onFavorite, onCart = onCart)
    }
}

@Preview
@Composable
private fun NotificationScreenPreview() {
    NotificationScreen()
}