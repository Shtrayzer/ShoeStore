package com.example.shoestore

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.shoestore.ui.screens.SignUpScreen
import com.example.shoestore.ui.theme.ShoeStoreTheme
import com.example.shoestore.ui.viewmodels.SignUpViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        val signUpViewModel: SignUpViewModel = SignUpViewModel()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ShoeStoreTheme {
                SignUpScreen(viewModel = signUpViewModel)
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ShoeStoreTheme {
        Greeting("Android")
    }
}