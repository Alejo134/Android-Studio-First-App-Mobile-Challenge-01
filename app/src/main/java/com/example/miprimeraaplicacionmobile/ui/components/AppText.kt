package com.example.miprimeraaplicacionmobile.ui.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import com.example.miprimeraaplicacionmobile.R

val Poppins = FontFamily(
    Font(R.font.poppins, FontWeight.Normal),
    Font(R.font.poppins_bold, FontWeight.Bold)
)


enum class AppTextVariant { Title, Body }

@Composable
fun AppText(
    text: String,
    variant: AppTextVariant,
    modifier: Modifier = Modifier,
    textAlign: TextAlign = TextAlign.Start,
    color: Color = when (variant) {
        AppTextVariant.Title -> Color(0xFF1F41BB)
        AppTextVariant.Body  -> Color(0xFF000000)
    }
) {
    val style: TextStyle = when (variant) {
        AppTextVariant.Title -> TextStyle(
            fontFamily = Poppins,
            fontWeight = FontWeight.Bold,
            fontSize = 35.sp
        )
        AppTextVariant.Body -> TextStyle(
            fontFamily = Poppins,
            fontWeight = FontWeight.Normal,
            fontSize = 14.sp
        )
    }

    Text(
        text = text,
        modifier = modifier,
        style = style,
        textAlign = textAlign,
        color = color
    )
}