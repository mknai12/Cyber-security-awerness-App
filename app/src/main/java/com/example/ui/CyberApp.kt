package com.example.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.currentBackStackEntryAsState
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.graphics.graphicsLayer
import com.example.data.AppData
import kotlinx.coroutines.delay
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.RepeatMode

@Composable
fun CyberApp() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val context = LocalContext.current
    val clipboardManager = LocalClipboardManager.current

    val showEmergencyFab = currentRoute != null && 
            currentRoute != "splash" && 
            currentRoute != "initial_setup" && 
            currentRoute != "onboarding" && 
            currentRoute != "emergency"

    val isHindi = com.example.data.UserSettings.isHindiState.value

    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val scale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.06f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = androidx.compose.animation.core.FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulseScale"
    )

    Box(modifier = Modifier.fillMaxSize()) {
        NavHost(
            navController = navController, 
            startDestination = "splash",
            enterTransition = { slideInHorizontally { it } + fadeIn() },
            exitTransition = { fadeOut() },
            popEnterTransition = { fadeIn() },
            popExitTransition = { slideOutHorizontally { it } + fadeOut() }
        ) {
            composable("splash") { SplashScreen(navController) }
            composable("initial_setup") { InitialSetupScreen(navController) }
            composable("onboarding") { OnboardingScreen(navController) }
            composable("home") { HomeScreen(navController) }
            composable("what_is_fraud") { WhatIsFraudScreen(navController) }
            composable("fraud_types") { FraudTypesScreen(navController) }
            composable("fraud_detail/{index}") { backStackEntry ->
                val index = backStackEntry.arguments?.getString("index")?.toIntOrNull() ?: 0
                FraudDetailScreen(navController, index)
            }
            composable("prevention") { PreventionScreen(navController) }
            composable("stories") { StoriesScreen(navController) }
            composable("quiz") { QuizScreen(navController) }
            composable("spot_the_scam") { SpotTheScamScreen(navController) }
            composable("settings") { SettingsScreen(navController) }
            composable("emergency") { EmergencyScreen(navController) }
            composable("news") { NewsScreen(navController) }
            composable("about") { AboutScreen(navController) }
            composable("osint_tools") { OsintToolsScreen(navController) }
            composable("social_recovery") { SocialMediaRecoveryScreen(navController) }
            composable("device_scanner") { DeviceScannerScreen(navController) }
            composable("password_checker") { PasswordCheckerScreen(navController) }
            composable("glossary") { GlossaryScreen(navController) }
            composable("mobile_lost") { com.example.ui.ArticleScreen(navController, "Lost Mobile Recovery") }
            composable("pc_hack") { com.example.ui.ArticleScreen(navController, "PC Hacked Recovery") }
            composable("photo_report") { com.example.ui.ArticleScreen(navController, "Viral Photo Report") }
            composable("fake_profile") { com.example.ui.ArticleScreen(navController, "Fake Profile Takedown") }
            composable("email_recovery") { com.example.ui.ArticleScreen(navController, "Email Recovery") }
            composable("privacy_policy") { PrivacyPolicyScreen(navController) }
            composable("progress") { ProgressScreen(navController) }
            composable("ai_assessor") { AiAssessorScreen(navController) }
            composable("ai_chat") { CyberChatScreen(navController) }
            composable("secret_codes") { SecretCodesScreen(navController) }
        }
    }
}

@Composable
fun SplashScreen(navController: NavController) {
    var isVisible by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        isVisible = true
        delay(2500)
        val isSetupCompleted = com.example.data.UserSettings.isInitialSetupCompleted.value
        val isOnboardingCompleted = com.example.data.UserSettings.isOnboardingCompleted.value
        val destination = when {
            !isSetupCompleted -> "initial_setup"
            !isOnboardingCompleted -> "onboarding"
            else -> "home"
        }
        navController.navigate(destination) {
            popUpTo("splash") { inclusive = true }
        }
    }

    AppPremiumBackground {
        Box(
            modifier = Modifier
                .fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            AnimatedVisibility(
                visible = isVisible,
                enter = fadeIn(animationSpec = tween(1000)),
                exit = fadeOut(animationSpec = tween(500))
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        imageVector = Icons.Filled.Security,
                        contentDescription = "Shield",
                        modifier = Modifier.size(120.dp),
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                    Text(
                        text = "Cyber Fraud Awareness",
                        style = MaterialTheme.typography.headlineLarge,
                        color = MaterialTheme.colorScheme.onBackground,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Stay Alert, Stay Secure",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
            }
        }
    }
}
