package com.example.miprimeraaplicacionmobile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.miprimeraaplicacionmobile.ui.screens.LoginScreen
import com.example.miprimeraaplicacionmobile.ui.screens.RegisterScreen
import com.example.miprimeraaplicacionmobile.ui.screens.WelcomeScreen
import com.example.miprimeraaplicacionmobile.ui.theme.MiPrimeraAplicacionMobileTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MiPrimeraAplicacionMobileTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    val navController = rememberNavController()

                    NavHost(
                        navController = navController,
                        startDestination = "welcome",
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable("welcome") {
                            WelcomeScreen(
                                onLoginClick = { navController.navigate("login") },
                                onRegisterClick = { navController.navigate("register") }
                            )
                        }
                        composable("login") {
                            LoginScreen(
                                onLoginClick = { },
                                onRegisterClick = { navController.navigate("register"){
                                    popUpTo("welcome") { inclusive = false }
                                    launchSingleTop = true
                                } }
                            )
                        }
                        composable("register") {
                            RegisterScreen(
                                onRegisterClick = {},
                                onLoginClick = { navController.navigate("login") {
                                    popUpTo("welcome") { inclusive = false }
                                    launchSingleTop = true
                                } }

                            )
                        }
                    }
                }
            }
        }
    }
}

