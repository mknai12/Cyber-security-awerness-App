package com.example.ui

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.clickable
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.data.AppData
import com.example.data.Localization


@Composable
fun PreventionScreen(navController: NavController) {
    val context = LocalContext.current
    val translatedTitle = Localization.get("Prevention Tips")
    
    SimpleTopBar(
        title = translatedTitle,
        navController = navController,
        actions = {
            IconButton(onClick = {
                val shareBody = """
                    🛡️ *Cyber Security Best Practices & Prevention Tips* 🛡️
                    
                    ${AppData.preventionTips.mapIndexed { index, tip -> "${index + 1}. ${Localization.get(tip)}" }.joinToString("\n")}
                    
                    👉 *Stay alert, stay secure!* Shared via Cyber Fraud Awareness App.
                """.trimIndent()
                val intent = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_SUBJECT, "Cyber Security Prevention Tips")
                    putExtra(Intent.EXTRA_TEXT, shareBody)
                }
                context.startActivity(Intent.createChooser(intent, "Share Tips Via"))
            }) {
                Icon(Icons.Filled.Share, contentDescription = "Share All Tips", tint = MaterialTheme.colorScheme.primary)
            }
        }
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding).padding(16.dp)) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth().padding(bottom = 24.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF06D6A0).copy(alpha = 0.2f)),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp).fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            Icons.Filled.VerifiedUser,
                            contentDescription = null,
                            tint = Color(0xFF06D6A0),
                            modifier = Modifier.size(80.dp)
                        )
                        Spacer(Modifier.height(16.dp))
                        Text(
                            text = Localization.get("Your First Line of Defense"),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF007A5E)
                        )
                    }
                }
            }
            items(AppData.preventionTips) { tip ->
                Card(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = Color(0xFF06D6A0), modifier = Modifier.size(32.dp))
                        Spacer(Modifier.width(16.dp))
                        Text(Localization.get(tip), style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurface)
                    }
                }
            }
        }
    }
}

