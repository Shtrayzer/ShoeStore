package com.example.shoestore.ui.theme


import androidx.compose.material3.MaterialTheme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.googlefonts.Font
import androidx.compose.ui.text.googlefonts.GoogleFont
import androidx.compose.ui.unit.sp
import com.example.shoestore.R
import okhttp3.internal.notify




@Composable
fun ShoeStoreTheme(
    content: @Composable () -> Unit
) {
    val customColors = CustomColors

    MaterialTheme(
    ) {
        ProvideCustomColors(customColors = customColors) {
            content()
        }
    }
}
