package com.example.miprimeraaplicacionmobile.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import com.example.miprimeraaplicacionmobile.R
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.miprimeraaplicacionmobile.ui.components.AppButton
import com.example.miprimeraaplicacionmobile.ui.components.AppOutlinedButton
import com.example.miprimeraaplicacionmobile.ui.components.AppSocialButton
import com.example.miprimeraaplicacionmobile.ui.components.AppText
import com.example.miprimeraaplicacionmobile.ui.components.AppTextField
import com.example.miprimeraaplicacionmobile.ui.components.AppTextVariant



@Composable
fun LoginScreen(
    onLoginClick: () -> Unit = {},
    onRegisterClick: () -> Unit = {}
) {
    Column (
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){

        AppText(
            text = "Login here",
            variant = AppTextVariant.Title,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(15.dp))


        AppText(
            text = "Welcome back you've been missed!",
            variant = AppTextVariant.Body,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(140.dp))

        AppTextField(
            placeholder = "Email",
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

        AppTextField(
            placeholder = "Password",
            modifier = Modifier.fillMaxWidth(),
            isPassword = true
        )
        Spacer(modifier = Modifier.height(40.dp))

        AppText(
            text = "Forgot your password?",
            variant = AppTextVariant.Body,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.End,
            color = Color(0xFF1F41BB)
        )

        Spacer(modifier = Modifier.height(40.dp))

        AppButton(
                text="Sign in",
                onClick = {},
                modifier = Modifier
                    .width(357.dp)
                    .height(60.dp)
        )

            Spacer(modifier = Modifier.height(20.dp))

        AppOutlinedButton(
            text = "Create new account",
            onClick = onRegisterClick,
            modifier = Modifier
                .width(357.dp)
                .height(60.dp)
        )

        Spacer(modifier = Modifier.height(60.dp))

        AppText(
            text = "Or continue with",
            variant = AppTextVariant.Body,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center,
            color = Color(0xFF1F41BB)
        )
        Spacer(modifier = Modifier.height(20.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AppSocialButton(R.drawable.googleicon, "Google")
            AppSocialButton(R.drawable.facebookicon, "Facebook")
            AppSocialButton(R.drawable.appleicon, "Apple")
        }




        }
    }
