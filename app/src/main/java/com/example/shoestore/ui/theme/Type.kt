package com.example.shoestore.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.googlefonts.Font
import androidx.compose.ui.text.googlefonts.GoogleFont
import androidx.compose.ui.unit.sp
import com.example.shoestore.R

// Set of Material typography styles to start with
private val fontProvider = GoogleFont.Provider(
    providerAuthority = "com.google.android.gms.fonts",
    providerPackage = "com.google.android.gms" ,
    certificates = R.array.com_google_android_gms_fonts_certs
)
private val ralewayName = GoogleFont("Raleway")

val ralewayRegular = FontFamily(
    Font(
        googleFont = ralewayName,
        fontProvider = fontProvider,
        weight = FontWeight.Normal
    )
)

val ralewayMedium = FontFamily(
    Font(
        googleFont = ralewayName,
        fontProvider = fontProvider,
        weight = FontWeight.Medium
    )
)
val ralewaySemiBold = FontFamily(
    Font(
        googleFont = ralewayName,
        fontProvider = fontProvider,
        weight = FontWeight.SemiBold
    )
)
val ralewayMBold = FontFamily(
    Font(
        googleFont = ralewayName,
        fontProvider = fontProvider,
        weight = FontWeight.Bold
    )
)

object TypographyApplication {
    val headingRegular34 = TextStyle(
        fontFamily = ralewayRegular,
        fontWeight = FontWeight.Normal,
        fontSize = 34.sp,
        lineHeight = 40.sp
    )
    val headingRegular32 = TextStyle(
        fontFamily = ralewayRegular,
        fontWeight = FontWeight.Normal,
        fontSize = 32.sp,
        lineHeight = 38.sp
    )
    val headingBold30 = TextStyle(
        fontFamily = ralewayRegular,
        fontWeight = FontWeight.Bold,
        fontSize = 30.sp,
        lineHeight = 36.sp
    )
    val headingRegular26 = TextStyle(
        fontFamily = ralewayRegular,
        fontWeight = FontWeight.Normal,
        fontSize = 26.sp,
        lineHeight = 32.sp
    )
    val headingRegular20 = TextStyle(
        fontFamily = ralewayRegular,
        fontWeight = FontWeight.Normal,
        fontSize = 20.sp,
        lineHeight = 24.sp
    )
    val headingSemiBold16 = TextStyle(
        fontFamily = ralewayRegular,
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
        lineHeight = 20.sp
    )
    val subtitleRegular16 = TextStyle(
        fontFamily = ralewayRegular,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 20.sp
    )
    val bodyRegular24 = TextStyle(
        fontFamily = ralewayRegular,
        fontWeight = FontWeight.Normal,
        fontSize = 24.sp,
        lineHeight = 28.sp
    )
    val bodyRegular20 = TextStyle(
        fontFamily = ralewayRegular,
        fontWeight = FontWeight.Normal,
        fontSize = 20.sp,
        lineHeight = 24.sp
    )
    val bodySemiBold18 = TextStyle(
        fontFamily = ralewayRegular,
        fontWeight = FontWeight.SemiBold,
        fontSize = 18.sp,
        lineHeight = 24.sp
    )
    val bodyMedium16 = TextStyle(
        fontFamily = ralewayRegular,
        fontWeight = FontWeight.Medium,
        fontSize = 16.sp,
        lineHeight = 20.sp
    )
    val bodyRegular16 = TextStyle(
        fontFamily = ralewayRegular,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 20.sp
    )
    val bodyMedium14 = TextStyle(
        fontFamily = ralewayRegular,
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp,
        lineHeight = 18.sp
    )
    val bodyRegular14 = TextStyle(
        fontFamily = ralewayRegular,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 18.sp
    )
    val bodyRegular12 = TextStyle(
        fontFamily = ralewayRegular,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 16.sp
    )
}