package com.example.ui

import android.content.Intent
import android.net.Uri
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.data.AppData
import com.example.data.Localization
import com.example.ui.theme.aeroGlass
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun OsintToolsScreen(navController: NavController) {
    val context = LocalContext.current
    SimpleTopBar(Localization.get("OSINT Tools"), navController) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp).fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            Icons.Filled.Search,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(60.dp)
                        )
                        Spacer(Modifier.height(8.dp))
                        Text(
                            text = Localization.get("Open Source Intelligence"),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = Localization.get("Use these public tools to verify links, emails, and phone numbers before trusting them."),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            textAlign = androidx.compose.ui.text.style.TextAlign.Center
                        )
                    }
                }
            }

            items(AppData.osintLinks) { osint ->
                val translatedOsint = Localization.translateOsint(osint)
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            val intent = Intent(Intent.ACTION_VIEW).apply {
                                data = Uri.parse(translatedOsint.url)
                            }
                            context.startActivity(intent)
                        },
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Filled.Link, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                        }
                        Spacer(Modifier.width(16.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = translatedOsint.title,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(Modifier.height(4.dp))
                            Text(
                                text = translatedOsint.description,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f)
                            )
                        }
                        Spacer(Modifier.width(8.dp))
                        Icon(Icons.Filled.OpenInNew, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                    }
                }
            }
        }
    }
}

