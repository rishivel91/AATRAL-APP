package com.example.sabari

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.sabari.ui.theme.SwiftDeliverTheme
import com.example.sabari.ui.login.LoginScreen
import com.example.sabari.ui.checkin.CheckInScreen
import com.example.sabari.ui.dashboard.DashboardScreen
import com.example.sabari.ui.route.RouteScreen
import com.example.sabari.ui.route.StopDetailsScreen
import com.example.sabari.ui.delivery.SignatureScreen
import com.example.sabari.ui.delivery.PhotoScreen
import com.example.sabari.ui.delivery.ExceptionScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SwiftDeliverTheme {
                val navController = rememberNavController()
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    NavHost(navController = navController, startDestination = "login") {
                        composable("login") {
                            LoginScreen(onLoginSuccess = {
                                navController.navigate("checkin")
                            })
                        }
                        composable("checkin") {
                            CheckInScreen(onCheckInSuccess = {
                                navController.navigate("dashboard")
                            })
                        }
                        composable("dashboard") {
                            DashboardScreen()
                            // In a real app, clicking "Route" in BottomNav would navigate
                            // For now, I'll add a way to get to the route screen or mock it
                        }
                        composable("route") {
                            RouteScreen(onStopSelected = { id ->
                                navController.navigate("stopDetails/$id")
                            })
                        }
                        composable(
                            "stopDetails/{stopId}",
                            arguments = listOf(navArgument("stopId") { type = NavType.StringType })
                        ) { backStackEntry ->
                            val stopId = backStackEntry.arguments?.getString("stopId") ?: ""
                            StopDetailsScreen(
                                stopId = stopId,
                                onArrive = { navController.navigate("signature") },
                                onBack = { navController.popBackStack() }
                            )
                        }
                        composable("signature") {
                            SignatureScreen(onSignatureCaptured = {
                                navController.navigate("photo")
                            })
                        }
                        composable("photo") {
                            PhotoScreen(onPhotoCaptured = {
                                navController.navigate("dashboard") {
                                    popUpTo("dashboard") { inclusive = true }
                                }
                            })
                        }
                        composable("exception") {
                            ExceptionScreen(onSubmit = {
                                navController.navigate("dashboard")
                            })
                        }
                    }
                }
            }
        }
    }
}
