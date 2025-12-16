package com.example.shoestore

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.myapplication.ui.viewModel.VerifyOTPViewModel
import com.example.shoestore.ui.screens.Home
import com.example.shoestore.ui.screens.OtpVerificationScreen
import com.example.shoestore.ui.screens.SignInScreen
import com.example.shoestore.ui.screens.SignUpScreen
import com.example.shoestore.ui.theme.ShoeStoreTheme
import com.example.shoestore.ui.viewmodel.SignInViewModel
import com.example.shoestore.ui.viewmodel.SignUpViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ShoeStoreTheme {
                var currentScreen by remember { mutableStateOf("signup") }
                when (currentScreen) {
                    "signup" -> {
                        val viewModel = remember { SignUpViewModel() }
                        SignUpScreen(
                            viewModel = viewModel,
                            onSignUpSuccess = { currentScreen = "otpVerify" }
                        )
                    }
    ё
                    "signIn" -> {
                        val viewModel = remember { SignInViewModel() }
                        SignInScreen(
                            viewModel = viewModel,
                            onVerifyOTPSuccess = { currentScreen = "home" }
                        )
                    }
                    "otpVerify" -> {
                        val viewModel = remember { VerifyOTPViewModel() }
                        OtpVerificationScreen(
                            viewModel = viewModel,
                            onVerifyOTPSuccess = { currentScreen = "home" }
                        )
                    }

                    "home" -> Home()
                }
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