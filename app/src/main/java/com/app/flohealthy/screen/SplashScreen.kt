package com.app.flohealthy.screen

import android.preference.PreferenceManager
import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import kotlinx.coroutines.delay
import com.app.flohealthy.R
import com.app.flohealthy.navigation.Screen
import com.app.flohealthy.util.UserPreferenceManager
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

@Composable
fun SplashScreen(
    navHostController: NavHostController,
) {
    // Animation states
    var startAnimation by remember { mutableStateOf(false) }
    val context = LocalContext.current
    val preferenceManager = remember { UserPreferenceManager(context) }

    val token by preferenceManager.tokenFlow.collectAsState(initial = "")

    // Animation values
    val alphaAnimation = animateFloatAsState(
        targetValue = if (startAnimation) 1f else 0f,
        animationSpec = tween(
            durationMillis = 1000,
            easing = EaseInOut
        ),
        label = "alpha_animation"
    )

    val scaleAnimation = animateFloatAsState(
        targetValue = if (startAnimation) 1f else 0.3f,
        animationSpec = tween(
            durationMillis = 1000,
            easing = EaseOutBack
        ),
        label = "scale_animation"
    )

    val slideAnimation = animateFloatAsState(
        targetValue = if (startAnimation) 0f else 100f,
        animationSpec = tween(
            durationMillis = 1000,
            easing = EaseOutCubic
        ),
        label = "slide_animation"
    )

    // Start animation and navigate after delay
    LaunchedEffect(true) {
        startAnimation = true
        delay(3000)
        if (token.isNotEmpty()) {
            navHostController.navigate(Screen.Home.route) {
                popUpTo(Screen.Splash.route) { inclusive = true }
            }
        } else {
            navHostController.navigate(Screen.Login.route) {
                popUpTo(Screen.Splash.route) { inclusive = true }
            }
        }
    }

    // Modern gradient background
    val gradientColors = listOf(
        Color(0xFFE01D87),
        Color(0xFFED79B8)
    )

    val gradientBrush = Brush.linearGradient(
        colors = gradientColors,
        start = Offset(-15f, -119f),
        end = Offset(220f, 959f)
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(brush = gradientBrush),
        contentAlignment = Alignment.Center
    ) {
        // Logo with animations
        Image(
            painter = painterResource(id = R.drawable.logo_spalsh),
            contentDescription = "App Logo",
            modifier = Modifier
                .size(400.dp)
                .scale(scaleAnimation.value)
                .alpha(alphaAnimation.value)
                .offset(y = slideAnimation.value.dp)
                .padding(horizontal = 48.dp),
            alignment = Alignment.Center
        )

        // Optional: Add app name or tagline below logo
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 100.dp)
                .alpha(alphaAnimation.value)
        ) {
            Text(
                text = "FloHealthy",
                style = MaterialTheme.typography.headlineMedium,
                color = Color.White.copy(alpha = 0.9f)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Your Health Companion",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White.copy(alpha = 0.7f)
            )
        }

        // Optional: Loading indicator
        CircularProgressIndicator(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 50.dp)
                .alpha(alphaAnimation.value)
                .size(24.dp),
            color = Color.White.copy(alpha = 0.8f),
            strokeWidth = 2.dp
        )
    }
}

@Preview(showBackground = true)
@Composable
fun SplashScreenPreview() {
    val navController = rememberNavController()
    MaterialTheme {
        SplashScreen(
            navHostController = navController,
        )
    }
}