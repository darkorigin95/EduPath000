package com.edupath.app.core.navigation

import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import com.edupath.app.R

private data class BottomNavItem(
    val route: AppRoute,
    @StringRes val labelRes: Int,
    val icon: ImageVector,
)

@Composable
fun BottomNavigationBar(
    currentRoute: String?,
    onNavigate: (String) -> Unit,
) {
    val items = listOf(
        BottomNavItem(
            route = AppRoute.Home,
            labelRes = R.string.nav_home,
            icon = Icons.Default.Home,
        ),
        BottomNavItem(
            route = AppRoute.Courses,
            labelRes = R.string.nav_courses,
            icon = Icons.AutoMirrored.Filled.List,
        ),
        BottomNavItem(
            route = AppRoute.Progress,
            labelRes = R.string.nav_progress,
            icon = Icons.Default.CheckCircle,
        ),
        BottomNavItem(
            route = AppRoute.Settings,
            labelRes = R.string.nav_settings,
            icon = Icons.Default.Settings,
        ),
    )

    NavigationBar {
        items.forEach { item ->
            val label = stringResource(item.labelRes)
            NavigationBarItem(
                selected = currentRoute == item.route.route,
                onClick = { onNavigate(item.route.route) },
                icon = {
                    Icon(
                        imageVector = item.icon,
                        contentDescription = label,
                    )
                },
                label = { Text(text = label) },
            )
        }
    }
}
