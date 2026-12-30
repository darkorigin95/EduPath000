package com.edupath.app.core.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.edupath.app.feature.courses.CoursesScreen
import com.edupath.app.feature.home.HomeScreen
import com.edupath.app.feature.lessons.LessonsScreen
import com.edupath.app.feature.progress.ProgressScreen
import com.edupath.app.feature.settings.SettingsScreen

@Composable
fun AppNavHost() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    val navigateTo: (String) -> Unit = { route ->
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    Scaffold(
        bottomBar = {
            BottomNavigationBar(
                currentRoute = currentRoute,
                onNavigate = navigateTo,
            )
        },
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = AppRoute.Home.route,
            modifier = Modifier.padding(innerPadding),
        ) {
            composable(AppRoute.Home.route) {
                HomeScreen(
                    onOpenCourses = { navigateTo(AppRoute.Courses.route) },
                    onOpenProgress = { navigateTo(AppRoute.Progress.route) },
                )
            }
            composable(AppRoute.Courses.route) { CoursesScreen() }
            composable(AppRoute.Lessons.route) { LessonsScreen() }
            composable(AppRoute.Progress.route) { ProgressScreen() }
            composable(AppRoute.Settings.route) { SettingsScreen() }
        }
    }
}
