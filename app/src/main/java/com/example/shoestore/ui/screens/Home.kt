package com.example.shoestore.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.shoestore.R
import com.example.shoestore.ui.components.CustomCheckbox
import com.example.shoestore.ui.components.CustomTextSearchField
import com.example.shoestore.ui.theme.CustomColors
import com.example.shoestore.ui.theme.TypographyApplication

@Composable
fun Home(modifier: Modifier = Modifier) {
    var search by remember { mutableStateOf(value = "") }
    Column(modifier = Modifier.fillMaxSize().padding(10.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Image(
                painter = painterResource(R.drawable.clock_1),
                contentDescription = null,
                modifier = Modifier.size(25.dp),
                alpha = 1f
            )
            Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
                Text(text = stringResource(R.string.explore), style = TypographyApplication.headingRegular32)
            }
            Box(
                modifier = modifier
                    .size(36.dp)
                    .background(
                        color = CustomColors.block,
                        shape = CircleShape
                    )
                    .clickable {},
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(R.drawable.bag),
                    contentDescription = null,
                    modifier = Modifier.size(24.dp),
                    alpha = 1f
                )
            }
        }
        Spacer(modifier = Modifier.height(21.dp))
        Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Spacer(modifier = Modifier.weight(1f))
            CustomTextSearchField(value = search, onValueChange = {search = it}, placeholderText = stringResource(R.string.looking_for_shoes))
            Spacer(modifier = Modifier.weight(1f))
            Box(
                modifier = modifier
                    .size(45.dp)
                    .background(
                        color = CustomColors.accent,
                        shape = CircleShape
                    )
                    .clickable {},
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(R.drawable.sliders),
                    contentDescription = null,
                    modifier = Modifier.size(24.dp),
                    alpha = 1f,
                )
            }
            Spacer(modifier = Modifier.weight(1f))
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun HomePreview() {
    Home()
}