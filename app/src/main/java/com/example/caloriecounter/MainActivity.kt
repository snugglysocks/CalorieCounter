package com.example.caloriecounter

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.*
import com.example.caloriecounter.ui.*

sealed class Screen(val route: String, val label: String, val icon: ImageVector) {
    object Main : Screen("main", "Today", Icons.Default.Home)
    object History : Screen("history", "History", Icons.Default.DateRange)
    object Weight : Screen("weight", "Weight", Icons.Default.Star)
    object Profile : Screen("profile", "Profile", Icons.Default.Person)
}

class MainActivity : ComponentActivity() {
    private val viewModel: CalorieViewModel by viewModels {
        CalorieViewModelFactory((application as CalorieApp).repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val navController = rememberNavController()
            val items = listOf(Screen.Main, Screen.History, Screen.Weight, Screen.Profile)

            Scaffold(
                bottomBar = {
                    NavigationBar {
                        val navBackStackEntry by navController.currentBackStackEntryAsState()
                        val currentDestination = navBackStackEntry?.destination
                        items.forEach { screen ->
                            NavigationBarItem(
                                icon = { Icon(screen.icon, contentDescription = null) },
                                label = { Text(screen.label) },
                                selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true,
                                onClick = {
                                    navController.navigate(screen.route) {
                                        popUpTo(navController.graph.findStartDestination().id) {
                                            saveState = true
                                        }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                }
                            )
                        }
                    }
                }
            ) { innerPadding ->
                NavHost(navController, startDestination = Screen.Main.route, Modifier.padding(innerPadding)) {
                    composable(Screen.Main.route) { MainScreen(viewModel) }
                    composable(Screen.History.route) { HistoryScreen(viewModel) }
                    composable(Screen.Weight.route) { WeightGraphScreen(viewModel) }
                    composable(Screen.Profile.route) { ProfileScreen(viewModel) }
                }
            }
        }
    }
}
