package com.example.playlistmaker.core.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.playlistmaker.R

val ysDisplayFamily = FontFamily(
    Font(R.font.ys_display_regular, FontWeight.Normal),
    Font(R.font.ys_display_medium, FontWeight.Medium),
    Font(R.font.ys_display_bold, FontWeight.Bold)
)

val PlaylistMakerTypography = Typography(
    titleMedium = TextStyle(
        fontSize = 22.sp,
        fontWeight = FontWeight.Medium,
        fontFamily = ysDisplayFamily,
    ),
    titleSmall = TextStyle(
        fontSize = 12.sp,
        fontWeight = FontWeight.Normal,
        fontFamily = ysDisplayFamily,
    ),
    headlineLarge = TextStyle(
        fontSize = 19.sp,
        fontWeight = FontWeight.Medium,
        fontFamily = ysDisplayFamily,
    ),
    headlineMedium = TextStyle(
        fontSize = 14.sp,
        fontWeight = FontWeight.Medium,
        fontFamily = ysDisplayFamily,
    ),
    labelMedium = TextStyle(
        fontSize = 16.sp,
        fontWeight = FontWeight.Normal,
        fontFamily = ysDisplayFamily
    ),
    labelSmall = TextStyle(
        fontSize = 11.sp,
        fontWeight = FontWeight.Normal,
        fontFamily = ysDisplayFamily
    ),
    displayMedium = TextStyle(
        fontSize = 19.sp,
        fontWeight = FontWeight.Medium,
        fontFamily = ysDisplayFamily,
    )
)