@Composable
fun StoriesScreen(navController: NavController) {
    val context = LocalContext.current
    SimpleTopBar(Localization.get("Real Fraud Stories"), navController) { padding ->
        LazyColumn(modifier = Modifier.padding(padding).padding(16.dp)) {
            items(AppData.stories) { storyOriginal ->
                val story = Localization.translateStory(storyOriginal)
                Card(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(story.title, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(4.dp))
                        Text(story.summary, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant, fontWeight = FontWeight.SemiBold)
                        Spacer(Modifier.height(8.dp))
                        Text(story.detailedStory, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Spacer(Modifier.height(12.dp))
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                            TextButton(
                                onClick = {
                                    val shareBody = """
                                        📖 *Real Cyber Fraud Case Study: ${story.title}*
                                        
                                        *Summary:*
                                        ${story.summary}
                                        
                                        *Detailed Story:*
                                        ${story.detailedStory}
                                        
                                        ⚠️ *Don't be the next victim! Know how scammers exploit.* Shared via Cyber Fraud Awareness App.
                                    """.trimIndent()
                                    val intent = Intent(Intent.ACTION_SEND).apply {
                                        type = "text/plain"
                                        putExtra(Intent.EXTRA_SUBJECT, "Cyber Fraud Case Study: ${story.title}")
                                        putExtra(Intent.EXTRA_TEXT, shareBody)
                                    }
                                    context.startActivity(Intent.createChooser(intent, "Share Story Via"))
                                }
                            ) {
                                Icon(Icons.Filled.Share, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(8.dp))
                                Text(Localization.get("Share Story"))
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun EmergencyScreen(navController: NavController) {
    val context = LocalContext.current
    val isHindi = com.example.data.UserSettings.isHindiState.value
    
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = if (isHindi) {
        listOf("तत्काल कदम", "बैंक डायरेक्टरी", "सरकारी पोर्टल")
    } else {
        listOf("Immediate Steps", "Bank Directory", "Govt Portals")
    }

    SimpleTopBar(Localization.get("Emergency Help"), navController) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            // Tab Selector to easily navigate during anxiety
            TabRow(
                selectedTabIndex = selectedTab,
                containerColor = MaterialTheme.colorScheme.surfaceColorAtElevation(1.dp),
                contentColor = MaterialTheme.colorScheme.primary,
                modifier = Modifier.fillMaxWidth().testTag("emergency_tabs")
            ) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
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

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .weight(1f)
                    .padding(16.dp)
            ) {
                when (selectedTab) {
                    0 -> ImmediateStepsTab(isHindi)
                    1 -> BankDirectoryTab(context, isHindi)
                    2 -> GovPortalsTab(context, isHindi)
                }
            }
        }
    }
}

@Composable
fun ImmediateStepsTab(isHindi: Boolean) {
    val steps = remember(isHindi) {
        if (isHindi) {
            listOf(
                EmergencyStep(
                    title = "1. इंटरनेट तुरंत बंद करें",
                    description = "मैलवेयर/स्पाइवेयर को दूरस्थ नियंत्रण करने या डेटा अपलोड करने से रोकने के लिए वाई-फाई और मोबाइल डेटा बंद कर दें।",
                    icon = Icons.Filled.WifiOff,
                    color = Color(0xFFE53E3E)
                ),
                EmergencyStep(
                    title = "2. बैंक खातों को फ्रीज करें",
                    description = "अपने पंजीकृत बैंक को तुरंत फोन कर क्रेडिट/डेबिट कार्ड ब्लॉक करें और नेटबैंकिंग पहुंच रोकें। (बैंक डायरेक्टरी टैब का उपयोग करें)।",
                    icon = Icons.Filled.Block,
                    color = Color(0xFFED8936)
                ),
                EmergencyStep(
                    title = "3. लॉगिन पासवर्ड बदलें",
                    description = "किसी सुरक्षित/भिन्न डिवाइस का उपयोग करके अपने प्राथमिक ईमेल, वित्तीय ऐप्स और सोशल खातों के पासवर्ड तुरंत बदलें।",
                    icon = Icons.Filled.Lock,
                    color = Color(0xFF3182CE)
                ),
                EmergencyStep(
                    title = "4. सबूत सहेजें और शिकायत करें",
                    description = "धोखेबाजों से चैट, भुगतान रसीदें, संदिग्ध यूआरएल और संदेशों के स्क्रीनशॉट सुरक्षित रखें। फिर राष्ट्रीय शिकायत दर्ज करें।",
                    icon = Icons.Filled.History,
                    color = Color(0xFF0F978F)
                )
            )
        } else {
            listOf(
                EmergencyStep(
                    title = "1. Disconnect Immediately",
                    description = "Turn off WiFi and Mobile Data immediately to sever connection to any remote hacker command, Trojan, or spyware.",
                    icon = Icons.Filled.WifiOff,
                    color = Color(0xFFE53E3E)
                ),
                EmergencyStep(
                    title = "2. Freeze Financial Assets",
                    description = "Contact your banks, card issuers, and UPI providers instantly to freeze online services and cancel compromises. (Use the Bank tab).",
                    icon = Icons.Filled.Block,
                    color = Color(0xFFED8936)
                ),
                EmergencyStep(
                    title = "3. Reset Login Credentials",
                    description = "Use a clean, safe device to reset all critical passwords of email managers, social handles, and payment portals.",
                    icon = Icons.Filled.Lock,
                    color = Color(0xFF3182CE)
                ),
                EmergencyStep(
                    title = "4. Record Evidence & Report",
                    description = "Preserve transaction IDs, WhatsApp chat screenshots, transaction emails, fake numbers, and log complaints.",
                    icon = Icons.Filled.History,
                    color = Color(0xFF0F978F)
                )
            )
        }
    }

    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        item {
            Text(
                text = if (isHindi) "आपातकालीन सुरक्षा गाइड" else "Emergency Defense Checklist",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = if (isHindi) 
                    "यदि आपको संदेह है कि कंप्यूटर, बैंक या मोबाइल हैक हो गया है, तो तुरंत नीचे दिए गए सभी सुरक्षा कदमों को पूरा करें।" 
                    else "Keep calm. Complete these security checkpoints immediately to prevent further damage.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.secondary
            )
            Spacer(modifier = Modifier.height(16.dp))
        }

        items(steps) { step ->
            var checked by remember { mutableStateOf(false) }
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { checked = !checked },
                colors = CardDefaults.cardColors(
                    containerColor = if (checked) step.color.copy(alpha = 0.08f) else MaterialTheme.colorScheme.surface
                ),
                border = androidx.compose.foundation.BorderStroke(
                    width = if (checked) 2.dp else 1.dp,
                    color = if (checked) step.color else MaterialTheme.colorScheme.outlineVariant
                )
            ) {
                Row(
                    modifier = Modifier
                        .padding(16.dp)
                        .fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Checkbox(
                        checked = checked,
                        onCheckedChange = { checked = it },
                        colors = CheckboxDefaults.colors(checkedColor = step.color)
                    )

                    Icon(
                        imageVector = step.icon,
                        contentDescription = step.title,
                        tint = step.color,
                        modifier = Modifier.size(36.dp)
                    )

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = step.title,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = if (checked) step.color else MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = step.description,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

data class EmergencyStep(
    val title: String,
    val description: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector,
    val color: Color
)

@Composable
fun BankDirectoryTab(context: android.content.Context, isHindi: Boolean) {
    val searchPlaceholder = if (isHindi) "बैंक या वॉलेट खोजें..." else "Search bank or wallet..."
    var searchQuery by remember { mutableStateOf("") }

    val bankHelplines = remember {
        listOf(
            BankContact("State Bank of India (SBI)", "18001234", "sbi.co.in", Color(0xFF1E88E5)),
            BankContact("HDFC Bank", "18001600", "hdfcbank.com", Color(0xFF0D47A1)),
            BankContact("ICICI Bank", "18002003344", "icicibank.com", Color(0xFFE65100)),
            BankContact("Axis Bank", "18604195555", "axisbank.com", Color(0xFF880E4F)),
            BankContact("Punjab National Bank (PNB)", "18001802222", "pnbindia.in", Color(0xFFB71C1C)),
            BankContact("Canara Bank", "18004250018", "canarabank.com", Color(0xFF00ACC1)),
            BankContact("Bank of Baroda", "18002584455", "bankofbaroda.in", Color(0xFFF4511E)),
            BankContact("Google Pay UPI Support", "18004190157", "support.google.com/pay", Color(0xFF34A853)),
            BankContact("PhonePe Wallet Hotline", "08068727374", "phonepe.com", Color(0xFF5E35B1)),
            BankContact("Paytm Payments Bank Support", "01203888388", "paytmbank.com", Color(0xFF0029FF))
        )
    }

    val filteredContacts = remember(searchQuery) {
        if (searchQuery.trim().isEmpty()) {
            bankHelplines
        } else {
            bankHelplines.filter { 
                it.name.contains(searchQuery, ignoreCase = true) || 
                it.url.contains(searchQuery, ignoreCase = true)
            }
        }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        TextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            placeholder = { Text(searchPlaceholder) },
            leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
            trailingIcon = if (searchQuery.isNotEmpty()) {
                {
                    IconButton(onClick = { searchQuery = "" }) {
                        Icon(Icons.Filled.Close, contentDescription = "Clear")
                    }
                }
            } else null,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
                .testTag("bank_search_input"),
            singleLine = true,
            colors = TextFieldDefaults.colors(
                focusedContainerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                unfocusedContainerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f)
            )
        )

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text(
                    text = if (isHindi) "बैंक एवं वॉलेट हेल्पलाइन डायरेक्टरी" else "Bank & Wallet Helplines",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = if (isHindi) 
                        "अवैध लेनदेन की रिपोर्ट करने और खोई हुई संचित निधि को सुरक्षित रोकने के लिए सीधे अपने बैंक या वॉलेट प्रदाता को डायल करें।" 
                        else "Report unauthorized transactions directly. Call instantly to freeze accounts and block stolen cards.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.secondary
                )
                Spacer(modifier = Modifier.height(12.dp))
            }

            if (filteredContacts.isEmpty()) {
                item {
                    Box(modifier = Modifier.fillMaxWidth().padding(32.dp), contentAlignment = Alignment.Center) {
                        Text(
                            text = if (isHindi) "कोई भी बैंक नहीं मिला।" else "No banks found matching query.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.error
                        )
                    }
                }
            } else {
                items(filteredContacts) { bank ->
                    Card(
                        modifier = Modifier.fillMaxWidth().testTag("bank_item_${bank.number}"),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Row(
                            modifier = Modifier
                                .padding(16.dp)
                                .fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(48.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(bank.themeColor.copy(alpha = 0.15f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.AccountBalance,
                                    contentDescription = null,
                                    tint = bank.themeColor,
                                    modifier = Modifier.size(28.dp)
                                )
                            }

                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = bank.name,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = "Tel: ${bank.number}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.Medium,
                                    color = bank.themeColor
                                )
                                Text(
                                    text = bank.url,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.outline
                                )
                            }

                            IconButton(
                                onClick = {
                                    val intent = Intent(Intent.ACTION_DIAL).apply {
                                        data = Uri.parse("tel:${bank.number}")
                                    }
                                    context.startActivity(intent)
                                },
                                modifier = Modifier
                                    .background(bank.themeColor, RoundedCornerShape(12.dp))
                                    .size(44.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Call,
                                    contentDescription = "Call Toll-Free Number",
                                    tint = Color.White
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

data class BankContact(
    val name: String,
    val number: String,
    val url: String,
    val themeColor: Color
)

@Composable
fun GovPortalsTab(context: android.content.Context, isHindi: Boolean) {
    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        item {
            Text(
                text = if (isHindi) "सरकारी साइबर अपराध रिपोर्टिंग एजेंसियां" else "Government Cyber Crime Reporting",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = if (isHindi) 
                    "आधिकारिक आपराधिक शिकायतें और सरकारी रिपोर्टिंग फॉर्म ऑनलाइन जमा करने के लिए इनका उपयोग करें।" 
                    else "File formal reports with official legal bodies to pursue tracking, recovery, and criminal blocklisting.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.secondary
            )
            Spacer(modifier = Modifier.height(8.dp))
        }

        // Highlight National Helpline 1930
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer),
                border = androidx.compose.foundation.BorderStroke(2.dp, MaterialTheme.colorScheme.error)
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Phone,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.error,
                            modifier = Modifier.size(36.dp)
                        )
                        Column {
                            Text(
                                text = if (isHindi) "राष्ट्रीय साइबर अपराध हेल्पलाइन" else "National Cyber Crime Helpline",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onErrorContainer
                            )
                            Text(
                                text = if (isHindi) "त्वरित टेलीफोन सहायता टोल-फ्री" else "Active National Emergency Helpline",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onErrorContainer.copy(alpha = 0.8f)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "1930",
                        style = MaterialTheme.typography.displayMedium,
                        fontWeight = FontWeight.ExtraBold,
                        color = MaterialTheme.colorScheme.error
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Button(
                        onClick = {
                            val intent = Intent(Intent.ACTION_DIAL).apply { data = Uri.parse("tel:1930") }
                            context.startActivity(intent)
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                    ) {
                        Icon(Icons.Filled.Call, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(if (isHindi) "अभी डायल करें" else "Call Helpline 1930")
                    }
                }
            }
        }

        // Cyber Crime Portal link
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Public,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(32.dp)
                        )
                        Column {
                            Text(
                                text = if (isHindi) "राष्ट्रीय वेब शिकायत मंच" else "National Cyber Crime Portal",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.ExtraBold
                            )
                            Text(
                                text = "cybercrime.gov.in",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.outline
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = if (isHindi) 
                            "आधिकारिक सरकारी पोर्टल जहां आप डिजिटल चोरी, जबरन वसूली धमकियों, वायरल फोटो, और गंभीर धोखाधड़ी मामलों में ऑनलाइन एफआईआर दर्ज कर सकते हैं।" 
                            else "The official central platform of the Ministry of Home Affairs. File complaints, submit evidence files, and track progress.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Button(
                        onClick = {
                            val intent = Intent(Intent.ACTION_VIEW).apply { data = Uri.parse("https://cybercrime.gov.in") }
                            context.startActivity(intent)
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                    ) {
                        Text(if (isHindi) "वेबसाइट पर जाएं" else "Visit Website Portal")
                    }
                }
            }
        }

        // CEIR Lost device block link
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Smartphone,
                            contentDescription = null,
                            tint = Color(0xFF673AB7),
                            modifier = Modifier.size(32.dp)
                        )
                        Column {
                            Text(
                                text = if (isHindi) "सीईआईआर मोबाइल ब्लॉकिंग पोर्टल" else "CEIR Lost Phone Portal",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.ExtraBold
                            )
                            Text(
                                text = "ceir.gov.in",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.outline
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = if (isHindi) 
                            "गुम/चोरी हुए मोबाइल फोन को देशभर में ब्लॉक, ट्रैक और पुनः अनब्लॉक करने के लिए दूरसंचार विभाग का आधिकारिक मंच।" 
                            else "The Central Equipment Identity Register (DoT) allows citizens to block and locate lost or stolen cellular devices nationwide.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Button(
                        onClick = {
                            val intent = Intent(Intent.ACTION_VIEW).apply { data = Uri.parse("https://ceir.gov.in") }
                            context.startActivity(intent)
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF673AB7)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                    ) {
                        Text(if (isHindi) "वेबसाइट खोलें" else "Open CEIR Portal")
                    }
                }
            }
        }
    }
}

@Composable
fun NewsScreen(navController: NavController) {
    val context = LocalContext.current
    var newsList by remember { mutableStateOf<List<com.example.data.NewsItem>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    val isHindi = com.example.data.UserSettings.isHindiState.value

    LaunchedEffect(Unit) {
        kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
            try {
                val url = java.net.URL("https://thehackernews.com/feeds/posts/default?alt=json")
                val connection = url.openConnection() as java.net.HttpURLConnection
                connection.requestMethod = "GET"
                connection.connectTimeout = 5000
                connection.readTimeout = 5000
                
                if (connection.responseCode == 200) {
                    val stream = connection.inputStream
                    val reader = java.io.BufferedReader(java.io.InputStreamReader(stream))
                    val response = java.lang.StringBuilder()
                    var line: String?
                    while (reader.readLine().also { line = it } != null) {
                        response.append(line)
                    }
                    reader.close()
                    
                    val jsonResponse = org.json.JSONObject(response.toString())
                    val feed = jsonResponse.optJSONObject("feed")
                    val entries = feed?.optJSONArray("entry") ?: org.json.JSONArray()
                    
                    val fetchedNews = mutableListOf<com.example.data.NewsItem>()
                    for (i in 0 until minOf(entries.length(), 25)) {
                        val entry = entries.optJSONObject(i) ?: continue
                        val title = entry.optJSONObject("title")?.optString("\$t") ?: "No Title"
                        val published = entry.optJSONObject("published")?.optString("\$t") ?: ""
                        val dateString = if (published.length >= 10) published.substring(0, 10) else published
                        
                        var linkUrl = "https://thehackernews.com"
                        val links = entry.optJSONArray("link")
                        if (links != null) {
                            for (j in 0 until links.length()) {
                                val linkObj = links.optJSONObject(j)
                                if (linkObj?.optString("rel") == "alternate") {
                                    linkUrl = linkObj.optString("href")
                                    break
                                }
                            }
                        }
                        
                        val summaryTextFull = entry.optJSONObject("summary")?.optString("\$t") ?: "Click to read more..."
                        val summaryText = if (summaryTextFull.length > 200) summaryTextFull.substring(0, 197) + "..." else summaryTextFull
                        
                        fetchedNews.add(
                            com.example.data.NewsItem(
                                title = title,
                                date = dateString,
                                summary = summaryText.replace("\n", " ").trim(),
                                link = linkUrl
                            )
                        )
                    }
                    
                    kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.Main) {
                        if (fetchedNews.isNotEmpty()) {
                            newsList = fetchedNews
                        } else {
                            newsList = AppData.news
                        }
                        isLoading = false
                    }
                } else {
                    kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.Main) {
                        newsList = AppData.news
                        isLoading = false
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
                kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.Main) {
                    newsList = AppData.news // Fallback to offline data
                    isLoading = false
                }
            }
        }
    }

    SimpleTopBar(if (isHindi) "साइबर समाचार" else "Cyber News", navController) { padding ->
        if (isLoading) {
            Box(modifier = Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else {
            LazyColumn(modifier = Modifier.padding(padding).padding(16.dp)) {
                items(newsList) { itemOriginal ->
                    val item = Localization.translateNews(itemOriginal)
                    Card(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(item.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                            Spacer(Modifier.height(4.dp))
                            Text(item.date, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.secondary)
                            Spacer(Modifier.height(8.dp))
                            Text(item.summary, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface)
                            Spacer(Modifier.height(8.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                TextButton(onClick = {
                                    val url = item.link ?: "https://cybercrime.gov.in"
                                    val intent = Intent(Intent.ACTION_VIEW).apply { data = Uri.parse(url) }
                                    context.startActivity(intent)
                                }) {
                                    Text(if (isHindi) "पूरी खबर पढ़ें" else "Read Full News")
                                }
                                IconButton(onClick = {
                                    val shareBody = """
                                        📰 *Cyber Security Alert: ${item.title}* (${item.date})
                                        
                                        ${item.summary}
                                        
                                        🔗 Read more: ${item.link ?: "https://cybercrime.gov.in"}
                                        Shared via Cyber Fraud Awareness App.
                                     """.trimIndent()
                                    val intent = Intent(Intent.ACTION_SEND).apply {
                                        type = "text/plain"
                                        putExtra(Intent.EXTRA_SUBJECT, "Cyber Alert: ${item.title}")
                                        putExtra(Intent.EXTRA_TEXT, shareBody)
                                    }
                                    context.startActivity(Intent.createChooser(intent, "Share News Via"))
                                }) {
                                    Icon(Icons.Filled.Share, contentDescription = "Share News", tint = MaterialTheme.colorScheme.primary)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun AboutScreen(navController: NavController) {
    val context = androidx.compose.ui.platform.LocalContext.current
    SimpleTopBar(Localization.get("About App"), navController) { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp).fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
            Spacer(Modifier.height(32.dp))
            Icon(Icons.Filled.Fingerprint, contentDescription = null, modifier = Modifier.size(80.dp), tint = MaterialTheme.colorScheme.primary)
            Spacer(Modifier.height(16.dp))
            Text(Localization.get("Cyber Fraud Awareness"), style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
            Text("Version 1.0", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.secondary)
            Spacer(Modifier.height(24.dp))
            Text(
                text = Localization.get("This application is designed to spread awareness about latest cyber frauds, online scams, and provide prevention tips."),
                textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                color = MaterialTheme.colorScheme.onBackground,
                style = MaterialTheme.typography.bodyLarge
            )
            Spacer(Modifier.height(48.dp))
            
            Text("Development by", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.secondary)
            Text("Mukesh Nirala", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("(Cybersecurity Expert)", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.secondary)
            
            Spacer(Modifier.height(32.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                Button(onClick = {
                    val intent = android.content.Intent(android.content.Intent.ACTION_VIEW, android.net.Uri.parse("https://whatsapp.com/channel/0029VbBrh6UEKyZC7XgLrG0y"))
                    context.startActivity(intent)
                }) {
                    Text("WhatsApp Channel")
                }
                Button(onClick = {
                    val intent = android.content.Intent(android.content.Intent.ACTION_VIEW, android.net.Uri.parse("https://www.instagram.com/cyberfroud_awerness_ambikapur?igsh=MWNidzJveGw4a25iZA=="))
                    context.startActivity(intent)
                }) {
                    Text("Instagram")
                }
            }
            
            Spacer(Modifier.height(48.dp))
            Text(Localization.get("Stay Alert, Stay Secure"), style = MaterialTheme.typography.titleMedium, fontStyle = androidx.compose.ui.text.font.FontStyle.Italic, color = MaterialTheme.colorScheme.secondary)
        }
    }
}
