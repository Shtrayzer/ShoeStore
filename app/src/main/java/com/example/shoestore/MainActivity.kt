package com.example.shoestore

import AppPreferences
import NavigationItem
import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.content.ContextCompat
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.lifecycleScope
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.myapplication.ui.viewModel.VerifyOTPViewModel
import com.example.shoestore.ui.components.CustomAlertDialog
import com.example.shoestore.ui.screens.CartScreen
import com.example.shoestore.ui.screens.FavoritesScreen
import com.example.shoestore.ui.screens.Home
import com.example.shoestore.ui.screens.NotificationScreen
import com.example.shoestore.ui.screens.OtpVerificationScreen
import com.example.shoestore.ui.screens.ProfileScreen
import com.example.shoestore.ui.screens.SignInScreen
import com.example.shoestore.ui.screens.SignUpScreen
import com.example.shoestore.ui.screens.StartJourney
import com.example.shoestore.ui.screens.WelcomeScreen
import com.example.shoestore.ui.screens.YouHavePower
import com.example.shoestore.ui.theme.ShoeStoreTheme
import com.example.shoestore.ui.viewmodel.ProfileViewModel
import com.example.shoestore.ui.viewmodel.SignInViewModel
import com.example.shoestore.ui.viewmodel.SignUpViewModel
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    private val profileViewModel: ProfileViewModel by viewModels()

    private val cameraLauncher = registerForActivityResult(
    ActivityResultContracts.TakePicturePreview()
    ) { bitmap ->
        if (bitmap != null) {
            profileViewModel.saveProfileImage(bitmap)
        }
    }
   private var showCameraDialog by mutableStateOf(false)

    private fun showCameraPermissionRationale() {
        showCameraDialog = true
    }

    fun checkCameraPermissionAndLaunch() {
        if (ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.CAMERA
            ) == PackageManager.PERMISSION_GRANTED
        ) {
            cameraLauncher.launch(null)
        } else {
            if (shouldShowRequestPermissionRationale(Manifest.permission.CAMERA)) {
                showCameraPermissionRationale()
            } else {
                Toast.makeText(
                    this,
                    "Включите камеру в настройках приложения",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }

    fun handleCameraPermissionDenied() {
        if (shouldShowRequestPermissionRationale(Manifest.permission.CAMERA)) {
            showCameraPermissionRationale()
        } else {
            Toast.makeText(
                this,
                "Включите камеру в настройках приложения",
                Toast.LENGTH_LONG
            ).show()
        }
    }

    private val cameraPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            cameraLauncher.launch(null)
        } else {
            handleCameraPermissionDenied()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        val context = this
        installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val appPrefs = AppPreferences(this)

        setContent {
            ShoeStoreTheme {
                val navController = rememberNavController()

                androidx.activity.compose.BackHandler {
                    if (!navController.popBackStack()) {
                        finish()
                    }
                }

                NavHost(
                    navController = navController,
                    startDestination = /*if (appPrefs.isFirstLaunch()) "welcome" else "signUp"*/ "home"
                ) {
                    composable("signUp") {
                        val viewModel = remember { SignUpViewModel() }
                        SignUpScreen(
                            viewModel = viewModel,
                            onSignUpSuccess = { navController.navigate("otpVerify") },
                            toSignInScreen = { navController.navigate("signIn") },
                            onBack = { navController.popBackStack() }
                        )
                    }

                    composable("signIn") {
                        val viewModel = remember { SignInViewModel() }
                        SignInScreen(
                            viewModel = viewModel,
                            onSignInSuccess = { navController.navigate("home") },
                            toSignUpScreen = { navController.navigate("signUp") },
                            onBack = { navController.popBackStack() }
                        )
                    }

                    composable("otpVerify") {
                        val viewModel = remember { VerifyOTPViewModel() }
                        OtpVerificationScreen(
                            viewModel = viewModel,
                            onVerifyOTPSuccess = { navController.navigate("home") },
                            onBack = { navController.popBackStack() }
                        )
                    }

                    composable("welcome") {
                        appPrefs.markAsLaunched()
                        WelcomeScreen(
                            onNext = { navController.navigate("startJourney") }
                        )
                    }

                    composable("startJourney") {
                        StartJourney(
                            onNext = { navController.navigate("havePower") }
                        )
                    }

                    composable("havePower") {
                        YouHavePower(
                            onNext = { navController.navigate("signUp") }
                        )
                    }

                    composable("home") {
                        Home(
                            onProfile = { navController.navigate("profile") },
                            onFavorite = { navController.navigate("favorites") },
                            onNotification = { navController.navigate("notifications") },
                            onCart = { navController.navigate("cart") }
                        )
                    }

                    composable("favorites") {
                        FavoritesScreen(
                            onProfile = { navController.navigate("profile") },
                            onHome = { navController.navigate("home") },
                            onNotification = { navController.navigate("notifications") },
                            onCart = { navController.navigate("cart") }
                        )
                    }

                    composable("notifications") {
                        NotificationScreen(
                            onProfile = { navController.navigate("profile") },
                            onHome = { navController.navigate("home") },
                            onFavorite = { navController.navigate("favorites") },
                            onCart = { navController.navigate("cart") }
                        )
                    }

                    composable("profile") {
                        ProfileScreen(
                            onHome = { navController.navigate("home") },
                            onFavorite = { navController.navigate("favorites") },
                            onNotification = { navController.navigate("notifications") },
                            onCart = { navController.navigate("cart") },
                            onOpenCamera = { profileViewModel.onOpenCamera() },
                            viewModel = profileViewModel
                        )
                    }
                    composable("cart") {
                        CartScreen(
                            onHome = { navController.navigate("home") },
                            onFavorite = { navController.navigate("favorites") },
                            onNotification = { navController.navigate("notifications") },
                            onProfile = { navController.navigate("profile") }
                        )
                    }
                }
            }
                CustomAlertDialog(
                    show = showCameraDialog,
                    onDismiss = { showCameraDialog = false },
                    onAccept = {
                        showCameraDialog = false
                        cameraPermissionLauncher.launch(Manifest.permission.CAMERA)
                    },
                    acceptText = "Разрешить",
                    title = "Требуется доступ к камере",
                    text = "Для смены фото профиля нужно разрешение на камеру."
                )
            }

            lifecycleScope.launch {
                profileViewModel.uiEvent.collect { event ->
                    when (event) {
                        ProfileViewModel.UiEvent.OpenCamera -> {
                            if (ContextCompat.checkSelfPermission(
                                    context,
                                    Manifest.permission.CAMERA
                                ) == PackageManager.PERMISSION_GRANTED
                            ) {
                                cameraLauncher.launch(null)
                            } else {
                                cameraPermissionLauncher.launch(Manifest.permission.CAMERA)
                            }
                        }
                    }
                }
            }

        }
    }