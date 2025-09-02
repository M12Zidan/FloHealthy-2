package com.app.flohealthy

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.app.flohealthy.components.BottomNavigationBar
import com.app.flohealthy.navigation.Screen
import com.app.flohealthy.navigation.SetupNavGraph
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import com.app.flohealthy.ui.theme.BackgroundGradient
import com.app.flohealthy.ui.theme.FloHealthyTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            FloHealthyTheme {
                val navController = rememberNavController()
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = navBackStackEntry?.destination?.route

                val bottomBarRoutes = listOf(
                    Screen.Home.route,
                    Screen.Profile.route,
//                    Screen.Profile.route
                )

                Scaffold(
                    bottomBar = {
                        if (currentRoute in bottomBarRoutes) {
                            BottomNavigationBar(navHostController = navController)
                        }
                    }
                ) { innerPadding ->
                    Surface(
                        color = Color.Transparent,
                        modifier = Modifier.padding(innerPadding)
                        .background(brush = Brush.verticalGradient(BackgroundGradient))) {
                        SetupNavGraph(navHostController = navController)
                    }
                }
            }
        }
    }
}
@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    FloHealthyTheme {
        val navController = rememberNavController()

        SetupNavGraph(
            navHostController = navController,
        )
    }
}