package com.app.flohealthy.components

import androidx.compose.foundation.layout.height
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.app.flohealthy.navigation.Screen
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.app.flohealthy.ui.theme.*


@Composable
fun BottomNavigationBar(navHostController: NavHostController) {
    val navBackStackEntry by navHostController.currentBackStackEntryAsState()

    val currentRoute = navBackStackEntry?.destination?.route


    NavigationBar(
        modifier = Modifier.height(72.dp),
        containerColor = SecondaryPink,
        contentColor = Color.White
    ) {
        NavigationBarItem(
            icon = {
                Icon(
                    Icons.Default.Home,
                    contentDescription = "Home",
                )
            },
            label = {
                Text(
                    "Home",
                    fontSize = 10.sp
                )
            },
            selected = currentRoute == Screen.Home.route,
            onClick = {
                navHostController.navigate(Screen.Home.route) {
                    popUpTo(navHostController.graph.startDestinationId) {
                        saveState = true
                    }
                    launchSingleTop = true
                    restoreState = true
                }
            },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = LightPink,
                unselectedIconColor = LightPink.copy(alpha = 0.6f),
                selectedTextColor = LightPink,
                unselectedTextColor = LightPink.copy(alpha = 0.6f),
                indicatorColor = Color.Transparent
            )
        )
        NavigationBarItem(
            icon = {
                Icon(
                    Icons.Default.Person,
                    contentDescription = "Profile",
                )
            },
            label = {
                Text(
                    "Profile",
                    fontSize = 10.sp,

                )
            },
            selected = currentRoute == Screen.Profile.route,
            onClick = {
                navHostController.navigate(Screen.Profile.route) {
                    popUpTo(navHostController.graph.startDestinationId) {
                        saveState = true
                    }
                    launchSingleTop = true
                    restoreState = true
                }
            },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = LightPink,
                unselectedIconColor = LightPink.copy(alpha = 0.6f),
                selectedTextColor = LightPink,
                unselectedTextColor = LightPink.copy(alpha = 0.6f),
                indicatorColor = Color.Transparent
            )
        )
//        NavigationBarItem(
//            icon = {
//                Icon(
//                    Icons.Default.ShoppingCart,
//                    contentDescription = "Cart",
//                    tint = Color.White.copy(alpha = 0.6f)
//                )
//            },
//            label = {
//                Text(
//                    "CART",
//                    color = Color.White.copy(alpha = 0.6f),
//                    fontSize = 10.sp
//                )
//            },
//            selected = false,
//            onClick = {},
//            colors = NavigationBarItemDefaults.colors(
//                selectedIconColor = Color.White,
//                unselectedIconColor = Color.White.copy(alpha = 0.6f),
//                selectedTextColor = Color.White,
//                unselectedTextColor = Color.White.copy(alpha = 0.6f),
//                indicatorColor = Color.Transparent
//            )
//        )
//        NavigationBarItem(
//            icon = {
//                Icon(
//                    Icons.Default.AccountCircle,
//                    contentDescription = "Profile",
//                    tint = Color.White.copy(alpha = 0.6f)
//                )
//            },
//            label = {
//                Text(
//                    "PROFILE",
//                    color = Color.White.copy(alpha = 0.6f),
//                    fontSize = 10.sp
//                )
//            },
//            selected = false,
//            onClick = {},
//            colors = NavigationBarItemDefaults.colors(
//                selectedIconColor = Color.White,
//                unselectedIconColor = Color.White.copy(alpha = 0.6f),
//                selectedTextColor = Color.White,
//                unselectedTextColor = Color.White.copy(alpha = 0.6f),
//                indicatorColor = Color.Transparent
//            )
//        )
    }
}

@Preview
@Composable
private fun BootomBarPreview() {
    val navHostController = rememberNavController()
    BottomNavigationBar(navHostController = navHostController)
}