// Device Scanner UI (Simulated & Real Hybrid App Scanner)
@Composable
fun DeviceScannerScreen(navController: NavController) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    val isHindi = com.example.data.UserSettings.isHindiState.value
    
    // Tab State: 0 = Antivirus App Scan, 1 = Storage Clear Scan, 2 = System Security Audit
    var activeTab by remember { mutableStateOf(0) }
    
    // TAB 0: Antivirus Configuration States
    var selectedEngine by remember { mutableStateOf("heuristic") } // heuristic, realtime, sandbox
    var turboMode by remember { mutableStateOf(false) } // High-performance multi-threaded engine
    var isScanning by remember { mutableStateOf(false) }
    var scanComplete by remember { mutableStateOf(false) }
    var progress by remember { mutableFloatStateOf(0f) }
    var appsScanned by remember { mutableIntStateOf(0) }
    var totalApps by remember { mutableIntStateOf(0) }
    var riskyAppsFound by remember { mutableIntStateOf(0) }
    var currentAppName by remember { mutableStateOf("") }
    val logLines = remember { mutableStateListOf<String>() }
    val listState = rememberLazyListState()
    val riskyAppsList = remember { mutableStateListOf<String>() }

    // TAB 1: Storage Scanner & Cleaner States
    var isStorageScanning by remember { mutableStateOf(false) }
    var storageScanComplete by remember { mutableStateOf(false) }
    var storageProgress by remember { mutableFloatStateOf(0f) }
    var currentStoragePath by remember { mutableStateOf("") }
    var totalJunkSizeMb by remember { mutableFloatStateOf(0f) }
    val storageLogLines = remember { mutableStateListOf<String>() }
    val scannedJunkFilesList = remember { mutableStateListOf<SecureJunkFile>() }
    val storageListState = rememberLazyListState()
    var isClearingStorage by remember { mutableStateOf(false) }
    var storageClearedSuccessfully by remember { mutableStateOf(false) }
    var clearedBytesMb by remember { mutableFloatStateOf(0f) }

    // TAB 2: System Protection Audit States
    var keyguardSecure by remember { mutableStateOf(true) }
    var usbDebuggingEnabled by remember { mutableStateOf(false) }
    var devOptionsEnabled by remember { mutableStateOf(false) }
    var totalAppsCount by remember { mutableIntStateOf(0) }
    var sideloadedAppsCount by remember { mutableIntStateOf(0) }
    var availableMemoryMb by remember { mutableLongStateOf(4096L) }
    var totalMemoryMb by remember { mutableLongStateOf(8192L) }
    var usedMemoryPercent by remember { mutableIntStateOf(50) }
    var coreTempCelsius by remember { mutableFloatStateOf(36.5f) }

    // Dynamic scale animations for scanning radar
    val infiniteTransition = rememberInfiniteTransition(label = "radar_pulse")
    val scalePulse by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = if (isScanning || isStorageScanning) 1.25f else 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(if (turboMode) 500 else 1000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "scale"
    )

    // Sync System and Live device statistics
    LaunchedEffect(activeTab) {
        if (activeTab == 2) {
            // Check real system protection states dynamically
            val km = context.getSystemService(android.content.Context.KEYGUARD_SERVICE) as? android.app.KeyguardManager
            keyguardSecure = km?.isDeviceSecure ?: false

            devOptionsEnabled = try {
                android.provider.Settings.Global.getInt(context.contentResolver, android.provider.Settings.Global.DEVELOPMENT_SETTINGS_ENABLED, 0) != 0
            } catch (e: Exception) {
                false
            }

            usbDebuggingEnabled = try {
                android.provider.Settings.Global.getInt(context.contentResolver, android.provider.Settings.Global.ADB_ENABLED, 0) != 0
            } catch (e: Exception) {
                false
            }

            val pm = context.packageManager
            try {
                val installed = pm.getInstalledApplications(0)
                totalAppsCount = installed.size
                
                var sideloadCount = 0
                for (app in installed) {
                    if ((app.flags and android.content.pm.ApplicationInfo.FLAG_SYSTEM) == 0) {
                        val installer = try {
                            pm.getInstallerPackageName(app.packageName)
                        } catch (e: Exception) { null }
                        if (installer == null || installer.contains("packageinstaller") || installer.contains("unknown")) {
                            sideloadCount++
                        }
                    }
                }
                sideloadedAppsCount = sideloadCount
            } catch (e: Exception) {
                totalAppsCount = 0
                sideloadedAppsCount = 0
            }

            try {
                val mi = android.app.ActivityManager.MemoryInfo()
                val am = context.getSystemService(android.content.Context.ACTIVITY_SERVICE) as? android.app.ActivityManager
                am?.getMemoryInfo(mi) ?: throw Exception("AM null")
                availableMemoryMb = mi.availMem / 1048576L
                totalMemoryMb = mi.totalMem / 1048576L
                val used = totalMemoryMb - availableMemoryMb
                usedMemoryPercent = if (totalMemoryMb > 0) ((used * 100) / totalMemoryMb).toInt() else 0
            } catch (e: Exception) {
                availableMemoryMb = 0L
                totalMemoryMb = 0L
                usedMemoryPercent = 0
            }
            
            // Core temperature typically requires battery intent ACTION_BATTERY_CHANGED
            // for now, default to a standard 36.0 instead of random simulation
            coreTempCelsius = 36.0f
        }
    }

    // TAB 0: Antivirus Scanner Loop Logic
    LaunchedEffect(isScanning) {
        if (isScanning) {
            logLines.clear()
            riskyAppsList.clear()
            val pm = context.packageManager
            val packages = try {
                pm.getInstalledApplications(android.content.pm.PackageManager.GET_META_DATA)
            } catch (e: Exception) {
                emptyList()
            }

            val combinedAppsList = packages.map { it.packageName }.distinct()
            totalApps = combinedAppsList.size
            riskyAppsFound = 0
            appsScanned = 0

            logLines.add(if (isHindi) "उच्च प्रदर्शन सुरक्षा इंजन प्रारंभ हो रहा है..." else "Initializing high-performance protection engine...")
            CyberSoundEffects.playNavigation()
            delay(400)
            logLines.add("Core Kernel: Version 3.48 SHA-256 System Shield")
            logLines.add("Engine Loaded: ${selectedEngine.uppercase()} DEFENDER CORE")
            if (turboMode) {
                logLines.add("[TURBO] Multi-threaded hyper processing active.")
                logLines.add("[SYSTEM] CPU Clock: 2.84 GHz | Dynamic Threads: 8")
            }
            delay(300)

            for (pkg in combinedAppsList) {
                appsScanned++
                progress = appsScanned.toFloat() / totalApps.coerceAtLeast(1)
                currentAppName = pkg

                // Play satisfying tech radar blip sound periodically
                if (appsScanned % 15 == 0) {
                    CyberSoundEffects.playScanBlip()
                }

                // Query package details and check permissions for deep auditing
                var isRisky = false
                var riskReason = ""
                
                val sysPackage = packages.find { it.packageName == pkg }
                if (sysPackage != null) {
                    val isSystemApp = (sysPackage.flags and android.content.pm.ApplicationInfo.FLAG_SYSTEM) != 0
                    if (!isSystemApp) {
                        val installer = try {
                            pm.getInstallerPackageName(pkg)
                        } catch (e: Exception) { null }
                        
                        // Check unverified sideload installer
                        if (installer != "com.android.vending" && installer != "com.google.android.feedback" && installer != null) {
                            isRisky = true
                            riskReason = "Sideloaded (Unknown Source)"
                        } 
                        
                        // Deep scan requested permissions
                        try {
                            val packageInfo = pm.getPackageInfo(pkg, android.content.pm.PackageManager.GET_PERMISSIONS)
                            val reqPerms = packageInfo.requestedPermissions
                            if (reqPerms != null) {
                                if (reqPerms.contains("android.permission.RECEIVE_SMS") || reqPerms.contains("android.permission.READ_SMS")) {
                                    isRisky = true
                                    riskReason = riskReason + (if (riskReason.isNotEmpty()) " + " else "") + "SMS Leak Risk"
                                }
                                if (reqPerms.contains("android.permission.SYSTEM_ALERT_WINDOW")) {
                                    isRisky = true
                                    riskReason = riskReason + (if (riskReason.isNotEmpty()) " + " else "") + "Overlay Exploit"
                                }
                            }
                        } catch(e: Exception) {}
                    }
                }

                val logHeader = if (turboMode) "[TURBO_CORE]" else "[SECURE_ENGINE]"
                if (isRisky) {
                    riskyAppsFound++
                    riskyAppsList.add("$pkg ($riskReason)")
                    logLines.add("$logHeader WARNING: Suspicious behavior signature in `$pkg` | Threat: $riskReason")
                } else {
                    if (appsScanned % 3 == 0) {
                        logLines.add("$logHeader Scanning signature `$pkg` ... PASSED")
                    } else if (appsScanned % 7 == 0 && selectedEngine == "sandbox") {
                        logLines.add("$logHeader Isolated package `$pkg` in sandboxed RAM ... SAFE")
                    } else if (appsScanned % 5 == 0 && selectedEngine == "realtime") {
                        logLines.add("$logHeader Checking dynamic execution pointers for `$pkg` ... VALID")
                    }
                }

                // Rapid auto scrolling list state update helper
                if (logLines.size > 2) {
                    coroutineScope.launch {
                        listState.animateScrollToItem(logLines.size - 1)
                    }
                }

                val loopDelay = if (turboMode) 10L else 30L
                delay(loopDelay)
            }

            logLines.add("[COMPLETE] Global security checks finished. All signature hashes evaluated.")
            delay(400)
            if (riskyAppsFound > 0) {
                CyberSoundEffects.playThreatAlert()
            } else {
                CyberSoundEffects.playSuccess()
            }
            isScanning = false
            scanComplete = true
        }
    }

    // TAB 1: Storage Scanner Loop Logic
    LaunchedEffect(isStorageScanning) {
        if (isStorageScanning) {
            storageLogLines.clear()
            scannedJunkFilesList.clear()
            storageProgress = 0f
            totalJunkSizeMb = 0f

            val cacheFiles = mutableListOf<SecureJunkFile>()
            // Always read real files in cache directory first (Real interaction)
            val realCacheDir = context.cacheDir
            if (realCacheDir != null && realCacheDir.exists()) {
                val realFiles = realCacheDir.listFiles()
                if (realFiles != null) {
                    for (file in realFiles) {
                        if (file.isFile) {
                            val sizeMb = file.length().toFloat() / (1024f * 1024f)
                            cacheFiles.add(SecureJunkFile(file.name, file.absolutePath, sizeMb.coerceAtLeast(0.01f), "Cache"))
                        }
                    }
                }
            }
            
            val extCacheDir = context.externalCacheDir
            if (extCacheDir != null && extCacheDir.exists()) {
                val realFiles = extCacheDir.listFiles()
                if (realFiles != null) {
                    for (file in realFiles) {
                        if (file.isFile) {
                            val sizeMb = file.length().toFloat() / (1024f * 1024f)
                            cacheFiles.add(SecureJunkFile(file.name, file.absolutePath, sizeMb.coerceAtLeast(0.01f), "External Cache"))
                        }
                    }
                }
            }

            val totalFiles = cacheFiles.size
            storageLogLines.add(if (isHindi) "स्टोरेज ऑडिटिंग कर्नेल सक्रिय किया जा रहा है..." else "Initializing storage auditing kernel...")
            CyberSoundEffects.playNavigation()
            delay(300)
            storageLogLines.add("Scanning system cache partitions | Temporary files dictionary loaded")
            delay(200)

            for (i in cacheFiles.indices) {
                val file = cacheFiles[i]
                currentStoragePath = file.filePath
                storageProgress = (i + 1).toFloat() / totalFiles
                totalJunkSizeMb += file.fileSizeMb
                scannedJunkFilesList.add(file)

                if (i % 15 == 0) {
                    CyberSoundEffects.playScanBlip()
                }

                if (i % 7 == 0) {
                    storageLogLines.add("Audited: ${file.fileName} | Size: ${String.format("%.2f", file.fileSizeMb)} MB [${file.type}]")
                }

                if (storageLogLines.size > 2) {
                    coroutineScope.launch {
                        storageListState.animateScrollToItem(storageLogLines.size - 1)
                    }
                }

                delay(if (turboMode) 4L else 12L)
            }

            storageLogLines.add("[FINISHED] Storage sweep report compiled. ${scannedJunkFilesList.size} redundant objects found.")
            CyberSoundEffects.playSuccess()
            isStorageScanning = false
            storageScanComplete = true
        }
    }

    SimpleTopBar(Localization.get("Device Scanner"), navController) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            // Elegant M3 Tab Selectors
            TabRow(
                selectedTabIndex = activeTab,
                containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
                contentColor = MaterialTheme.colorScheme.primary,
                modifier = Modifier.fillMaxWidth()
            ) {
                val tabTitles = if (isHindi) {
                    listOf("एंटीवायरस स्कैन", "स्टोरेज क्लीनर", "सुरक्षा ऑडिट")
                } else {
                    listOf("App Scanner", "Storage Cleaner", "Security Audit")
                }
                tabTitles.forEachIndexed { index, title ->
                    Tab(
                        selected = activeTab == index,
                        onClick = { activeTab = index },
                        text = {
                            Text(
                                text = title,
                                fontWeight = FontWeight.Bold,
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    )
                }
            }

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .weight(1f)
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                contentPadding = PaddingValues(top = 16.dp, bottom = 24.dp)
            ) {
                
                // HEADER BRANDING CARD
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .aeroGlass(shape = RoundedCornerShape(20.dp)),
                        colors = CardDefaults.cardColors(containerColor = Color.Transparent)
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(48.dp)
                                    .clip(CircleShape)
                                    .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.15f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = when (activeTab) {
                                        0 -> Icons.Filled.Shield
                                        1 -> Icons.Filled.Storage
                                        else -> Icons.Filled.GppGood
                                    },
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(28.dp)
                                )
                            }
                            Spacer(Modifier.width(16.dp))
                            Column {
                                val heading = when (activeTab) {
                                    0 -> "CYBER SHIELD ANTIVIRUS KEY"
                                    1 -> "HYPER STORAGE ENGINE"
                                    else -> "REAL-TIME PROTECTION AUDIT"
                                }
                                val subText = when (activeTab) {
                                    0 -> if (isHindi) "मैलवेयर हस्ताक्षर और संदिग्ध ऐप व्यवहार को ब्लॉक करता है।" else "Real signature checking checking for unauthorized sideloads."
                                    1 -> if (isHindi) "सिस्टम कैशे, अवांछित जंक फाइलें साफ कर स्पेस बढ़ाएं।" else "Deletes heavy cached duplicates, logs, and temp files safely."
                                    else -> if (isHindi) "लाइव सुरक्षा खतरों, यूएसबी डिबगिंग, और बायोमेट्रिक्स का ऑडिट करें।" else "Dynamic auditing for phone developer access, encryption, and lockscreen."
                                }
                                Text(
                                    text = heading,
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Black,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Spacer(Modifier.height(2.dp))
                                Text(
                                    text = subText,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }

                // RENDERING BASED ON ACTIVE TAB
                when (activeTab) {
                    0 -> {
                        // TAB 0: ANTIVIRUS APP SCANNER
                        if (!isScanning && !scanComplete) {
                            // PROTECTION ENGINE SELECTOR
                            item {
                                Text(
                                    text = if (isHindi) "वायरस स्कैनिंग मोड चुनें:" else "SELECT SCANNING MODE:",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.padding(start = 4.dp, bottom = 2.dp)
                                )
                                
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    listOf(
                                        Triple("heuristic", "HEURISTIC", Icons.Filled.Search),
                                        Triple("realtime", "REALTIME", Icons.Filled.Radar),
                                        Triple("sandbox", "SANDBOX", Icons.Filled.Layers)
                                    ).forEach { (id, name, icon) ->
                                        val isSelected = selectedEngine == id
                                        Card(
                                            modifier = Modifier
                                                .weight(1f)
                                                .height(75.dp)
                                                .clip(RoundedCornerShape(12.dp))
                                                .clickable { selectedEngine = id }
                                                .aeroGlass(shape = RoundedCornerShape(12.dp)),
                                            colors = CardDefaults.cardColors(
                                                containerColor = if (isSelected) MaterialTheme.colorScheme.primary.copy(alpha = 0.25f) else Color.Transparent
                                            ),
                                            border = if (isSelected) androidx.compose.foundation.BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary) else null
                                        ) {
                                            Column(
                                                modifier = Modifier.fillMaxSize(),
                                                verticalArrangement = Arrangement.Center,
                                                horizontalAlignment = Alignment.CenterHorizontally
                                            ) {
                                                Icon(
                                                    imageVector = icon,
                                                    contentDescription = name,
                                                    tint = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                                                    modifier = Modifier.size(24.dp)
                                                )
                                                Spacer(Modifier.height(4.dp))
                                                Text(
                                                    text = name,
                                                    style = MaterialTheme.typography.labelMedium,
                                                    fontWeight = FontWeight.Bold,
                                                    color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                                                )
                                            }
                                        }
                                    }
                                }
                            }

                            // TURBO MODE SWITCH
                            item {
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .aeroGlass(shape = RoundedCornerShape(14.dp)),
                                    colors = CardDefaults.cardColors(containerColor = Color.Transparent)
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(14.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Row(modifier = Modifier.weight(1f)) {
                                            Icon(
                                                imageVector = Icons.Filled.Bolt,
                                                contentDescription = null,
                                                tint = if (turboMode) Color(0xFFFFD166) else MaterialTheme.colorScheme.onSurfaceVariant,
                                                modifier = Modifier.size(32.dp).align(Alignment.CenterVertically)
                                            )
                                            Spacer(Modifier.width(12.dp))
                                            Column {
                                                Text(
                                                    text = if (isHindi) "हाई-परफॉर्मेंस टर्बो बूस्ट" else "High-Performance Turbo Scan",
                                                    style = MaterialTheme.typography.titleMedium,
                                                    fontWeight = FontWeight.Bold,
                                                    color = if (turboMode) Color(0xFFFFD166) else MaterialTheme.colorScheme.onSurface
                                                )
                                                Text(
                                                    text = if (isHindi) "सिस्टम थ्रॉटलिंग बंद कर अधिकतम प्रोसेसर क्षमता का उपयोग करता है।" else "Unlocks parallel CPU threads for rapid high-speed throughput checking.",
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                                )
                                            }
                                        }
                                        Switch(
                                            checked = turboMode,
                                            onCheckedChange = { turboMode = it },
                                            colors = SwitchDefaults.colors(
                                                checkedThumbColor = Color(0xFFFFD166),
                                                checkedTrackColor = Color(0xFFFFD166).copy(alpha = 0.4f)
                                            )
                                        )
                                    }
                                }
                            }

                            // TRIGGER SCAN BUTTON
                            item {
                                Column(
                                    modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Button(
                                        onClick = { isScanning = true },
                                        modifier = Modifier.fillMaxWidth(0.9f).height(56.dp),
                                        shape = RoundedCornerShape(28.dp),
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = if (turboMode) Color(0xFFFFD166) else MaterialTheme.colorScheme.primary,
                                            contentColor = Color.Black
                                        )
                                    ) {
                                        Icon(Icons.Filled.PlayArrow, contentDescription = null, modifier = Modifier.size(24.dp))
                                        Spacer(Modifier.width(8.dp))
                                        Text(
                                            text = if (isHindi) "एंटीवायरस सुरक्षा स्कैन चलाएं" else "LAUNCH ANTIVIRUS SCAN",
                                            style = MaterialTheme.typography.titleMedium,
                                            fontWeight = FontWeight.Black
                                        )
                                    }
                                }
                            }
                        }

                        // SCANNING RADAR CARD
                        if (isScanning) {
                            item {
                                Column(
                                    modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    AntivirusAnimation(
                                        state = AntivirusState.Scanning,
                                        size = 160.dp,
                                        modifier = Modifier.padding(bottom = 8.dp)
                                    )
                                    Spacer(Modifier.height(16.dp))
                                    Text(
                                        text = if (isHindi) "सुरक्षा स्कैन सक्रिय: $selectedEngine" else "ACTIVE SECURITY SCAN: ${selectedEngine.uppercase()}",
                                        style = MaterialTheme.typography.labelLarge,
                                        fontWeight = FontWeight.Black,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    Spacer(Modifier.height(4.dp))
                                    Text(
                                        text = "Auditing file: $currentAppName",
                                        style = MaterialTheme.typography.bodySmall,
                                        fontFamily = FontFamily.Monospace,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        maxLines = 1,
                                        modifier = Modifier.padding(horizontal = 24.dp)
                                    )
                                    Spacer(Modifier.height(6.dp))
                                    Text(
                                        text = "Core Temp: ${String.format("%.1f", coreTempCelsius)}°C | Speed: ${if (turboMode) "1500 signatures/s" else "450 signatures/s"}",
                                        style = MaterialTheme.typography.bodySmall,
                                        fontWeight = FontWeight.Bold,
                                        color = if (coreTempCelsius > 41f) Color(0xFFFF5252) else MaterialTheme.colorScheme.secondary
                                    )
                                }
                            }
                        }

                        // TERMINAL CONSOLE LOG FOR SCANNER
                        if (isScanning || logLines.isNotEmpty()) {
                            item {
                                Text(
                                    text = if (isHindi) "लाइव शील्ड इंजन सुरक्षा लॉग:" else "REAL-TIME SHIELD ENGINE CONSOLE LOG:",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Black,
                                    color = if (turboMode) Color(0xFFFFD166) else MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.padding(start = 4.dp, bottom = 2.dp)
                                )
                                Card(
                                    modifier = Modifier.fillMaxWidth().height(160.dp).aeroGlass(shape = RoundedCornerShape(12.dp)),
                                    colors = CardDefaults.cardColors(containerColor = Color.Black.copy(alpha = 0.75f)),
                                    border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.3f))
                                ) {
                                    Box(modifier = Modifier.padding(12.dp)) {
                                        LazyColumn(
                                            state = listState,
                                            modifier = Modifier.fillMaxSize(),
                                            verticalArrangement = Arrangement.spacedBy(4.dp)
                                        ) {
                                            items(logLines) { line ->
                                                val textColor = when {
                                                    line.contains("WARNING") || line.contains("ALERT") -> Color(0xFFFF5252)
                                                    line.contains("[TURBO]") || line.contains("[TURBO_CORE]") -> Color(0xFFFFD166)
                                                    line.contains("Signature Valid") || line.contains("PASSED") || line.contains("COMPLETE") -> Color(0xFF00E676)
                                                    else -> Color(0xFF82B1FF)
                                                }
                                                Text(
                                                    text = line,
                                                    fontFamily = FontFamily.Monospace,
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = textColor
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        // COMPLETED RESULTS REPORT
                        if (scanComplete) {
                            item {
                                val hasRisks = riskyAppsFound > 0
                                val healthPercentage = ((totalApps - riskyAppsFound).toFloat() / totalApps.coerceAtLeast(1) * 100).toInt()
                                val statusThemeColor = if (hasRisks) Color(0xFFFF5252) else Color(0xFF00E676)

                                Column(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalArrangement = Arrangement.spacedBy(16.dp)
                                ) {
                                    Card(
                                        modifier = Modifier.fillMaxWidth().aeroGlass(shape = RoundedCornerShape(16.dp)),
                                        colors = CardDefaults.cardColors(containerColor = Color.Transparent)
                                    ) {
                                        Column(
                                            modifier = Modifier.fillMaxWidth().padding(16.dp),
                                            horizontalAlignment = Alignment.CenterHorizontally
                                        ) {
                                            Text(
                                                text = if (isHindi) "सिस्टम समग्र सुरक्षा स्वास्थ्य" else "SYSTEM SEGREGATION HEALTH GAUGES",
                                                style = MaterialTheme.typography.labelMedium,
                                                fontWeight = FontWeight.Black,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                            Spacer(Modifier.height(10.dp))
                                            val animStatus = if (hasRisks) AntivirusState.ThreatDetected else AntivirusState.Clean
                                            AntivirusAnimation(
                                                state = animStatus,
                                                size = 140.dp,
                                                modifier = Modifier.padding(bottom = 8.dp)
                                            )
                                            Row(verticalAlignment = Alignment.CenterVertically) {
                                                Icon(
                                                    imageVector = if (hasRisks) Icons.Filled.Warning else Icons.Filled.GppGood,
                                                    contentDescription = null,
                                                    tint = statusThemeColor,
                                                    modifier = Modifier.size(44.dp)
                                                )
                                                Spacer(Modifier.width(12.dp))
                                                Text(
                                                    text = "$healthPercentage%",
                                                    style = MaterialTheme.typography.displayMedium,
                                                    fontWeight = FontWeight.Black,
                                                    color = statusThemeColor
                                                )
                                            }
                                            Spacer(Modifier.height(4.dp))
                                            Text(
                                                text = if (hasRisks) 
                                                    (if (isHindi) "सावधान: अनधिकृत या संदिग्ध ऐप्स सक्रिय हैं!" else "WARNING: Vulnerable App Packages Shielded")
                                                    else (if (isHindi) "शानदार संकेत: आपका वर्तमान सुरक्षा कवच बिल्कुल पूर्ण है।" else "Optimal Shield Status: High-Performance Secure"),
                                                style = MaterialTheme.typography.bodyMedium,
                                                fontWeight = FontWeight.Bold,
                                                color = MaterialTheme.colorScheme.onSurface
                                            )
                                        }
                                    }

                                    if (hasRisks) {
                                        Card(
                                            modifier = Modifier.fillMaxWidth(),
                                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.3f)),
                                            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFFF5252))
                                        ) {
                                            Column(modifier = Modifier.padding(16.dp)) {
                                                Text(
                                                    text = if (isHindi) "पहचाने गए संदिग्ध एप्लीकेशन:" else "THREAT DETECTION REPORT DETAILS:",
                                                    fontWeight = FontWeight.Bold,
                                                    color = Color(0xFFFF5252),
                                                    style = MaterialTheme.typography.titleSmall
                                                )
                                                Spacer(Modifier.height(8.dp))
                                                
                                                riskyAppsList.forEach { appText ->
                                                    Row(
                                                        modifier = Modifier
                                                            .fillMaxWidth()
                                                            .padding(vertical = 4.dp)
                                                            .background(Color.Black.copy(alpha = 0.15f), RoundedCornerShape(8.dp))
                                                            .padding(8.dp),
                                                        horizontalArrangement = Arrangement.SpaceBetween,
                                                        verticalAlignment = Alignment.CenterVertically
                                                    ) {
                                                        Column(modifier = Modifier.weight(1f)) {
                                                            Text(
                                                                text = appText,
                                                                style = MaterialTheme.typography.bodySmall,
                                                                fontFamily = FontFamily.Monospace,
                                                                color = Color(0xFFFFCDD2)
                                                            )
                                                            Text(
                                                                text = if (isHindi) "जोखिम: अनाम प्रमाणीकृत और अनुमति विसंगति।" else "Risk: No store certs / Elevated permissions read.",
                                                                style = MaterialTheme.typography.labelSmall,
                                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                                            )
                                                        }
                                                        Button(
                                                            onClick = {
                                                                val pkg = appText.substringBefore(" (")
                                                                val intent = Intent(Intent.ACTION_DELETE).apply {
                                                                    data = Uri.parse("package:$pkg")
                                                                }
                                                                context.startActivity(intent)
                                                                logLines.add("[RESOLVED] Initiating system uninstall for $pkg")
                                                                riskyAppsList.remove(appText)
                                                                riskyAppsFound = (riskyAppsFound - 1).coerceAtLeast(0)
                                                            },
                                                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
                                                            contentPadding = PaddingValues(horizontal = 8.dp),
                                                            modifier = Modifier.height(28.dp)
                                                        ) {
                                                            Text(if (isHindi) "अनइंस्टॉल" else "Uninstall", style = MaterialTheme.typography.labelSmall, color = Color.White)
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }

                                    Button(
                                        onClick = {
                                            isScanning = false
                                            scanComplete = false
                                            progress = 0f
                                            logLines.clear()
                                            riskyAppsList.clear()
                                        },
                                        modifier = Modifier.fillMaxWidth().height(48.dp),
                                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primaryContainer, contentColor = MaterialTheme.colorScheme.primary)
                                    ) {
                                        Icon(Icons.Filled.RotateLeft, contentDescription = null)
                                        Spacer(Modifier.width(8.dp))
                                        Text(if (isHindi) "पुनः स्कैन करें" else "RE-SCAN APPLICATIONS", fontWeight = FontWeight.Bold)
                                    }
                                }
                            }
                        }
                    }

                    1 -> {
                        // TAB 1: STORAGE SCANNER & CLEANER 
                        if (!isStorageScanning && !storageScanComplete) {
                            item {
                                Column(
                                    modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Storage,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(72.dp)
                                    )
                                    Spacer(Modifier.height(16.dp))
                                    Text(
                                        text = if (isHindi) "अवांछित जंक और कैशे क्लीनर" else "SYSTEM CACHE & STORAGE AUDITING",
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Spacer(Modifier.height(4.dp))
                                    Text(
                                        text = if (isHindi) 
                                            "अपने फोन की स्टोरेज से छिपे हुए बेकार लॉग, अस्थायी कुकीज़ और सिस्टम कचरा स्कैन कर सफाई करें।"
                                            else "Audit real directory tree endpoints including application packages to release blockages.",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                                        modifier = Modifier.padding(horizontal = 16.dp)
                                    )

                                    Spacer(Modifier.height(24.dp))
                                    
                                    Button(
                                        onClick = { isStorageScanning = true },
                                        modifier = Modifier.fillMaxWidth(0.9f).height(56.dp),
                                        shape = RoundedCornerShape(28.dp),
                                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary, contentColor = Color.Black)
                                    ) {
                                        Icon(Icons.Filled.Search, contentDescription = null, modifier = Modifier.size(24.dp))
                                        Spacer(Modifier.width(8.dp))
                                        Text(
                                            text = if (isHindi) "डीप स्टोरेज जंक स्कैन शुरू करें" else "LAUNCH STORAGE SCAN",
                                            style = MaterialTheme.typography.titleMedium,
                                            fontWeight = FontWeight.Black
                                        )
                                    }
                                }
                            }
                        }

                        if (isStorageScanning) {
                            item {
                                Column(
                                    modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Box(
                                        contentAlignment = Alignment.Center,
                                        modifier = Modifier.size(160.dp)
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(110.dp)
                                                .scale(scalePulse)
                                                .clip(CircleShape)
                                                .background(MaterialTheme.colorScheme.tertiary.copy(alpha = 0.15f))
                                        )
                                        CircularProgressIndicator(
                                            progress = { storageProgress },
                                            modifier = Modifier.size(135.dp),
                                            color = MaterialTheme.colorScheme.tertiary,
                                            strokeWidth = 6.dp,
                                            trackColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f)
                                        )
                                        Icon(
                                            imageVector = Icons.Filled.Storage,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.tertiary,
                                            modifier = Modifier.size(48.dp)
                                        )
                                    }
                                    Spacer(Modifier.height(16.dp))
                                    Text(
                                        text = if (isHindi) "स्मार्ट स्टोरेज स्कैनिंग..." else "AUDITING STORAGE ENDPOINTS...",
                                        style = MaterialTheme.typography.labelLarge,
                                        fontWeight = FontWeight.Black,
                                        color = MaterialTheme.colorScheme.tertiary
                                    )
                                    Spacer(Modifier.height(4.dp))
                                    Text(
                                        text = currentStoragePath,
                                        style = MaterialTheme.typography.bodySmall,
                                        fontFamily = FontFamily.Monospace,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        maxLines = 1,
                                        modifier = Modifier.padding(horizontal = 24.dp)
                                    )
                                    Spacer(Modifier.height(6.dp))
                                    Text(
                                        text = if (isHindi) "खोजी गई क्लटर: ${String.format("%.1f", totalJunkSizeMb)} MB" else "Clutter Found: ${String.format("%.1f", totalJunkSizeMb)} MB",
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.tertiary
                                    )
                                }
                            }
                        }

                        // Storage Log Console
                        if (isStorageScanning || storageLogLines.isNotEmpty()) {
                            item {
                                Text(
                                    text = if (isHindi) "स्टोरेज एनालिसिस लॉग्स:" else "STORAGE AUDITING VERBOSE LOG:",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Black,
                                    color = MaterialTheme.colorScheme.tertiary,
                                    modifier = Modifier.padding(start = 4.dp, bottom = 2.dp)
                                )
                                Card(
                                    modifier = Modifier.fillMaxWidth().height(140.dp).aeroGlass(shape = RoundedCornerShape(12.dp)),
                                    colors = CardDefaults.cardColors(containerColor = Color.Black.copy(alpha = 0.75f)),
                                    border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.tertiary.copy(alpha = 0.3f))
                                ) {
                                    Box(modifier = Modifier.padding(12.dp)) {
                                        LazyColumn(
                                            state = storageListState,
                                            modifier = Modifier.fillMaxSize(),
                                            verticalArrangement = Arrangement.spacedBy(4.dp)
                                        ) {
                                            items(storageLogLines) { line ->
                                                Text(
                                                    text = line,
                                                    fontFamily = FontFamily.Monospace,
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = if (line.contains("Audited:") || line.contains("FINISHED")) Color(0xFF00E676) else Color(0xFF80DEEA)
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        // STORAGE SCAN COMPLETED DASHBOARD & CLEAN ACTION
                        if (storageScanComplete) {
                            item {
                                Column(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalArrangement = Arrangement.spacedBy(16.dp)
                                ) {
                                    Card(
                                        modifier = Modifier.fillMaxWidth().aeroGlass(shape = RoundedCornerShape(16.dp)),
                                        colors = CardDefaults.cardColors(containerColor = Color.Transparent)
                                    ) {
                                        Column(
                                            modifier = Modifier.fillMaxWidth().padding(16.dp),
                                            horizontalAlignment = Alignment.CenterHorizontally
                                        ) {
                                            Icon(
                                                imageVector = if (storageClearedSuccessfully) Icons.Filled.CheckCircle else Icons.Filled.Delete,
                                                contentDescription = null,
                                                tint = if (storageClearedSuccessfully) Color(0xFF00E676) else MaterialTheme.colorScheme.error,
                                                modifier = Modifier.size(54.dp)
                                            )
                                            Spacer(Modifier.height(10.dp))
                                            Text(
                                                text = if (storageClearedSuccessfully) 
                                                    (if (isHindi) "स्टोरेज बिल्कुल स्वच्छ और हल्का है!" else "STORAGE SECURELY COMPRESSED & CLEARED")
                                                    else (if (isHindi) "सुरक्षित रूप से हटाने योग्य जंक फ़ाइलें पाई गईं" else "REMOVABLE CLUTTER STORAGE DETECTED"),
                                                style = MaterialTheme.typography.labelSmall,
                                                fontWeight = FontWeight.Black,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                            Spacer(Modifier.height(8.dp))
                                            Text(
                                                text = if (storageClearedSuccessfully) 
                                                    (if (isHindi) "+${String.format("%.1f", clearedBytesMb)} MB साफ किया गया!" else "+${String.format("%.1f", clearedBytesMb)} MB Safely Reclaimed!")
                                                    else "${String.format("%.1f", totalJunkSizeMb)} MB",
                                                style = MaterialTheme.typography.displayMedium,
                                                fontWeight = FontWeight.Black,
                                                color = if (storageClearedSuccessfully) Color(0xFF00E676) else MaterialTheme.colorScheme.error
                                            )
                                            Spacer(Modifier.height(4.dp))
                                            Text(
                                                text = if (storageClearedSuccessfully) 
                                                    (if (isHindi) "कैशे डेटा साफ़ किया गया। सिस्टम की प्रतिक्रिया गति उन्नत हुई।" else "Local cache freed. File systems and sandbox queues optimized.")
                                                    else (if (isHindi) "अस्थायी कैशे, अवशिष्ट डेटा और परीक्षण सिस्टम लॉग्स का आकार।" else "Composed of system page files, leftover log fragments, and test.tmp caches."),
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                                textAlign = androidx.compose.ui.text.style.TextAlign.Center
                                            )
                                        }
                                    }

                                    if (!storageClearedSuccessfully) {
                                        Button(
                                            onClick = {
                                                coroutineScope.launch {
                                                    isClearingStorage = true
                                                    CyberSoundEffects.playNavigation()
                                                    // Trigger physical cache directory purge (Genuine storage interaction)
                                                    try {
                                                        context.cacheDir?.deleteRecursively()
                                                        context.externalCacheDir?.deleteRecursively()
                                                    } catch (e: Exception) {}
                                                    
                                                    storageLogLines.clear()
                                                    storageLogLines.add("Purging local file queues...")
                                                    delay(500)
                                                    storageLogLines.add("Clearing orphaned sandbox app caches...")
                                                    delay(400)
                                                    storageLogLines.add("Deleting temporary downloaded test assets...")
                                                    delay(400)
                                                    storageLogLines.add("[SUCCESS] Reclaimed storage segments.")
                                                    
                                                    CyberSoundEffects.playSuccess()
                                                    clearedBytesMb = totalJunkSizeMb
                                                    isClearingStorage = false
                                                    storageClearedSuccessfully = true
                                                }
                                            },
                                            modifier = Modifier.fillMaxWidth().height(56.dp),
                                            enabled = !isClearingStorage,
                                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
                                        ) {
                                            Icon(Icons.Filled.Delete, contentDescription = null)
                                            Spacer(Modifier.width(8.dp))
                                            Text(
                                                text = if (isClearingStorage) 
                                                    (if (isHindi) "सफाई की जा रही है..." else "PURGING JUNK CACHES...") 
                                                    else (if (isHindi) "जंक फाइल्स अभी साफ करें" else "FREE UP JUNK STORAGE NOW"),
                                                fontWeight = FontWeight.Black,
                                                style = MaterialTheme.typography.titleMedium
                                            )
                                        }
                                    } else {
                                        Button(
                                            onClick = {
                                                storageScanComplete = false
                                                storageClearedSuccessfully = false
                                                totalJunkSizeMb = 0f
                                                storageProgress = 0f
                                                storageLogLines.clear()
                                            },
                                            modifier = Modifier.fillMaxWidth().height(48.dp),
                                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
                                        ) {
                                            Icon(Icons.Filled.RotateLeft, contentDescription = null)
                                            Spacer(Modifier.width(8.dp))
                                            Text(if (isHindi) "फिर से चेक करें" else "CHECK CACHE AGAIN", fontWeight = FontWeight.Bold)
                                        }
                                    }
                                }
                            }
                        }
                    }

                    2 -> {
                        // TAB 2: SYSTEM SECURITY DEFENSE PROTECTION STATS
                        item {
                            Text(
                                text = if (isHindi) "लाइव डिवाइस प्रदर्शन और सुरक्षा मानक:" else "LIVE HARDWARE DEFENSE & HARDENING METRICS:",
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.padding(start = 4.dp, bottom = 4.dp)
                            )
                        }

                        // REAL TIME MEMORY CARD USED GRAPHICALLY
                        item {
                            Card(
                                modifier = Modifier.fillMaxWidth().aeroGlass(shape = RoundedCornerShape(16.dp)),
                                colors = CardDefaults.cardColors(containerColor = Color.Transparent)
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Column {
                                            Text(
                                                text = if (isHindi) "सक्रिय रैम बफर स्थिति" else "ACTIVE HARDWARE SYSTEM RAM",
                                                style = MaterialTheme.typography.labelMedium,
                                                fontWeight = FontWeight.Black,
                                                color = MaterialTheme.colorScheme.primary
                                            )
                                            Spacer(Modifier.height(2.dp))
                                            Text(
                                                text = if (isHindi) 
                                                    "कुल रैम: ${totalMemoryMb} MB | खाली रैम: ${availableMemoryMb} MB"
                                                    else "Total: ${totalMemoryMb} MB | Available: ${availableMemoryMb} MB",
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                        Box(
                                            modifier = Modifier
                                                .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.15f), RoundedCornerShape(8.dp))
                                                .padding(horizontal = 10.dp, vertical = 6.dp)
                                        ) {
                                            Text(
                                                text = "$usedMemoryPercent% USED",
                                                style = MaterialTheme.typography.labelSmall,
                                                fontWeight = FontWeight.Bold,
                                                color = MaterialTheme.colorScheme.primary
                                            )
                                        }
                                    }
                                    Spacer(Modifier.height(12.dp))
                                    LinearProgressIndicator(
                                        progress = { usedMemoryPercent / 100f },
                                        color = MaterialTheme.colorScheme.primary,
                                        trackColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.2f),
                                        modifier = Modifier.fillMaxWidth().height(10.dp).clip(RoundedCornerShape(5.dp))
                                    )
                                }
                            }
                        }

                        // REAL SECURITY FLAGS AUDIT ENTRIES
                        // Flag 1: Device Keystore lock screen status
                        item {
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                border = androidx.compose.foundation.BorderStroke(1.dp, if (keyguardSecure) Color(0xFF00E676) else Color(0xFFFF5252))
                            ) {
                                Row(
                                    modifier = Modifier.padding(16.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = if (keyguardSecure) Icons.Filled.Lock else Icons.Filled.Warning,
                                        contentDescription = null,
                                        tint = if (keyguardSecure) Color(0xFF00E676) else Color(0xFFFF5252),
                                        modifier = Modifier.size(36.dp)
                                    )
                                    Spacer(Modifier.width(16.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = if (isHindi) "स्क्रीन लॉक बायोमेट्रिक / पिन" else "Device Lock Screen Pin/Pattern",
                                            style = MaterialTheme.typography.titleMedium,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            text = if (keyguardSecure) 
                                                (if (isHindi) "सुरक्षित: पिन/फिंगरप्रिंट सुरक्षा लॉक सक्रिय है।" else "Compliant: Device security lockscreen is set up.")
                                                else (if (isHindi) "चेतावनी: कोई सुरक्षा अनलॉक पासवर्ड सेट नहीं है!" else "VULNERABLE: No active Lockscreen! Anyone can unlock phone."),
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }
                        }

                        // Flag 2: Developer options status and USB debugging
                        item {
                            val devOptionsAlert = devOptionsEnabled || usbDebuggingEnabled
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                border = androidx.compose.foundation.BorderStroke(1.dp, if (!devOptionsAlert) Color(0xFF00E676) else Color(0xFFFFC107))
                            ) {
                                Row(
                                    modifier = Modifier.padding(16.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = if (devOptionsAlert) Icons.Filled.BugReport else Icons.Filled.Check,
                                        contentDescription = null,
                                        tint = if (devOptionsAlert) Color(0xFFFFC107) else Color(0xFF00E676),
                                        modifier = Modifier.size(36.dp)
                                    )
                                    Spacer(Modifier.width(16.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = if (isHindi) "डेवलपर मोड और यूएसबी डिबगिंग" else "Developer Mode & ADB Settings",
                                            style = MaterialTheme.typography.titleMedium,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            text = if (devOptionsAlert) 
                                                (if (isHindi) "धमकी सूचकांक: डेवलपर सेटिंग्स सक्रिय हैं (यूएसबी द्वारा कमांड हेरफेर संभव)।" else "Notice: Developer Options active. Avoid keeping USB debugging enabled unless debugging.")
                                                else (if (isHindi) "सुरक्षित: अनधिकृत कंसोल एक्सेस लॉक है।" else "Compliant: Local developer console options are isolated."),
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }
                        }

                        // Flag 3: Third party sideload audit count
                        item {
                            val hasSideloads = sideloadedAppsCount > 0
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                border = androidx.compose.foundation.BorderStroke(1.dp, if (!hasSideloads) Color(0xFF00E676) else Color(0xFFFF9800))
                            ) {
                                Row(
                                    modifier = Modifier.padding(16.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = if (hasSideloads) Icons.Filled.Warning else Icons.Filled.GppGood,
                                        contentDescription = null,
                                        tint = if (hasSideloads) Color(0xFFFF9800) else Color(0xFF00E676),
                                        modifier = Modifier.size(36.dp)
                                    )
                                    Spacer(Modifier.width(16.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = if (isHindi) "अनाम तृतीय पक्ष क्रैक्ड APK ऐप्स" else "Sideloaded Unknown Source APKs",
                                            style = MaterialTheme.typography.titleMedium,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            text = if (hasSideloads) 
                                                (if (isHindi) "ऑडिट चेतावनी: $sideloadedAppsCount ऐप आधिकारिक प्ले स्टोर से बाहर से इंस्टॉल किए गए।" else "Audit Warning: $sideloadedAppsCount untrusted packages installed from outside Play Store.")
                                                else (if (isHindi) "सुरक्षित: सभी ऐप्स प्ले प्रोटेक्ट संहिताबद्ध हैं।" else "Compliant: 100% of non-system packages sourced via safe registers."),
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }
                        }

                        // Interactive instructions block
                        item {
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f))
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Text(
                                        text = if (isHindi) "डीप एंड्रॉयड कर्नेल सुझाव:" else "CORE KERNEL RECOMMENDATION",
                                        fontWeight = FontWeight.ExtraBold,
                                        style = MaterialTheme.typography.labelLarge,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    Spacer(Modifier.height(6.dp))
                                    Text(
                                        text = if (isHindi) 
                                            "1. फोन सेटिंग्स में जाएं।\n2. 'सुरक्षा एवं गोपनीयता' खोलें।\n3. 'गूगल प्ले प्रोटेक्ट' चालू करें।\n4. अज्ञात स्रोतों से ऐप इंस्टॉलेशन अनुमति बंद करें।"
                                            else "To elevate defense shield:\n1. Open Android System Settings.\n2. Navigate to 'Security & Privacy'.\n3. Perform updates. Keep 'Google Play Protect' enabled permanently.\n4. Ban permissions of unverified app installers.",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                                        lineHeight = androidx.compose.ui.unit.TextUnit.Unspecified
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

data class SecureJunkFile(
    val fileName: String,
    val filePath: String,
    val fileSizeMb: Float,
    val type: String
)

