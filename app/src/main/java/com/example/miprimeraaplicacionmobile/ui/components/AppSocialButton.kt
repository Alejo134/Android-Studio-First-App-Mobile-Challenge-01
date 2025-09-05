package com.example.miprimeraaplicacionmobile.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp

import androidx.compose.ui.res.painterResource
import com.example.miprimeraaplicacionmobile.R

@Composable
fun AppSocialButton(
    iconRes: Int,
    contentDescription: String?,
    onClick: () -> Unit = {}
) {
    Box(
        modifier = Modifier
            .width(60.dp)
            .height(44.dp)
            .background(
                color = Color(0xFFECECEC),
                shape = RoundedCornerShape(10.dp)
            )
            .padding(start = 20.dp, end = 20.dp, top = 10.dp, bottom = 10.dp)
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Icon(
            painter = painterResource(id = iconRes),
            contentDescription = contentDescription,
            tint = Color.Unspecified,
            modifier = Modifier.size(24.dp)
        )
    }
}
