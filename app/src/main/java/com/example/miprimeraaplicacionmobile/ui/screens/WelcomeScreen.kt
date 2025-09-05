package com.example.miprimeraaplicacionmobile.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.miprimeraaplicacionmobile.R
import com.example.miprimeraaplicacionmobile.ui.components.AppButton
import com.example.miprimeraaplicacionmobile.ui.components.AppOutlinedButton
import com.example.miprimeraaplicacionmobile.ui.components.AppText
import com.example.miprimeraaplicacionmobile.ui.components.AppTextVariant

val Poppins = FontFamily(
    Font(R.font.poppins, FontWeight.Normal),
    Font(R.font.poppins_bold, FontWeight.Bold)
)

@Composable
fun WelcomeScreen(
    onLoginClick: () -> Unit,
    onRegisterClick: () -> Unit
) {
    Column (
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){
        Image(
            painter = painterResource(id = R.drawable.welcome_image),
            contentDescription = "Welcome Image",
            modifier = Modifier.fillMaxWidth().height(350.dp)
        )
        Spacer(modifier = Modifier.height(24.dp))

        AppText(
            text = "Discover Your Dream Job here",
            variant = AppTextVariant.Title,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(32.dp))


        AppText(
            text = "Explore all the existing job roles based on your interest and study major",
            variant = AppTextVariant.Body,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(20.dp))
        Row (modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly) {

            AppButton(
                text="Login",
                onClick = onLoginClick,
                modifier = Modifier.width(180.dp).height(60.dp)
            )

            Spacer(modifier = Modifier.width(20.dp))

            AppOutlinedButton(
                text = "Register",
                onClick = onRegisterClick,
                modifier = Modifier.width(213.dp).height(60.dp)
            )



        }
    }

}