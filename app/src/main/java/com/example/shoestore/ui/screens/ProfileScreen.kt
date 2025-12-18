package com.example.shoestore.ui.screens

import HomeWithBottomNavigation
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.shoestore.R
import com.example.shoestore.ui.components.CustomTextField
import com.example.shoestore.ui.theme.CustomColors
import com.example.shoestore.ui.theme.TypographyApplication

@Composable
fun ProfileScreen(modifier: Modifier = Modifier,  onProfile: () -> Unit = {}, onHome: () -> Unit = {}, onFavorite: () -> Unit = {}, onNotification: () -> Unit = {}) {
    var name by remember { mutableStateOf(value = "") }
    var surname by remember { mutableStateOf(value = "") }
    var phoneNumber by remember { mutableStateOf(value = "") }
    var address by remember { mutableStateOf(value = "") }
    Column(
        modifier = Modifier.fillMaxSize().padding(10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(25.dp))
        Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Spacer(modifier = Modifier.width(20.dp))
            Image(
                painter = painterResource(R.drawable.clock_1),
                contentDescription = null,
                modifier = Modifier.size(25.dp),
                alpha = 1f
            )
            Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
                Text(
                    text = stringResource(R.string.profile),
                    style = TypographyApplication.headingSemiBold16
                )
            }
            Box(
                modifier = modifier
                    .size(36.dp)
                    .background(
                        color = CustomColors.accent,
                        shape = CircleShape
                    )
                    .clickable {},
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(R.drawable.edit),
                    contentDescription = null,
                    tint = CustomColors.block,
                    modifier = Modifier.size(24.dp)
                )
            }
            Spacer(modifier = Modifier.width(20.dp))
        }
        Spacer(modifier = Modifier.weight(0.15f))
        Box(
            modifier = modifier
                .size(96.dp)
                .background(
                    color = CustomColors.subTextLight,
                    shape = CircleShape
                )
                .clickable {},
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(R.drawable.photo_camera),
                contentDescription = null,
                tint = CustomColors.hint,
                modifier = Modifier.size(48.dp)
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = "Emmanuel Oyiboke", style = TypographyApplication.bodyRegular20)
        Spacer(modifier = Modifier.height(35.dp))
        Box(modifier = Modifier.fillMaxWidth().height(65.dp)) {
            Image(
                painter = painterResource(R.drawable.loyal_card_code),
                contentDescription = null,
                modifier = Modifier.fillMaxSize()
            )
        }
        Spacer(modifier = Modifier.weight(1f))
        Column(modifier = Modifier.padding(horizontal = 20.dp)) {
            Text(text = stringResource(R.string.your_name), fontSize = 16.sp, style = TypographyApplication.bodyMedium16)
            CustomTextField(modifier = Modifier.fillMaxWidth(), value = name, onValueChange = {name = it}, placeholderText = "Emmanuel")
        }
        Spacer(modifier = Modifier.height(17.dp))
        Column(modifier = Modifier.padding(horizontal = 20.dp)) {
            Text(text = stringResource(R.string.last_name), fontSize = 16.sp, style = TypographyApplication.bodyMedium16)
            CustomTextField(modifier = Modifier.fillMaxWidth(), value = surname, onValueChange = {surname = it}, placeholderText = "Oyiboke")
        }
        Spacer(modifier = Modifier.height(17.dp))
        Column(modifier = Modifier.padding(horizontal = 20.dp)) {
            Text(text = stringResource(R.string.address), fontSize = 16.sp, style = TypographyApplication.bodyMedium16)
            CustomTextField(modifier = Modifier.fillMaxWidth(), value = address, onValueChange = {address = it}, placeholderText = "Nigeria")
        }
        Spacer(modifier = Modifier.height(17.dp))
        Column(modifier = Modifier.padding(horizontal = 20.dp)) {
            Text(text = stringResource(R.string.phone_number), fontSize = 16.sp, style = TypographyApplication.bodyMedium16)
            CustomTextField(modifier = Modifier.fillMaxWidth(), value = phoneNumber, onValueChange = {phoneNumber = it}, placeholderText = "+234 811-732-5298")
        }
        Spacer(modifier = Modifier.height(17.dp))
        Spacer(modifier = Modifier.weight(1f))
        HomeWithBottomNavigation(3, onHome = onHome, onFavorite = onFavorite, onNotification = onNotification)
    }
}

@Preview(showBackground = true)
@Composable
private fun ProfileScreenPreview() {
    ProfileScreen()
}