package com.example.ui

import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.data.UserSettings

data class AndroidSecretCode(
    val code: String,
    val titleEn: String,
    val titleHi: String,
    val descEn: String,
    val descHi: String,
    val isCriticalSecurity: Boolean = false
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SecretCodesScreen(navController: NavController) {
    val context = LocalContext.current
    val clipboardManager = LocalClipboardManager.current
    val isHindi = UserSettings.isHindiState.value

    var searchQuery by remember { mutableStateOf("") }
    var selectedCategoryTab by remember { mutableStateOf(0) }

    val categoriesEn = listOf("Security & Anti-Spy", "Diagnostics & System", "Hardware Test", "Developer Codes")
    val categoriesHi = listOf("सुरक्षा और एंटी-जासूसी", "सॉफ्टवेयर और डायग्नोस्टिक्स", "हार्डवेयर टेस्ट", "डेवलपर कोड्स")

    val securityCodes = listOf(
        AndroidSecretCode(
            code = "*#21#",
            titleEn = "Call/SMS Forwarding Status",
            titleHi = "कॉल/एसएमएस फॉरवर्डिंग स्थिति",
            descEn = "Checks if your calls, SMS, or data are being forwarded to another number. Extremely useful to detect secret spying or OTP interception by scammers.",
            descHi = "जांचता है कि क्या आपके कॉल, एसएमएस या डेटा किसी अन्य नंबर पर फॉरवर्ड किए जा रहे हैं। स्कैमर्स द्वारा गुप्त जासूसी या ओटीपी अवरोधन का पता लगाने के लिए अत्यंत उपयोगी।",
            isCriticalSecurity = true
        ),
        AndroidSecretCode(
            code = "##002#",
            titleEn = "Erase & Stop All Forwarding",
            titleHi = "सभी फॉरवर्डिंग मिटाएं और रोकें",
            descEn = "Dials a network command to instantly erase and disable all active call forwarding, conditional routing, and SMS redirects. Use this immediately if you suspect your OTPs are being intercepted.",
            descHi = "सभी सक्रिय कॉल फॉरवर्डिंग, सशर्त रूटिंग और एसएमएस रीडायरेक्ट को तुरंत मिटाने और निष्क्रिय करने के लिए एक नेटवर्क कमांड डायल करता है। यदि आपको संदेह है कि आपके ओटीपी चोरी हो रहे हैं तो तुरंत इसका उपयोग करें।",
            isCriticalSecurity = true
        ),
        AndroidSecretCode(
            code = "*#62#",
            titleEn = "Unreachable Routing Query",
            titleHi = "पहुंच से बाहर रूटिंग क्वेरी",
            descEn = "Identifies the specific destination number where calls are routed when your device is unreachable or powered off. Useful to check if standard voice mail has been tampered with.",
            descHi = "उस विशिष्ट नंबर की पहचान करता है जहां आपके फोन के पहुंच से बाहर या बंद होने पर कॉल रूट की जाती हैं। यह जांचने में उपयोगी है कि क्या सामान्य वॉइस मेल से छेड़छाड़ की गई है।",
            isCriticalSecurity = true
        ),
        AndroidSecretCode(
            code = "*#61#",
            titleEn = "Unanswered Call Forwarding Check",
            titleHi = "अनुत्तरित कॉल फॉरवर्डिंग जांच",
            descEn = "Shows forwarding rules for unanswered incoming calls. Scammers sometimes configure brief rings to trigger redirects to their own mailboxes.",
            descHi = "अनुत्तरित आने वाली कॉलों के लिए फॉरवर्डिंग नियम दिखाता है। स्कैमर्स कभी-कभी अपने स्वयं के मेलबॉक्सों पर कॉल ट्रांसफर करने के लिए संक्षिप्त रिंग सेट कर देते हैं।",
            isCriticalSecurity = true
        ),
        AndroidSecretCode(
            code = "*#06#",
            titleEn = "Display Device IMEI Numbers",
            titleHi = "डिवाइस IMEI नंबर प्रदर्शित करें",
            descEn = "Instantly brings up the Unique International Mobile Equipment Identity. Very critical to note down; required by cyber police and central CEIR portals to track/block stolen phones.",
            descHi = "तुरंत अद्वितीय अंतर्राष्ट्रीय मोबाइल उपकरण पहचान संख्या (IMEI) दिखाता है। इसे लिख कर रखना बहुत महत्वपूर्ण है; चोरी हुए फोन को ट्रैक/ब्लॉक करने के लिए पुलिस और सरकारी CEIR पोर्टल पर इसकी आवश्यकता होती है।"
        ),
        AndroidSecretCode(
            code = "*#07#",
            titleEn = "Check Device SAR Radiation Limit",
            titleHi = "डिवाइस एसएआर (SAR) विकिरण सीमा जांच",
            descEn = "Shows the Specific Absorption Rate value of the device. Ensures your mobile adheres to safe emission standards (should strictly be under 1.6 W/Kg in India).",
            descHi = "डिवाइस की विशिष्ट अवशोषण दर (SAR) मूल्य दिखाता है। यह सुनिश्चित करता है कि आपका मोबाइल सुरक्षित उत्सर्जन मानकों का पालन करता है (भारत में कड़ाई से 1.6 W/Kg के तहत होना चाहिए)।"
        )
    )

    val diagnosticCodes = listOf(
        AndroidSecretCode(
            code = "*#*#4636#*#*",
            titleEn = "Android Advanced Testing Menu",
            titleHi = "एंड्रॉइड उन्नत परीक्षण मेनू",
            descEn = "Provides deep diagnostic screens covering current cellular network, real-time signal strength, precise battery health & temperature, WiFi credentials, and granular app launch history.",
            descHi = "वर्तमान सेलुलर नेटवर्क, रीयल-टाइम सिग्नल शक्ति, सटीक बैटरी स्वास्थ्य और तापमान, वाईफाई क्रेडेंशियल और ऐप लॉन्च इतिहास को कवर करने वाली गहरी डायग्नोस्टिक स्क्रीन प्रदान करता है।"
        ),
        AndroidSecretCode(
            code = "*#*#426#*#*",
            titleEn = "Google Play Services Diagnostics",
            titleHi = "गूगल प्ले सर्विसेज डायग्नोस्टिक्स",
            descEn = "Displays real-time diagnostic logs of connection metrics and heartbeat flags with the Google Play Cloud Services. Useful for debugging push notifications.",
            descHi = "गूगल प्ले क्लाउड सर्विसेज के साथ कनेक्शन मेट्रिक्स और दिल की धड़कन (heartbeat) झंडे के वास्तविक समय के नैदानिक लॉग प्रदर्शित करता है। पुश नोटिफिकेशन समस्याओं को डिबग करने के लिए उपयोगी।"
        ),
        AndroidSecretCode(
            code = "*#*#225#*#*",
            titleEn = "Calendar Internal Sync Storage",
            titleHi = "कैलेंडर आंतरिक सिंक स्टोरेज",
            descEn = "Displays local database records and totals of synchronized calendar actions, meetings, and holiday lists registered on email profiles.",
            descHi = "ईमेल प्रोफाइल पर पंजीकृत सिंक कैलेंडर क्रियाओं, बैठकों और छुट्टियों की सूचियों के स्थानीय डेटाबेस रिकॉर्ड और योग प्रदर्शित करता है।"
        ),
        AndroidSecretCode(
            code = "*#*#3264#*#*",
            titleEn = "RAM Hardware Version Check",
            titleHi = "रैम हार्डवेयर संस्करण जांच",
            descEn = "Access hardware-level RAM memory board version and diagnostic identifier codes allocated during factory manufacturing.",
            descHi = "फैक्ट्री निर्माण के दौरान आवंटित हार्डवेयर-स्तरीय रैम मेमोरी बोर्ड संस्करण और नैदानिक पहचानकर्ता कोड तक पहुंचें।"
        ),
        AndroidSecretCode(
            code = "*#12580*369#",
            titleEn = "OS Build, RF, and Hardware Revision",
            titleHi = "ओएस बिल्ड, आरएफ, और हार्डवेयर संशोधन",
            descEn = "Displays comprehensive raw data about the exact manufacturer build date, RF frequency board specifications, and motherboard revisions.",
            descHi = "सटीक निर्माता निर्माण तिथि, आरएफ आवृत्ति बोर्ड विनिर्देशों और मदरबोर्ड संशोधनों के बारे में व्यापक डेटा प्रदर्शित करता।"
        )
    )

    val hardwareCodes = listOf(
        AndroidSecretCode(
            code = "*#*#0*#*#*",
            titleEn = "LCD Color & Pixel Test Menu",
            titleHi = "एलसीडी रंग और पिक्सेल परीक्षण मेनू",
            descEn = "Launches dedicated screens to scan for screen discoloration, dead pixels, and RGB calibration correctness.",
            descHi = "स्क्रीन के फीके पड़ने, मृत पिक्सेल (dead pixels) और RGB अंशांकन शुद्धता के लिए विशेष स्क्रीन लॉन्च करता है।"
        ),
        AndroidSecretCode(
            code = "*#*#2664#*#*",
            titleEn = "Touchscreen Diagnostic Scan",
            titleHi = "टचस्क्रीन डायग्नोस्टिक स्कैन",
            descEn = "Opens a drawing canvas to test the touch sensitivity and screen responsiveness on all edges. Great for checking damaged panel spots.",
            descHi = "सभी कोनों पर स्पर्श संवेदनशीलता और प्रतिक्रिया का परीक्षण करने के लिए एक ड्राइंग कैनवास खोलता है। क्षतिग्रस्त या खराब स्क्रीन पैनल क्षेत्रों की जांच के लिए बढ़िया।"
        ),
        AndroidSecretCode(
            code = "*#*#0588#*#*",
            titleEn = "Proximity Sensor Evaluation",
            titleHi = "प्रॉक्सिमिटी सेंसर मूल्यांकन",
            descEn = "Dials internal diagnostics to test physical proximity sensors, useful for identifying why the screen is turning off during voice calls.",
            descHi = "भौतिक निकटता सेंसर का परीक्षण करने के लिए नैदानिक मोड खोलता है, यह पहचानने के लिए कि वॉयस कॉल के दौरान स्क्रीन क्यों बंद / चालू हो जा रही है।"
        ),
        AndroidSecretCode(
            code = "*#*#0842#*#*",
            titleEn = "Vibration Monitor & Backlight Regulator",
            titleHi = "कंपन मॉनिटर और बैकलाइट रेगुलेटर",
            descEn = "Conducts active diagnostic feedback loops on structural vibration physical motors and maximum backlight voltage.",
            descHi = "भौतिक कंपन मोटर्स और स्क्रीन की अधिकतम बैकलाइट वोल्टेज पर सक्रिय नैदानिक फीडबैक परीक्षण आयोजित करता है।"
        ),
        AndroidSecretCode(
            code = "*#*#232339#*#*",
            titleEn = "WiFi Hardware Signal Benchmark",
            titleHi = "वाईफाई हार्डवेयर सिग्नल बेंचमार्क",
            descEn = "Triggers real-time testing of internal wireless antenna circuits to verify optimal power levels, speed indices, and transceiver health.",
            descHi = "इष्टतम पावर स्तरों, गति सूचकांकों और ट्रांसीवर स्वास्थ्य को सत्यापित करने के लिए आंतरिक वाईफाई एंटीना सर्किट के परीक्षण को ट्रिगर करता है।"
        )
    )

    val developerCodes = listOf(
        AndroidSecretCode(
            code = "*#*#34971539#*#*",
            titleEn = "Camera Sensor Module Firmware",
            titleHi = "कैमरा सेंसर मॉड्यूल फ़र्मवेयर",
            descEn = "Launches developer menu showing detailed optical lens specs, image signal processor info, and direct camera controller parameters.",
            descHi = "डेवलपर मेनू लॉन्च करता है जिसमें विस्तृत लेंस चश्मा, छवि सिग्नल प्रोसेसर की जानकारी और डायरेक्ट कैमरा नियंत्रक डेटा होते हैं।"
        ),
        AndroidSecretCode(
            code = "*#*#1111#*#*",
            titleEn = "FTA Software Revision Status",
            titleHi = "एफटीए सॉफ्टवेयर संशोधन स्थिति",
            descEn = "Inspect Free-To-Air modem and software protocol revisions compiled specifically for mobile transceiver basebands.",
            descHi = "मोबाइल ट्रांसीवर बेसबैंड के लिए संकलित बेसबैंड सॉफ्टवेयर ड्राइवर और प्रोटोकॉल संशोधनों का निरीक्षण करें।"
        ),
        AndroidSecretCode(
            code = "*#*#2222#*#*",
            titleEn = "FTA Hardware Schematic Info",
            titleHi = "एफटीए हार्डवेयर योजनाबद्ध जानकारी",
            descEn = "Allows viewing internal circuit board FTA revision markers of system chips that handle cellular standard radios.",
            descHi = "सक्रिय सेलुलर रेडियो संचार को संभालने वाले सिस्टम चिप्स के आंतरिक सर्किट बोर्ड एफटीए संशोधन चिह्नों को देखने की अनुमति देता है।"
        ),
        AndroidSecretCode(
            code = "*#*#44336#*#*",
            titleEn = "Full OS Build & Changelist Details",
            titleHi = "पूर्ण ओएस बिल्ड और चेंजलिस्ट विवरण",
            descEn = "Displays absolute parameters including compile time, stock kernel properties, bootloader identifiers, and manufacturer changelists.",
            descHi = "संकलन समय, स्टॉक कर्नेल गुण, बूटलोडर पहचानकर्ता और निर्माता चेंजलिस्ट सहित सटीक ओएस मापदंड प्रदर्शित करता है।"
        )
    )

    val absoluteCodeListByTab = when (selectedCategoryTab) {
        0 -> securityCodes
        1 -> diagnosticCodes
        2 -> hardwareCodes
        else -> developerCodes
    }

    val filteredCodes = absoluteCodeListByTab.filter { code ->
        val query = searchQuery.lowercase()
        code.code.lowercase().contains(query) ||
                code.titleEn.lowercase().contains(query) ||
                code.titleHi.lowercase().contains(query) ||
                code.descEn.lowercase().contains(query) ||
                code.descHi.lowercase().contains(query)
    }

    SimpleTopBar(
        title = if (isHindi) "एंड्रॉइड गुप्त डायलर कोड्स" else "Android Secret Codes",
        navController = navController
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            // Summary Disclaimer Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.15f)
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Filled.LiveHelp,
                        contentDescription = "Instruction Icon",
                        tint = MaterialTheme.colorScheme.error,
                        modifier = Modifier.size(32.dp)
                    )
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text(
                            text = if (isHindi) "महत्वपूर्ण सुरक्षा निर्देश" else "Critical Device Notice",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.error
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = if (isHindi) {
                                "इन कोडों को आप सीधे डायल पैड पर टाइप कर के या नीचे 'कॉल करें' दबाकर चला सकते हैं। कृपया ध्यान दें कि कुछ निर्माताओं द्वारा बंद करने के कारण कुछ कोड मॉडल-विशिष्ट हो सकते हैं।"
                            } else {
                                "These codes can be entered on your native phone dialer or customized by pressing 'Dial' below. Please note that certain manufacturer overrides might disable generic MMI codes."
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            // Search Bar
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { 
                    searchQuery = it 
                    CyberSoundEffects.playClick()
                },
                label = { Text(if (isHindi) "कोड्स, शीर्षक या विवरण खोजें..." else "Search codes, functions or tags...") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .testTag("secret_code_search_field"),
                leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                trailingIcon = {
                    if (searchQuery.isNotEmpty()) {
                        IconButton(onClick = { searchQuery = "" }) {
                            Icon(Icons.Filled.Clear, contentDescription = "Clear search")
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(12.dp)
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Horizontally Scrollable Category Tabs
            ScrollableTabRow(
                selectedTabIndex = selectedCategoryTab,
                edgePadding = 16.dp,
                containerColor = Color.Transparent,
                contentColor = MaterialTheme.colorScheme.primary,
                modifier = Modifier.fillMaxWidth().testTag("secret_code_tabs")
            ) {
                val arrayToUse = if (isHindi) categoriesHi else categoriesEn
                arrayToUse.forEachIndexed { index, name ->
                    Tab(
                        selected = selectedCategoryTab == index,
                        onClick = { 
                            selectedCategoryTab = index 
                            CyberSoundEffects.playClick()
                        },
                        text = {
                            Text(
                                text = name,
                                fontWeight = if (selectedCategoryTab == index) FontWeight.Bold else FontWeight.Medium,
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Content Code List
            if (filteredCodes.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .padding(16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            imageVector = Icons.Filled.Inbox,
                            contentDescription = null,
                            modifier = Modifier.size(64.dp),
                            tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = if (isHindi) "कोई कोड नहीं मिला!" else "No matching diagnostic codes found!",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                        )
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(filteredCodes) { codeItem ->
                        SecretCodeItemCard(
                            codeItem = codeItem,
                            isHindi = isHindi,
                            onDial = {
                                CyberSoundEffects.playCodeDial()
                                val intent = Intent(Intent.ACTION_DIAL).apply {
                                    data = Uri.parse("tel:${Uri.encode(codeItem.code)}")
                                }
                                try {
                                    context.startActivity(intent)
                                } catch (e: Exception) {
                                    Toast.makeText(context, if (isHindi) "डायल पैड नहीं खोला जा सका!" else "Unable to invoke dialer app!", Toast.LENGTH_SHORT).show()
                                }
                            },
                            onCopy = {
                                CyberSoundEffects.playClick()
                                clipboardManager.setText(AnnotatedString(codeItem.code))
                                Toast.makeText(context, if (isHindi) "कोड कॉपी किया गया: ${codeItem.code}" else "Code copied: ${codeItem.code}", Toast.LENGTH_SHORT).show()
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun SecretCodeItemCard(
    codeItem: AndroidSecretCode,
    isHindi: Boolean,
    onDial: () -> Unit,
    onCopy: () -> Unit
) {
    val title = if (isHindi) codeItem.titleHi else codeItem.titleEn
    val desc = if (isHindi) codeItem.descHi else codeItem.descEn

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .border(
                width = 1.dp,
                color = if (codeItem.isCriticalSecurity) {
                    MaterialTheme.colorScheme.error.copy(alpha = 0.5f)
                } else {
                    MaterialTheme.colorScheme.outline.copy(alpha = 0.15f)
                },
                shape = RoundedCornerShape(16.dp)
            ),
        colors = CardDefaults.cardColors(
            containerColor = if (codeItem.isCriticalSecurity) {
                MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.1f)
            } else {
                MaterialTheme.colorScheme.surface
            }
        ),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        if (codeItem.isCriticalSecurity) {
                            Icon(
                                imageVector = Icons.Filled.GppGood,
                                contentDescription = "Critical Security",
                                tint = MaterialTheme.colorScheme.error,
                                modifier = Modifier
                                    .size(16.dp)
                                    .padding(end = 4.dp)
                            )
                        }
                        Text(
                            text = title,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = if (codeItem.isCriticalSecurity) {
                                MaterialTheme.colorScheme.error
                            } else {
                                MaterialTheme.colorScheme.primary
                            }
                        )
                    }
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = desc,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
                        shape = RoundedCornerShape(12.dp)
                    )
                    .padding(8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = codeItem.code,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Black,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(start = 8.dp)
                )

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilledIconButton(
                        onClick = onCopy,
                        colors = IconButtonDefaults.filledIconButtonColors(
                            containerColor = MaterialTheme.colorScheme.secondaryContainer,
                            contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                        ),
                        modifier = Modifier.size(38.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.ContentCopy,
                            contentDescription = "Copy code",
                            modifier = Modifier.size(16.dp)
                        )
                    }

                    FilledIconButton(
                        onClick = onDial,
                        colors = IconButtonDefaults.filledIconButtonColors(
                            containerColor = if (codeItem.isCriticalSecurity) {
                                MaterialTheme.colorScheme.error
                            } else {
                                MaterialTheme.colorScheme.primary
                            },
                            contentColor = Color.White
                        ),
                        modifier = Modifier.size(38.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Call,
                            contentDescription = "Dial code",
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }
        }
    }
}
