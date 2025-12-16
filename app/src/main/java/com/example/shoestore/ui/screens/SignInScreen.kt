package com.example.shoestore.ui.screens


import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.shoestore.ui.viewmodel.SignUpViewModel

@Composable
fun SignInScreen(modifier: Modifier = Modifier) {
    Text(text = "sign in screen")
}

@Preview
@Composable
private fun SignInScreenPreview() {
    SignInScreen()
}