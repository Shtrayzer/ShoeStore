package com.example.shoestore.ui.screens

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun NotificationScreen(modifier: Modifier = Modifier) {
    Text(text = "Notification screen")
}

@Preview
@Composable
private fun NotificationScreenPreview() {
    NotificationScreen()
}