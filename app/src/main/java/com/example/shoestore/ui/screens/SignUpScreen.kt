package com.example.shoestore.ui.screens

import android.annotation.SuppressLint
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.shoestore.R
import com.example.shoestore.data.model.SignUpRequest
import com.example.shoestore.ui.components.AccentButton
import com.example.shoestore.ui.components.CustomAlertDialog
import com.example.shoestore.ui.components.CustomCheckbox
import com.example.shoestore.ui.components.CustomTextField
import com.example.shoestore.ui.theme.CustomColors
import com.example.shoestore.ui.theme.TypographyApplication
import com.example.shoestore.ui.viewmodel.SignUpViewModel

@Composable
fun SignUpScreen(modifier: Modifier = Modifier, viewModel: SignUpViewModel, onSignUpSuccess: () -> Unit, toSignInScreen: () -> Unit, onBack: () -> Unit) {
    var userName by remember { mutableStateOf(value = "") }
    var email by remember { mutableStateOf(value = "") }
    var password by remember { mutableStateOf(value = "") }
    var checkBoxClicked by remember { mutableStateOf(value = false) }
    var isShowPassword by remember { mutableStateOf(value = false) }
    val isSignUpSuccessful by viewModel.isSignUpSuccessful
    val isLoading by viewModel.isLoading
    val context = LocalContext.current

    LaunchedEffect(isSignUpSuccessful) {
        if (isSignUpSuccessful) {
            onSignUpSuccess()
            viewModel.resetSignUpState()
        }
    }
    Column(modifier = Modifier
        .fillMaxSize()
        .background(Color.White)
        .padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Spacer(modifier = Modifier.height(24.dp))
        Box(modifier = Modifier.fillMaxWidth()) {
            Box(
                modifier = modifier
                    .size(40.dp)
                    .background(
                        color = CustomColors.background,
                        shape = RoundedCornerShape(50)
                    )
                    .clickable { onBack() },
                    contentAlignment = Alignment.Center

            ) {
                Image(
                    painter = painterResource(R.drawable.back),
                    contentDescription = null,
                    modifier = Modifier.size(20.dp),
                    alpha = 1f
                )
            }
        }
        Spacer(modifier = Modifier.weight(0.5f))
        Text(text = stringResource(R.string.register_account), fontSize = 32.sp, style = TypographyApplication.headingRegular32)
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = stringResource(R.string.fill_details), fontSize = 16.sp, color = CustomColors.hint, style = TypographyApplication.bodyRegular16)
        Spacer(modifier = Modifier.weight(0.25f))
        Column {
            Text(text = stringResource(R.string.your_name), fontSize = 16.sp, style = TypographyApplication.bodyMedium16)
            CustomTextField(modifier = Modifier.fillMaxWidth(), value = userName, onValueChange = {userName = it}, placeholderText = "xxxxxxxx")
        }
        Spacer(modifier = Modifier.height(12.dp))
        Column {
            Text(text = stringResource(R.string.email), fontSize = 16.sp, style = TypographyApplication.bodyMedium16)
            CustomTextField(modifier = Modifier.fillMaxWidth(), value = email, onValueChange = {email = it}, placeholderText = "xyz@gmail.com")
        }
        Spacer(modifier = Modifier.height(12.dp))
        Column {
            Text(text = stringResource(R.string.password), fontSize = 16.sp, style = TypographyApplication.bodyMedium16)
            TextField(
                modifier = Modifier.fillMaxWidth(),
                value = password,
                onValueChange = {password = it},
                shape = RoundedCornerShape(14.dp),
                colors = TextFieldDefaults.colors(
                    unfocusedContainerColor = CustomColors.background,
                    focusedContainerColor = CustomColors.background,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                ),
                visualTransformation = if(isShowPassword) VisualTransformation.None else PasswordVisualTransformation(),
                placeholder = { Text(text = "••••••••", color = CustomColors.hint) },
                trailingIcon = {
                    Icon(
                        painter = if(isShowPassword) painterResource(R.drawable.eye_open) else painterResource(R.drawable.eye_close),
                        contentDescription = "An eye",
                        modifier = Modifier.clickable {
                            isShowPassword = !isShowPassword
                        })
                }
            )
        }
        Spacer(modifier = Modifier.height(12.dp))
        Box(contentAlignment = Alignment.CenterStart, modifier = Modifier.fillMaxWidth()) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                CustomCheckbox(checked = checkBoxClicked, onCheckedChange = { checkBoxClicked = it }, modifier = Modifier.size(24.dp))
                Spacer(modifier = Modifier.width(5.dp))
                Text(text = stringResource(R.string.agree_processing_personal), style = TypographyApplication.bodyRegular16)
            }
        }
        Spacer(modifier = Modifier.height(24.dp))
        AccentButton(modifier = Modifier
            .fillMaxWidth()
            .height(50.dp), text = stringResource(R.string.sign_up), onClick = {
            if(userName.isNotBlank() &&
                isValidEmail(email) &&
                password.length >= 6 &&
                checkBoxClicked) {
                viewModel.signUp(SignUpRequest(email, password), context)
            } else {
                viewModel.showError("Необходимо заполнить все поля валидными данными и подтвердить согласие на обработку данных")
            }
        }, enabled = checkBoxClicked)
        Spacer(modifier = Modifier.weight(1f))
        Text(text = stringResource(R.string.have_account), modifier = Modifier
            .clickable {
                toSignInScreen()
            }, style = TypographyApplication.bodyRegular16)
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = if (isLoading) "Загрузка..." else "", color = CustomColors.hint)
        Spacer(modifier = Modifier.height(45.dp))
    }
    CustomAlertDialog(
        show = viewModel.showDialog.value,
        onDismiss = { viewModel.hideDialog() },
        text = viewModel.dialogText.value,
        title = viewModel.dialogTitle.value
    )
}

fun isValidEmail(email: String): Boolean {
    return android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
}

@SuppressLint("ViewModelConstructorInComposable")
@Preview
@Composable
private fun SignUpScreenPreview() {
    SignUpScreen(viewModel = SignUpViewModel(), onSignUpSuccess = {}, toSignInScreen = {}, onBack = {})
}