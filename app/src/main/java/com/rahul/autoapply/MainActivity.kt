package com.rahul.autoapply

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.rahul.autoapply.ui.theme.AutoApplyTheme
import com.rahul.dashboard.presentation.DashboardScreen
import com.rahul.model.Screen
import com.rahul.profile.ProfileViewModel
import com.rahul.profile.presentation.ProfileScreen
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AutoApplyTheme {
                val navController = rememberNavController()
                val profileViewModel: ProfileViewModel = hiltViewModel()
                val profile by profileViewModel.profileState.collectAsState(initial = null)

                // 1. App Startup Logic: If profile exists, jump to Dashboard immediately
                LaunchedEffect(profile) {
                    if (profile != null && navController.currentDestination?.route == Screen.Profile.route) {
                        navController.navigate(Screen.Dashboard.route) {
                            popUpTo(Screen.Profile.route) { inclusive = true }
                        }
                    }
                }

                Scaffold(modifier = Modifier.fillMaxSize()) { _ ->
                    NavHost(
                        navController = navController,
                        startDestination = Screen.Profile.route, // Use type-safe route
                        modifier = Modifier.fillMaxSize()
                    ) {
                        // 2. Profile Screen (Handles both Onboarding and Editing)
                        composable(Screen.Profile.route) {
                            ProfileScreen(
                                onSaveSuccess = {
                                    Toast.makeText(
                                        this@MainActivity,
                                        "Profile Saved!",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                    navController.navigate(Screen.Dashboard.route) {
                                        popUpTo(Screen.Profile.route) { inclusive = true }
                                    }
                                },
                                onCancel = {
                                    navController.popBackStack()
                                }
                            )
                        }

                        // 3. Dashboard Screen
                        composable(Screen.Dashboard.route) {
                            DashboardScreen(onNavigateToProfile = {
                                navController.navigate(Screen.Profile.route)
                            })
                        }
                    }
                }
            }
        }
    }
}