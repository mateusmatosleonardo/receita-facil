package com.br.digitalbank

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.br.digitalbank.presentation.navigation.RootHost
import com.br.digitalbank.presentation.navigation.screens.Screens
import com.br.digitalbank.ui.theme.DigitalBankTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()
        setContent {
            DigitalBankTheme {
                val navController: NavHostController = rememberNavController()

                RootHost(
                    startDestination = Screens.SignInScreen,
                    navController = navController
                )
            }
        }
    }
}