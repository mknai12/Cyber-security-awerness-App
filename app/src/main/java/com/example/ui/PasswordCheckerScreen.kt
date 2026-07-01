package com.example.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.data.Localization

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PasswordCheckerScreen(navController: NavController) {
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }

    // Validation Criteria
    val hasMinLength = password.length >= 8
    val hasUppercase = password.any { it.isUpperCase() }
    val hasLowercase = password.any { it.isLowerCase() }
    val hasNumber = password.any { it.isDigit() }
    val hasSymbol = password.any { !it.isLetterOrDigit() }

    val strengthScore = listOf(hasMinLength, hasUppercase, hasLowercase, hasNumber, hasSymbol).count { it }
    
    val strengthLabel = when (strengthScore) {
        0 -> Localization.get("None")
        1, 2 -> Localization.get("Weak")
        3 -> Localization.get("Fair")
        4 -> Localization.get("Good")
        5 -> Localization.get("Strong")
        else -> ""
    }

    val targetColor = when (strengthScore) {
        0 -> MaterialTheme.colorScheme.surfaceVariant
        1, 2 -> MaterialTheme.colorScheme.error
        3 -> Color(0xFFFFD166)
        4 -> Color(0xFF06D6A0) // Good
        5 -> Color(0xFF00B4D8) // Strong / Excellent
        else -> MaterialTheme.colorScheme.surfaceVariant
    }
    
    val animatedColor by animateColorAsState(targetValue = targetColor, label = "colorAnimation")
    val animatedProgress by animateFloatAsState(targetValue = strengthScore / 5f, label = "progressAnimation")

    SimpleTopBar(Localization.get("Password Strength Checker"), navController) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                Icons.Filled.Password,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(64.dp)
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = Localization.get("Secure Password Analyzer"),
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = Localization.get("Type a password below to test its strength. We do not store or transmit your password."),
                style = MaterialTheme.typography.bodyMedium,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                color = MaterialTheme.colorScheme.secondary
            )
            
            Spacer(modifier = Modifier.height(32.dp))

            OutlinedTextField(
                value = password,
                onValueChange = { 
                    password = it
                    CyberSoundEffects.playClick()
                },
                modifier = Modifier.fillMaxWidth(),
                label = { Text(Localization.get("Enter Password")) },
                singleLine = true,
                visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                trailingIcon = {
                    val image = if (passwordVisible) Icons.Filled.Visibility else Icons.Filled.VisibilityOff
                    IconButton(onClick = { 
                        passwordVisible = !passwordVisible 
                        CyberSoundEffects.playClick()
                    }) {
                        Icon(imageVector = image, contentDescription = "Toggle Password Visibility")
                    }
                },
                shape = RoundedCornerShape(12.dp)
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Strength Indicator Bar
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = Localization.get("Strength:"),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.width(8.dp))
                AnimatedVisibility(visible = password.isNotEmpty()) {
                    Text(
                        text = strengthLabel,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.ExtraBold,
                        color = animatedColor
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            
            LinearProgressIndicator(
                progress = { animatedProgress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(12.dp)
                    .clip(RoundedCornerShape(6.dp)),
                color = animatedColor,
                trackColor = MaterialTheme.colorScheme.surfaceVariant
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    val allowedUpper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
                    val allowedLower = "abcdefghijklmnopqrstuvwxyz"
                    val allowedDigits = "0123456789"
                    val allowedSymbols = "!@#\$%^&*"
                    // Guarantee inclusion of all categories for maximum health check approval
                    val generatedPassword = listOf(
                        allowedUpper.random(),
                        allowedLower.random(),
                        allowedDigits.random(),
                        allowedSymbols.random()
                    ) + (1..10).map { (allowedUpper + allowedLower + allowedDigits + allowedSymbols).random() }
                    
                    password = generatedPassword.shuffled().joinToString("")
                    CyberSoundEffects.playSuccess()
                },
                modifier = Modifier.fillMaxWidth().height(48.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(Icons.Filled.AutoAwesome, contentDescription = null, tint = MaterialTheme.colorScheme.onPrimary)
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = if (com.example.data.UserSettings.isHindiState.value) "मजबूत पासवर्ड जनरेट करें" else "Generate Fortified Password",
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimary
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Checklist
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = Localization.get("Password Requirements:"),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    
                    RequirementRow(Localization.get("At least 8 characters"), hasMinLength)
                    RequirementRow(Localization.get("Contains uppercase letter"), hasUppercase)
                    RequirementRow(Localization.get("Contains lowercase letter"), hasLowercase)
                    RequirementRow(Localization.get("Contains a number"), hasNumber)
                    RequirementRow(Localization.get("Contains a special symbol (!@#\$%)"), hasSymbol)
                }
            }
        }
    }
}

@Composable
fun RequirementRow(text: String, isMet: Boolean) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = if (isMet) Icons.Filled.CheckCircle else Icons.Filled.RadioButtonUnchecked,
            contentDescription = null,
            tint = if (isMet) Color(0xFF06D6A0) else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f),
            modifier = Modifier.size(20.dp)
        )
        Spacer(modifier = Modifier.width(12.dp))
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            color = if (isMet) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
        )
    }
}
