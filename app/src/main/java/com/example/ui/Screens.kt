package com.example.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.data.AppData
import com.example.ui.theme.aeroGlass
import kotlinx.coroutines.launch

data class DashboardItem(
    val title: String,
    val iconRes: ImageVector,
    val route: String,
    val color: Color
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController) {
    val items = listOf(
        DashboardItem("What is Cyber Fraud?", Icons.Filled.Info, "what_is_fraud", Color(0xFF00B4D8)),
        DashboardItem("Types of Cyber Fraud", Icons.Filled.List, "fraud_types", Color(0xFFE63946)),
        DashboardItem("Prevention Tips", Icons.Filled.Shield, "prevention", Color(0xFF06D6A0)),
        DashboardItem("Spot the Scam!", Icons.Filled.Psychology, "spot_the_scam", Color(0xFFED8936)),
        DashboardItem("Emergency Help", Icons.Filled.Call, "emergency", Color(0xFFFFD166)),
        DashboardItem("Cyber Security Quiz", Icons.Filled.Quiz, "quiz", Color(0xFF9D4EDD)),
        DashboardItem("My Progress", Icons.Filled.Timeline, "progress", Color(0xFF4CAF50)),
        DashboardItem("AI Fraud Analyzer", Icons.Filled.AutoAwesome, "ai_assessor", Color(0xFF0D9488)),
        DashboardItem("Cyber AI Defense Bot", Icons.Filled.Forum, "ai_chat", Color(0xFF3B82F6)),
        DashboardItem("Password Strength", Icons.Filled.Password, "password_checker", Color(0xFFE53E3E)),
        DashboardItem("Social Media Recovery", Icons.Filled.HealthAndSafety, "social_recovery", Color(0xFFF687B3)),
        DashboardItem("OSINT Tools", Icons.Filled.Search, "osint_tools", Color(0xFF38B2AC)),
        DashboardItem("Cyber Glossary", Icons.Filled.Book, "glossary", Color(0xFF805AD5)),
        DashboardItem("Device Scanner", Icons.Filled.SecurityUpdateGood, "device_scanner", Color(0xFF667EEA)),
        DashboardItem("Android Secret Codes", Icons.Filled.Dialpad, "secret_codes", Color(0xFF319795)),
        DashboardItem("Real Fraud Stories", Icons.Filled.MenuBook, "stories", Color(0xFFF4A261)),
        DashboardItem("Cyber News", Icons.Filled.Article, "news", Color(0xFF2A9D8F)),
        DashboardItem("Advanced Settings", Icons.Filled.Settings, "settings", Color(0xFF718096)),
        DashboardItem("About App", Icons.Filled.Fingerprint, "about", Color(0xFFE76F51))
    )

    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val context = androidx.compose.ui.platform.LocalContext.current
    val isHindi = com.example.data.UserSettings.isHindiState.value
    val isDark = com.example.data.UserSettings.isDarkModeState.value

    var showTourDialog by remember { mutableStateOf(!com.example.data.UserSettings.isTourCompleted.value) }
    var currentTourStep by remember { mutableStateOf(0) }

    val tourSteps = listOf(
        "Welcome to the Dashboard! Scroll through the cards to explore various learning modules and interactive tools.",
        "Looking for advance tools? Tap the Menu icon on the top-left to access Recovery Guides for PC hacks, stolen phones, and fake profiles.",
        "Need to check links or scan your device? Find the 'Device Scanner' or 'OSINT Tools' in the grid below.",
        "You can switch between language and themes using the icons on the top right. Enjoy staying secure!"
    )
    val tourStepsHi = listOf(
        "डैशबोर्ड में आपका स्वागत है! विभिन्न लर्निंग मॉड्यूल और इंटरैक्टिव टूल्स देखने के लिए कार्ड स्क्रॉल करें।",
        "क्या आपको एडवांस टूल्स की तलाश है? पीसी हैक, चोरी हुए फोन और फेक प्रोफाइल के रिकवरी गाइड के लिए ऊपर-बाएं मेनू आइकन पर टैप करें।",
        "लिंक चेक करना है या डिवाइस स्कैन करना है? नीचे दिए गए ग्रिड में 'डिवाइस स्कैनर' या 'OSINT टूल्स' खोजें।",
        "ऊपर दाईं ओर दिए गए आइकन से भाषा और थीम बदल सकते हैं। सुरक्षित रहें!"
    )

    if (showTourDialog) {
        val steps = if (isHindi) tourStepsHi else tourSteps
        AlertDialog(
            onDismissRequest = {
                showTourDialog = false
                com.example.data.UserSettings.setTourCompleted(context, true)
            },
            title = {
                Text(
                    text = if (isHindi) "ऐप टूर (${currentTourStep + 1}/${steps.size})" else "App Tour (${currentTourStep + 1}/${steps.size})",
                    style = MaterialTheme.typography.titleLarge
                )
            },
            text = { Text(steps[currentTourStep], style = MaterialTheme.typography.bodyLarge) },
            confirmButton = {
                Button(onClick = {
                    if (currentTourStep < steps.size - 1) {
                        currentTourStep++
                    } else {
                        showTourDialog = false
                        com.example.data.UserSettings.setTourCompleted(context, true)
                    }
                }) {
                    Text(if (isHindi) (if (currentTourStep == steps.size - 1) "समाप्त" else "अगला") else (if (currentTourStep == steps.size - 1) "Finish" else "Next"))
                }
            },
            dismissButton = {
                TextButton(onClick = {
                    showTourDialog = false
                    com.example.data.UserSettings.setTourCompleted(context, true)
                }) {
                    Text(if (isHindi) "टूर छोड़ें" else "Skip Tour")
                }
            }
        )
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Spacer(Modifier.height(16.dp))
                NavigationDrawerItem(
                    label = { Text(if (isHindi) "मेरी प्रगति (My Progress)" else "My Progress") },
                    selected = false,
                    icon = { Icon(Icons.Filled.Timeline, contentDescription = null) },
                    onClick = { scope.launch { drawerState.close() }; navController.navigate("progress") }
                )
                NavigationDrawerItem(
                    label = { Text(if (isHindi) "एआई धोखाधड़ी विश्लेषक" else "AI Fraud Analyzer") },
                    selected = false,
                    icon = { Icon(Icons.Filled.AutoAwesome, contentDescription = null) },
                    onClick = { scope.launch { drawerState.close() }; navController.navigate("ai_assessor") }
                )
                NavigationDrawerItem(
                    label = { Text(if (isHindi) "साइबर एआई सुरक्षा सहायक" else "Cyber AI Defense Bot") },
                    selected = false,
                    icon = { Icon(Icons.Filled.Forum, contentDescription = null) },
                    onClick = { scope.launch { drawerState.close() }; navController.navigate("ai_chat") }
                )
                Divider(modifier = Modifier.padding(vertical = 8.dp))
                Text(
                    text = if (isHindi) "एडवांस रिकवरी टूल" else "Advance Recovery Tools",
                    modifier = Modifier.padding(16.dp),
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
                Divider()
                NavigationDrawerItem(
                    label = { Text(if (isHindi) "मोबाइल चोरी/खो गया" else "Mobile Lost Recovery") },
                    selected = false,
                    icon = { Icon(Icons.Filled.Smartphone, contentDescription = null) },
                    onClick = { scope.launch { drawerState.close() }; navController.navigate("mobile_lost") }
                )
                NavigationDrawerItem(
                    label = { Text(if (isHindi) "पीसी हैक रिकवरी" else "PC Hacked Recovery") },
                    selected = false,
                    icon = { Icon(Icons.Filled.Computer, contentDescription = null) },
                    onClick = { scope.launch { drawerState.close() }; navController.navigate("pc_hack") }
                )
                NavigationDrawerItem(
                    label = { Text(if (isHindi) "वायरल फोटो रिपोर्ट" else "Viral Photo Report") },
                    selected = false,
                    icon = { Icon(Icons.Filled.ReportGmailerrorred, contentDescription = null) },
                    onClick = { scope.launch { drawerState.close() }; navController.navigate("photo_report") }
                )
                NavigationDrawerItem(
                    label = { Text(if (isHindi) "फेक प्रोफाइल डिलीट" else "Fake Profile Takedown") },
                    selected = false,
                    icon = { Icon(Icons.Filled.PersonRemove, contentDescription = null) },
                    onClick = { scope.launch { drawerState.close() }; navController.navigate("fake_profile") }
                )
                NavigationDrawerItem(
                    label = { Text(if (isHindi) "ईमेल रिकवरी" else "Email Recovery") },
                    selected = false,
                    icon = { Icon(Icons.Filled.Email, contentDescription = null) },
                    onClick = { scope.launch { drawerState.close() }; navController.navigate("email_recovery") }
                )
                Divider(modifier = Modifier.padding(vertical = 8.dp))
                NavigationDrawerItem(
                    label = { Text(if (isHindi) "गोपनीयता नीति" else "Privacy Policy") },
                    selected = false,
                    icon = { Icon(Icons.Filled.PrivacyTip, contentDescription = null) },
                    onClick = { scope.launch { drawerState.close() }; navController.navigate("privacy_policy") }
                )
            }
        }
    ) {
        AppPremiumBackground {
            Scaffold(
                containerColor = Color.Transparent,
                topBar = {
                    TopAppBar(
                        title = { Text(com.example.data.Localization.get("Cyber Fraud Awareness"), fontWeight = FontWeight.Bold) },
                        navigationIcon = {
                            IconButton(onClick = { scope.launch { drawerState.open() } }) {
                                Icon(Icons.Filled.Menu, contentDescription = "Menu")
                            }
                        },
                        actions = {
                            Button(
                                onClick = { navController.navigate("emergency") },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.error,
                                    contentColor = Color.White
                                ),
                                contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp),
                                modifier = Modifier
                                    .height(32.dp)
                                    .padding(end = 4.dp)
                                    .testTag("header_emergency_button")
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Filled.Call,
                                        contentDescription = "SOS",
                                        modifier = Modifier.size(14.dp)
                                    )
                                    Spacer(modifier = Modifier.width(2.dp))
                                    Text(
                                        text = if (isHindi) "आपातकाल SOS" else "SOS",
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                            IconButton(onClick = { com.example.data.UserSettings.setHindiMode(context, !isHindi) }) {
                                Text(text = if (isHindi) "A" else "अ", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
                            }
                            IconButton(onClick = { com.example.data.UserSettings.setDarkMode(context, !isDark) }) {
                                Icon(if (isDark) Icons.Filled.LightMode else Icons.Filled.DarkMode, contentDescription = "Toggle Theme", tint = MaterialTheme.colorScheme.primary)
                            }
                            IconButton(onClick = { navController.navigate("settings") }) {
                                Icon(Icons.Filled.Settings, contentDescription = "Settings", tint = MaterialTheme.colorScheme.primary)
                            }
                        },
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = Color.Transparent,
                            titleContentColor = MaterialTheme.colorScheme.primary
                        )
                    )
                }
            ) { padding ->
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding)
                        .padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    item(span = { GridItemSpan(2) }) {
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(180.dp)
                                .padding(top = 16.dp)
                                .aeroGlass(shape = RoundedCornerShape(24.dp)),
                            shape = RoundedCornerShape(24.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.Transparent),
                            elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
                        ) {
                            Box(modifier = Modifier.fillMaxSize()) {
                                AsyncImage(
                                    model = "https://images.unsplash.com/photo-1563986768609-322da13575f3?auto=format&fit=crop&q=80&w=1200", // Cyber Security global padlock shield visual
                                    contentDescription = "Cyber Security Banner",
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier.fillMaxSize()
                                )
                                Box(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .background(Color.Black.copy(alpha = 0.55f))
                                )
                                Row(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .padding(24.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = if (isHindi) "सुरक्षित रहें!" else "Stay Secure!",
                                            style = MaterialTheme.typography.headlineMedium,
                                            fontWeight = FontWeight.Bold,
                                            color = Color.White
                                        )
                                        Spacer(modifier = Modifier.height(6.dp))
                                        Text(
                                            text = if (isHindi) "सभी सिस्टम बिल्कुल स्वच्छ और सुरक्षित हैं" else "All systems are clean & monitored.",
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = Color(0xFF00E676),
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                    
                                    AntivirusAnimation(
                                        state = AntivirusState.Clean,
                                        size = 85.dp,
                                        modifier = Modifier.padding(start = 8.dp)
                                    )
                                }
                            }
                        }
                    }
                    
                    item(span = { GridItemSpan(2) }) {
                        val calendar = java.util.Calendar.getInstance()
                        val dayOfYear = calendar.get(java.util.Calendar.DAY_OF_YEAR)
                        val tipIndex = dayOfYear % AppData.securityTips.size
                        val activeTip = AppData.securityTips[tipIndex]

                        // Map target routes dynamically for the action tips
                        val targetRoute = when (tipIndex) {
                            0 -> "osint_tools"
                            1 -> "spot_the_scam"
                            2 -> "fraud_types"
                            3 -> "osint_tools"
                            4 -> "fraud_types"
                            5 -> "device_scanner"
                            6 -> "password_checker"
                            else -> "prevention"
                        }

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                                .aeroGlass(shape = RoundedCornerShape(16.dp)),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = Color.Transparent
                            ),
                            elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(
                                            imageVector = Icons.Filled.Lightbulb,
                                            contentDescription = null,
                                            tint = Color(0xFFFFB74D), // Amber glow
                                            modifier = Modifier.size(20.dp)
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(
                                            text = if (isHindi) "आज का सुरक्षा सुझाव" else "Security Tip of the Day",
                                            style = MaterialTheme.typography.labelLarge,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                    
                                    // Category pill
                                    Box(
                                        modifier = Modifier
                                            .background(
                                                color = MaterialTheme.colorScheme.primaryContainer,
                                                shape = RoundedCornerShape(12.dp)
                                            )
                                            .padding(horizontal = 10.dp, vertical = 4.dp)
                                    ) {
                                        Text(
                                            text = if (isHindi) activeTip.categoryHi else activeTip.category,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                                
                                Spacer(modifier = Modifier.height(12.dp))
                                
                                Text(
                                    text = if (isHindi) activeTip.titleHi else activeTip.title,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                
                                Spacer(modifier = Modifier.height(8.dp))
                                
                                Text(
                                    text = if (isHindi) activeTip.descriptionHi else activeTip.description,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    lineHeight = 20.sp
                                )
                                
                                Spacer(modifier = Modifier.height(16.dp))
                                
                                Button(
                                    onClick = {
                                        CyberSoundEffects.playNavigation()
                                        navController.navigate(targetRoute)
                                    },
                                    modifier = Modifier.align(Alignment.End),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = MaterialTheme.colorScheme.secondaryContainer,
                                        contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                                    ),
                                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                                    shape = RoundedCornerShape(8.dp)
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(
                                            imageVector = Icons.Filled.Shield,
                                            contentDescription = null,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text(
                                            text = if (isHindi) activeTip.actionTextHi else activeTip.actionText,
                                            style = MaterialTheme.typography.labelMedium,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }
                        }
                    }
                    
                    item(span = { GridItemSpan(2) }) { Spacer(Modifier.height(8.dp)) }
                    
                    itemsIndexed(items) { index, item ->
                        AnimatedDashboardCard(
                            item = item,
                            index = index,
                            onClick = { 
                                CyberSoundEffects.playNavigation()
                                navController.navigate(item.route) 
                            }
                        )
                    }
                    item(span = { GridItemSpan(2) }) { Spacer(Modifier.height(16.dp)) }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SimpleTopBar(
    title: String,
    navController: NavController,
    actions: @Composable RowScope.() -> Unit = {},
    content: @Composable (PaddingValues) -> Unit
) {
    val isHindi = com.example.data.UserSettings.isHindiState.value
    AppPremiumBackground {
        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
                TopAppBar(
                    title = { Text(title, fontWeight = FontWeight.Bold) },
                    navigationIcon = {
                        IconButton(onClick = { navController.popBackStack() }) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                        }
                    },
                    actions = {
                        actions()
                        Button(
                            onClick = { navController.navigate("emergency") },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.error,
                                contentColor = Color.White
                            ),
                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp),
                            modifier = Modifier
                                .height(32.dp)
                                .padding(end = 8.dp)
                                .testTag("simple_header_emergency_button")
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Filled.Call,
                                    contentDescription = "SOS",
                                    modifier = Modifier.size(14.dp)
                                )
                                Spacer(modifier = Modifier.width(2.dp))
                                Text(
                                    text = if (isHindi) "आपातकाल SOS" else "SOS",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color.Transparent,
                        titleContentColor = MaterialTheme.colorScheme.primary
                    )
                )
            }
        ) { padding ->
            content(padding)
        }
    }
}
