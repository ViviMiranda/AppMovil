package com.viviana.testpersonalidad

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.lifecycle.viewmodel.compose.viewModel
import com.viviana.testpersonalidad.View.ResultsScreen
import com.viviana.testpersonalidad.View.TestScreen
import com.viviana.testpersonalidad.View.WelcomeScreen
import com.viviana.testpersonalidad.ViewModel.PersonalityViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    val viewModel: PersonalityViewModel = viewModel()

                    NavHost(
                        navController = navController,
                        startDestination = "welcome"
                    ) {
                        composable("welcome") {
                            WelcomeScreen (
                                onStartTest = { navController.navigate("test") }
                            )
                        }
                        composable("test") {
                            TestScreen (
                                viewModel = viewModel,
                                onTestComplete = { navController.navigate("results") }
                            )
                        }
                        composable("results") {
                            ResultsScreen (
                                viewModel = viewModel,
                                onRestartTest = {
                                    viewModel.resetTest()
                                    navController.popBackStack("welcome", false)
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}