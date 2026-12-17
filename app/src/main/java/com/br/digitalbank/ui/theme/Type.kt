package com.br.digitalbank.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp

object AppFontSize {
    val Size32 = 32.sp
    val Size26 = 26.sp
    val Size22 = 22.sp
    val Size18 = 18.sp
    val Size16 = 16.sp
    val Size14 = 14.sp
    val Size12 = 12.sp
}

private fun poppins(
    weight: FontWeight,
    fontSize: TextUnit,
    lineHeight: TextUnit,
) = TextStyle(
    fontFamily = PoppinsFontFamily,
    fontWeight = weight,
    fontSize = fontSize,
    lineHeight = lineHeight,
)

val Typography = Typography(
    displayLarge = poppins(FontWeight.Bold, AppFontSize.Size32, 40.sp),
    headlineLarge = poppins(FontWeight.Bold, AppFontSize.Size26, 32.sp),
    titleLarge = poppins(FontWeight.SemiBold, AppFontSize.Size22, 28.sp),
    titleMedium = poppins(FontWeight.SemiBold, AppFontSize.Size18, 24.sp),
    bodyLarge = poppins(FontWeight.Normal, AppFontSize.Size16, 24.sp),
    bodyMedium = poppins(FontWeight.Normal, AppFontSize.Size14, 20.sp),
    bodySmall = poppins(FontWeight.Normal, AppFontSize.Size12, 16.sp),
    labelLarge = poppins(FontWeight.Medium, AppFontSize.Size14, 20.sp),
    labelMedium = poppins(FontWeight.Medium, AppFontSize.Size12, 16.sp),
)