package com.example.data

import androidx.compose.runtime.Composable

object Localization {
    
    fun get(en: String): String {
        val isHindi = UserSettings.isHindiState.value
        if (!isHindi) return en
        
        return translations[en] ?: en
    }

    fun getWhatIsCyberFraud(): String {
        return if (UserSettings.isHindiState.value) {
            "साइबर धोखाधड़ी, या इंटरनेट धोखाधड़ी, में लोगों या संगठनों को धोखे से उनके पैसे, व्यक्तिगत जानकारी, या संपत्ति हड़पने के लिए डिजिटल प्लेटफॉर्म का उपयोग करना शामिल है। आज की अत्यधिक जुड़ी हुई दुनिया में, डिजिटल अपराध साधारण ईमेल घोटालों से विकसित होकर अत्यधिक परिष्कृत संचालन में बदल गए हैं जो विशिष्ट कमजोरियों को लक्षित करते हैं।\n\nसाइबर अपराधी मानव मनोविज्ञान का फायदा उठाने के लिए भ्रामक ईमेल, नकली वेबसाइट, दुर्भावनापूर्ण लिंक और सोशल इंजीनियरिंग ट्रिक्स का उपयोग करते हैं। वे समझते हैं कि भय, लालच और तात्कालिकता लोगों को तार्किक सोच को दरकिनार कर देती है। नुकसान केवल वित्तीय नहीं होता; यह गंभीर भावनात्मक संकट, गोपनीयता के नुकसान और व्यक्तिगत और व्यावसायिक प्रतिष्ठा को भी नुकसान पहुंचाता है।\n\nप्रतिक्रियाशील होने के बजाय सक्रिय होना मौलिक रूप से महत्वपूर्ण है। निरंतर सतर्कता, और अवांछित डिजिटल संचार के प्रति अंतर्निहित संदेह एक मजबूत व्यक्तिगत साइबर सुरक्षा रक्षा रणनीति के मुख्य स्तंभ हैं।"
        } else {
            AppData.whatIsCyberFraudText
        }
    }

    fun getHowCriminalsWork(): String {
        return if (UserSettings.isHindiState.value) {
            "1. फ़िशिंग: हमलावर एक वैध संगठन होने का नाटक करते हुए सामूहिक ईमेल भेजकर एक विस्तृत जाल बिछाते हैं। वे प्रेषक का पता बनाते हैं, लोगो में हेरफेर करते हैं, और क्रेडेंशियल चुराने या मैलवेयर इंजेक्ट करने के लिए तात्कालिकता की भावना पैदा करते हैं।\n2. स्मिशिंग और विशिंग: स्कैमर एसएमएस (स्मिशिंग) का उपयोग आपको दुर्भावनापूर्ण लिंक पर क्लिक करने के लिए बरगलाने के लिए करते हैं, जिसे आपके डिवाइस पर चुपचाप मैलवेयर डाउनलोड करने के लिए डिज़ाइन किया गया है। वॉयस फ़िशिंग (विशिंग) में, वे अक्सर पुलिस अधिकारियों, बैंक अधिकारियों या कूरियर कर्मियों का रूप धारण करके अत्यधिक सम्मोहक फोन कॉल करते हैं।\n3. सोशल इंजीनियरिंग: मानव हेरफेर की कला। सिस्टम को हैक करने के बजाय, अपराधी मानवीय भावनाओं को हैक करते हैं। वे फर्जी आपात स्थिति पैदा करते हैं, या गोपनीय जानकारी का खुलासा करने के लिए आपकी स्वाभाविक सहायकता का फायदा उठाते हैं।\n4. डार्क पैटर्न और मालवर्टाइजिंग: जालसाज वैध वेबसाइटों में दुर्भावनापूर्ण विज्ञापन डालते हैं या भ्रामक यूआई तत्व (डार्क पैटर्न) बनाते हैं जो उपयोगकर्ताओं को छिपी हुई सदस्यता के लिए सहमत होने या हानिकारक ऐप डाउनलोड करने के लिए बरगलाते हैं।"
        } else {
            AppData.howCriminalsWorkText
        }
    }

    private val translations = mapOf(
        // Dashboard / Screens Map
        "Cyber Fraud Awareness" to "साइबर धोखाधड़ी जागरूकता",
        "What is Cyber Fraud?" to "साइबर धोखाधड़ी क्या है?",
        "Types of Cyber Fraud" to "साइबर धोखाधड़ी के प्रकार",
        "Prevention Tips" to "बचाव के उपाय",
        "Spot the Scam!" to "स्कैम पहचानें!",
        "Emergency Help" to "आपातकालीन सहायता",
        "Cyber Security Quiz" to "साइबर सुरक्षा प्रश्नोत्तरी",
        "Password Strength" to "पासवर्ड की मजबूती",
        "Real Fraud Stories" to "सच्ची फ्रॉड कहानियाँ",
        "Cyber News" to "साइबर समाचार",
        "Advanced Settings" to "उन्नत सेटिंग्स",
        "About App" to "ऐप के बारे में",
        "Cyber AI Defense Bot" to "साइबर एआई सुरक्षा सहायक",
        
        // Settings Buttons & Headers
        "Aesthetic Styling" to "सौंदर्यपरक स्टाइलिंग",
        "Language & Localization" to "भाषा और स्थान",
        "User Training Statistics" to "उपयोगकर्ता प्रशिक्षण आँकड़े",
        "Application Control" to "ऐप नियंत्रण",
        "Dark Cyber-Defense Mode" to "डार्क साइबर-डिफेंस मोड",
        "Light Security Mode" to "लाइट सुरक्षा मोड",
        "Optimized for visual energy defense and alert readability." to "विजुअल ऊर्जा सुरक्षा और अलर्ट पठनीयता के लिए अनुकूलित।",
        "Clean sterile day scheme for outdoor readability." to "बाहरी पठनीयता के लिए साफ-सुथरा दिन का रंग रूप।",
        "Multilingual Support" to "बहुभाषी समर्थन",
        "Current Display: English (en)" to "वर्तमान प्रदर्शन: अंग्रेजी (en)",
        "Current Display: Hindi (हिंदी)" to "वर्तमान प्रदर्शन: हिंदी (हिंदी)",
        "Switch Hindi" to "हिंदी में बदलें",
        "Switch English" to "अंग्रेजी में बदलें",
        "Quiz Champion Score" to "क्विज चैंपियन स्कोर",
        "Your record high: 0 points" to "आपका रिकॉर्ड स्कोर: 0 अंक",
        "Reset Progress Data" to "प्रगति डेटा रीसेट करें",
        "Wipes recorded quiz scores and safety progression flags." to "दर्ज किए गए क्विज स्कोर और सुरक्षा प्रगति को हटाता है।",
        
        // Spot the Scam Training
        "Security Training: Spot the Scam" to "सुरक्षा प्रशिक्षण: स्कैम स्पॉट करें",
        "Instructions: Tap on any suspicious phrases inside the message body. They will light up and explain the scammer's trick. After review, use the action buttons at the bottom to make your final choice!" to "निर्देश: संदेश के अंदर किसी भी संदेहास्पद वाक्य पर टैप करें। वे चमक उठेंगे और धोखेबाज की चाल समझाएंगे। समीक्षा के बाद, अपना अंतिम विकल्प चुनने के लिए नीचे दिए गए बटन का उपयोग करें!",
        "Challenge " to "चुनौती ",
        " of " to " का ",
        "Score: " to "स्कोर: ",
        " pts" to " अंक",
        "Suspicious flags identified: " to "पहचाने गए संदेहास्पद निशान: ",
        "All Spotted!" to "सब पहचान लिया!",
        "This seems to be an authentic message from Google." to "यह गूगल की ओर से एक प्रमाणित और वास्तविक संदेश प्रतीत होता है।",
        "What is your final verdict?" to "आपका अंतिम निर्णय क्या है?",
        "Trust & Process" to "भरोसा करें और आगे बढ़ें",
        "Report & Block" to "रिपोर्ट करें और ब्लॉक करें",
        "Scam Indicator Spotted!" to "स्कैम का संकेत मिला!",
        "Got it" to "समझ गया",
        "Training Complete!" to "प्रशिक्षण पूरा हुआ!",
        "Your Total Score: " to "आपका कुल स्कोर: ",
        "Fantastic job improving your security shield! You are now better prepared against online fraud. Continue sharing these guidelines with friends and family to stay safe." to "अपने सुरक्षा कवच को बेहतर बनाने के लिए शानदार काम! अब आप ऑनलाइन धोखाधड़ी के खिलाफ बेहतर रूप से तैयार हैं। सुरक्षित रहने के लिए अपने दोस्तों और परिवार के साथ इन दिशा-निर्देशों को साझा करना जारी रखें।",
        "Return to Dashboard" to "डैशबोर्ड पर लौटें",
        "Inbox" to "इनबॉक्स",
        "From: " to "प्रेषक: ",
        "To: " to "प्राप्तकर्ता: ",
        "me (user@workmail.com)" to "मुझे (user@workmail.com)",
        "Subject: " to "विषय: ",
        "Continue" to "जारी रखें",
        "Excellent Decision!" to "शानदार निर्णय!",
        "Security Threat Detected!" to "सुरक्षा खतरा पाया गया!",
        "Key indicators to always notice:" to "मुख्य संकेत जिन्हें हमेशा ध्यान में रखना चाहिए:",
        
        // Emergency Help
        "National Cyber Crime Helpline" to "राष्ट्रीय साइबर अपराध हेल्पलाइन",
        "Instant Support & Guidance" to "तत्काल सहायता और मार्गदर्शन",
        "Official Govt Portal" to "आधिकारिक सरकारी पोर्टल",
        "Report complaints online immediately" to "शिकायतें तुरंत ऑनलाइन दर्ज करें",
        "Emergency Actions" to "आपातकालीन कदम",
        "1. Block Compromised Cards/Accounts immediately." to "1. प्रभावित कार्ड/खातों को तुरंत ब्लॉक करें।",
        "2. Save screenshots, chat copies, and bank statements as evidence." to "2. सबूत के रूप में स्क्रीनशॉट, चैट प्रतियां और बैंक स्टेटमेंट सुरक्षित रखें।",
        "3. File a detailed complaint on cybercrime.gov.in or dial 1930." to "3. cybercrime.gov.in पर विस्तृत शिकायत दर्ज करें या 1930 डायल करें।",
        "4. Notify your bank contact manager immediately." to "4. अपने बैंक के संपर्क प्रबंधक को तुरंत सूचित करें।",
        
        // Quiz Screen
        "Question " to "प्रश्न ",
        "Next Question" to "अगला प्रश्न",
        "Right Answer!" to "सही उत्तर!",
        "Wrong Answer!" to "गलत उत्तर!",
        "Good Effort!" to "अच्छा प्रयास!",
        "You Scored: " to "आपका स्कोर: ",
        "Play Again" to "फिर से खेलें",
        "Close" to "बंद करें",
        
        // Share / Extra Buttons
        "Share Warning with Family & Friends" to "परिवार और दोस्तों के साथ चेतावनी साझा करें",
        "Read Full News" to "पूरा समाचार पढ़ें",
        "Share Story" to "कहानी साझा करें",
        "Share Guide" to "गाइड साझा करें",
        "Share Warning" to "चेतावनी साझा करें",
        "Quick Report (1930)" to "त्वरित रिपोर्ट (1930)",
        "Call Now" to "अभी कॉल करें",
        "Visit Website" to "वेबसाइट पर जाएं",
        "Official Cyber Crime Portal" to "आधिकारिक साइबर अपराध पोर्टल",
        "Module Completed" to "मॉड्यूल पूरा हुआ",
        "Mark as Complete" to "पूर्ण के रूप में चिह्नित करें",
        "My Progress" to "मेरी प्रगति",
        "AI Fraud Analyzer" to "एआई धोखाधड़ी विश्लेषक",
        "AI Risk Assessor" to "एआई जोखिम निर्धारक",
        "Definition" to "परिभाषा",
        "How Criminals Work" to "अपराधी कैसे काम करते हैं",
        "Example" to "उदाहरण",
        "Welcome to Cyber Fraud Awareness" to "साइबर धोखाधड़ी जागरूकता में आपका स्वागत है",
        "Learn how to identify, prevent, and report digital scams. Your safety begins with awareness." to "डिजिटल घोटालों की पहचान, रोकथाम और रिपोर्ट करना सीखें। आपकी सुरक्षा जागरूकता से शुरू होती है।",
        "Interact with real-world scam templates to train your brain. Understand how criminals manipulate emotions." to "अपने दिमाग को प्रशिक्षित करने के लिए वास्तविक दुनिया के स्कैम टेम्प्लेट के साथ बातचीत करें। समझें कि अपराधी भावनाओं में कैसे हेरफेर करते हैं।",
        "Test your knowledge, read real stories, and always be prepared to protect yourself and your family." to "अपने ज्ञान का परीक्षण करें, वास्तविक कहानियाँ पढ़ें, और खुद को और अपने परिवार को बचाने के लिए हमेशा तैयार रहें।",
        "Skip" to "छोड़ें",
        "Next" to "अगला",
        "Get Started" to "शुरू करें",
        
        "Social Media Recovery" to "सोशल मीडिया रिकवरी",
    "Hacked Account Recovery" to "हैक किए गए खाते की रिकवरी",
    "Has Your Account Been Hacked?" to "क्या आपका खाता हैक हो गया है?",
    "Stay calm. Follow the official recovery steps for your platform below to regain access and secure your data." to "शांत रहें। नीचे दिए गए अपने प्लेटफ़ॉर्म के लिए आधिकारिक पुनर्प्राप्ति चरणों का पालन करें।",
    "Symptoms of a Hack:" to "हैक के लक्षण:",
    "Recovery Steps:" to "पुनर्प्राप्ति के चरण:",
    "Go to Official Support" to "आधिकारिक समर्थन पर जाएं",
    
    // OSINT & Scanner Tools
        "OSINT Tools" to "OSINT उपकरण",
        "Android Secret Codes" to "एंड्रॉइड गुप्त कोड्स",
        "Device Scanner" to "डिवाइस स्कैनर",
        "Open Source Intelligence" to "ओपन सोर्स इंटेलिजेंस",
        "Use these public tools to verify links, emails, and phone numbers before trusting them." to "भरोसा करने से पहले लिंक, ईमेल और फोन नंबर सत्यापित करने के लिए इन सार्वजनिक उपकरणों का उपयोग करें।",
        "Tap to Scan Device" to "डिवाइस स्कैन करने के लिए टैप करें",
        "Check for malicious apps, harmful APKs, and security risks on your phone." to "अपने फोन में हानिकारक ऐप्स, दुर्भावनापूर्ण APKs और सुरक्षा जोखिमों की जाँच करें।",
        "Analyzing apps and files..." to "एप्लिकेशन और फ़ाइलों का विश्लेषण कर रहा है...",
        "Scan Complete" to "स्कैन पूरा हुआ",
        "Report:" to "रिपोर्ट:",
        "No known malicious APKs found." to "कोई ज्ञात हानिकारक APK नहीं मिला।",
        "Google Play Protect is active." to "Google Play Protect सक्रिय है।",
        "Scan Again" to "फिर से स्कैन करें",
        
        // Password Checker translations
        "Password Strength Checker" to "पासवर्ड मजबूती जाँचकर्ता",
        "Secure Password Analyzer" to "सुरक्षित पासवर्ड विश्लेषक",
        "Type a password below to test its strength. We do not store or transmit your password." to "इसकी मजबूती जांचने के लिए नीचे एक पासवर्ड टाइप करें। हम आपका पासवर्ड संग्रहीत या प्रेषित नहीं करते हैं।",
        "Enter Password" to "पासवर्ड दर्ज करें",
        "Strength:" to "मजबूती:",
        "Password Requirements:" to "पासवर्ड आवश्यकताएँ:",
        "None" to "कोई नहीं",
        "Weak" to "कमजोर",
        "Fair" to "ठीक",
        "Good" to "अच्छा",
        "Strong" to "मजबूत",
        "At least 8 characters" to "कम से कम 8 अक्षर",
        "Contains uppercase letter" to "अपरकेस अक्षर शामिल हैं",
        "Contains lowercase letter" to "लोअरकेस अक्षर शामिल हैं",
        "Contains a number" to "एक संख्या शामिल है",
        "Contains a special symbol (!@#\$%)" to "एक विशेष प्रतीक (!@#$%) शामिल है",
        
        // Prevention tips list
        "Never Share OTP with anyone, not even bank officials." to "अपना ओटीपी (OTP) किसी के भी साथ साझा न करें, यहाँ तक कि बैंक अधिकारियों के साथ भी नहीं।",
        "Verify Before Payment - double check UPI IDs and names." to "भुगतान से पहले सत्यापित करें - यूपीआई आईडी और नाम की दोबारा जांच करें।",
        "Use Strong Passwords combining letters, numbers, and symbols." to "अक्षरों, संख्याओं और प्रतीकों को मिलाकर मजबूत पासवर्ड का उपयोग करें।",
        "Enable Two-Factor Authentication on all major online accounts." to "सभी प्रमुख ऑनलाइन खातों पर टू-फैक्टर ऑथेंटिकेशन (2FA) सक्षम करें।",
        "Avoid Unknown Links received via SMS, WhatsApp, or Email." to "एसएमएस, व्हाट्सएप या ईमेल पर अज्ञात लिंक्स (Links) पर क्लिक करने से बचें।",
        "Install Apps ONLY from trusted sources like Google Play Store." to "केवल गूगल प्ले स्टोर जैसे विश्वसनीय स्रोतों से ही ऐप्स इंस्टॉल करें।",

        // About Screen
        "This application is designed to spread awareness about latest cyber frauds, online scams, and provide prevention tips." to "यह एप्लिकेशन नवीनतम साइबर अपराधों, ऑनलाइन घोटालों के बारे में जागरूकता फैलाने और सुरक्षा उपाय सिखाने के लिए डिज़ाइन किया गया है।",
        "Stay Alert, Stay Secure" to "सतर्क रहें, सुरक्षित रहें"
    )

    // Dynamic object translator for complex objects like Article, QuizQuestion, ScamTemplate, etc.
    fun translateArticle(article: Article): Article {
        if (!UserSettings.isHindiState.value) return article
        return articleTranslations[article.title] ?: article
    }

    fun translateQuizQuestion(q: QuizQuestion): QuizQuestion {
        if (!UserSettings.isHindiState.value) return q
        return quizTranslations[q.question] ?: q
    }

    fun translateStory(story: FraudStory): FraudStory {
        if (!UserSettings.isHindiState.value) return story
        return storyTranslations[story.title] ?: story
    }

    fun translateNews(item: NewsItem): NewsItem {
        if (!UserSettings.isHindiState.value) return item
        return newsTranslations[item.title] ?: item
    }

    fun translateScamTemplate(template: ScamTemplate): ScamTemplate {
        if (!UserSettings.isHindiState.value) return template
        return scamTranslations[template.id] ?: template
    }

    fun translateOsint(osint: OsintTool): OsintTool {
        if (!UserSettings.isHindiState.value) return osint
        return osintTranslations[osint.title] ?: osint
    }

    fun translateSocialGuide(guide: SocialMediaGuide): SocialMediaGuide {
        if (!UserSettings.isHindiState.value) return guide
        return socialMediaGuidesTranslations[guide.platform] ?: guide
    }

    fun translateGlossaryTerm(term: GlossaryTerm): GlossaryTerm {
        if (!UserSettings.isHindiState.value) return term
        return glossaryTranslations[term.term] ?: term
    }

    // Comprehensive offline translation database for articles
    private val articleTranslations = mapOf(
        "Fake App & APK Installation Fraud" to Article(
            title = "फर्जी ऐप और APK इंस्टॉलेशन धोखाधड़ी",
            description = "स्कैमर्स आपको आधिकारिक Play Store के बाहर हानिकारक ऐप्स (APKs) डाउनलोड करने के लिए धोखा देते हैं। ये ऐप्स आपके OTPs और बैंकिंग डेटा चुरा लेते हैं।",
            example = "आपको व्हाट्सएप पर सीधे एक 'केवाईसी वेरिफिकेशन' (KYC) ऐप डाउनलोड करने के लिए ग्राहक सेवा का संदेश आता है। इसे इंस्टॉल करते ही, यह आपके सभी एसएमएस (SMS) पढ़ने लगता है।",
            prevention = listOf("कभी भी व्हाट्सएप या अज्ञात लिंक्स से ऐप्स डाउनलोड न करें।", "केवल Google Play Store या Apple App Store से ऐप्स इंस्टॉल करें।", "ऐप अनुमतियों (Permissions) की सावधानीपूर्वक जाँच करें।"),
            warning = "यदि कोई ऐप अनावश्यक रूप से एसएमएस या एक्सेसिबिलिटी सेवाओं (Accessibility) की अनुमति मांगता है, तो उसे तुरंत हटा दें।"
        ),
        "Banking Fraud" to Article(
            title = "बैंकिंग धोखाधड़ी",
            description = "इसमें एटीएम फ्रॉड, डेबिट/क्रेडिट कार्ड फ्रॉड शामिल हैं। अपराधी स्किमर्स या फर्जी कॉल का उपयोग करके कार्ड विवरण या पिन चुराते हैं।",
            example = "कोई व्यक्ति आपके बैंक मैनेजर होने का ढोंग करते हुए कॉल करता है कि आपका कार्ड ब्लॉक हो गया है और उसे अनब्लॉक करने के लिए 16-अंकों का नंबर, सीवीवी और ओटीपी मांगता है।",
            prevention = listOf("कभी भी अपना पिन, सीवीवी या ओटीपी साझा न करें", "खो जाने पर कार्ड तुरंत ब्लॉक करें", "ऑनलाइन लेनदेन के लिए वर्चुअल कार्ड का उपयोग करें"),
            warning = "बैंक फोन कॉल पर कभी भी आपका पिन, सीवीवी या ओटीपी नहीं मांगते हैं।"
        ),
        "UPI Fraud" to Article(
            title = "यूपीआई धोखाधड़ी",
            description = "इसमें क्यूआर कोड स्कैम, नकली भुगतान स्क्रीनशॉट और कलेक्ट रिक्वेस्ट स्कैम शामिल हैं। स्कैमर आपको पैसे प्राप्त करने के बजाय भेजने के लिए प्रेरित करते हैं।",
            example = "आप OLX पर एक साइकिल सूचीबद्ध करते हैं। एक खरीददार सहमत होता है और कहता है कि वह भुगतान के लिए एक क्यूआर कोड भेज रहा है। आप इसे स्कैन करते हैं और अपना पिन दर्ज करते हैं, जिससे आपका पैसा कट जाता है।",
            prevention = listOf("पैसे प्राप्त करने के लिए आपको यूपीआई पिन दर्ज करने की आवश्यकता नहीं है।", "हमेशा ऐप में भुगतान की दिशा की जांच करें।", "नकली एसएमएस अलर्ट पर भरोसा न करें।"),
            warning = "यूपीआई पिन दर्ज करने से हमेशा आपके खाते से पैसा कटता है।"
        ),
        "Social Media Fraud" to Article(
            title = "सोशल मीडिया धोखाधड़ी",
            description = "फर्जी प्रोफाइल, प्रतिरूपण और रोमांस स्कैम। हैकर्स आपातकालीन धन मांगने के लिए दोस्तों के खातों पर कब्जा कर लेते हैं।",
            example = "आपको किसी मित्र के फेसबुक खाते से संदेश मिलता है कि वे अस्पताल में हैं और उन्हें तुरंत 10,000 रुपये की आवश्यकता है।",
            prevention = listOf("सत्यापन करने के लिए सीधे व्यक्ति को फोन करें।", "टू-फैक्टर ऑथेंटिकेशन (2FA) का उपयोग करें।", "अपरिचित लोगों के अनुरोधों को स्वीकार न करें।"),
            warning = "आपातकाल का दावा करने वाले दोस्तों/परिवार को पैसे भेजने से पहले हमेशा पहचान की जांच करें।"
        ),
        "Investment Fraud" to Article(
            title = "निवेश धोखाधड़ी",
            description = "दिनों में पैसा दोगुना करने का वादा, फर्जी शेयर बाजार टिप्स, क्रिप्टो स्कैम।",
            example = "एक टेलीग्राम समूह का एडमिन क्रिप्टो ट्रेडिंग में निश्चित रूप से 200% रिटर्न का वादा करता है। आपके पैसे जमा करने के बाद, वे आपको ब्लॉक कर देते हैं।",
            prevention = listOf("यदि यह बहुत अच्छा लगता है, तो शायद यह सच नहीं है।", "केवल सेबी पंजीकृत प्लेटफॉर्म के माध्यम से निवेश करें।", "क्रेडेंशियल कभी साझा न करें।"),
            warning = "ओवरनाइट पैसा दोगुना करने की कोई जादुई तरकीब नहीं होती।"
        ),
        "Job Fraud" to Article(
            title = "नौकरी धोखाधड़ी",
            description = "फर्जी नौकरी के ऑफर, घर से काम करने वाले टास्क स्कैम। पीड़ितों से क्रेडेंशियल या टास्क शुरू करने के लिए शुल्क मांगा जाता है।",
            example = "आपको यूट्यूब वीडियो लाइक करने के अंशकालिक काम की पेशकश करने वाला व्हाट्सएप संदेश मिलता है। शुरू में वे छोटा भुगतान करते हैं, फिर प्रीमियम शुल्क मांगते हैं।",
            prevention = listOf("नौकरी पाने के लिए कभी पैसे न दें।", "कंपनी क्रेडेंशियल्स की जांच करें।", "अपरिचित कड़ियों से ऐप डाउनलोड न करें।"),
            warning = "वैध कंपनियां उम्मीदवारों से नौकरी के लिए पैसे नहीं मांगती हैं।"
        ),
        "Recovering a Hacked Android Phone" to Article(
            title = "हैक हुए Android फोन को रिकवर करना",
            description = "यदि आपका फोन हैक हो गया है, धीमा चल रहा है, या अजीब पॉप-अप दिखा रहा है, तो यह कदम उठाएं।",
            example = "आपका फोन अपने आप संदेश भेजने लगता है, बैटरी बहुत तेजी से खत्म होती है, या आपके स्क्रीन पर अपरिचित ऐप्स दिखाई देते हैं।",
            prevention = listOf("तुरंत वाई-फाई और मोबाइल डेटा से डिस्कनेक्ट करें।", "सेफ मोड (Safe Mode) में बूट करें और अज्ञात ऐप्स को अनइंस्टॉल करें।", "Play Protect का उपयोग करके स्कैन करें।", "यदि कुछ काम न करे, तो आवश्यक फ़ाइलों (वीडियो/फ़ोटो) का बैकअप लें और फ़ैक्टरी रीसेट (Factory Reset) करें।"),
            warning = "अपने सभी पासवर्ड (Google, बैंकिंग) तुरंत किसी भिन्न, सुरक्षित डिवाइस से बदलें।"
        ),
        "Recovering Deleted Data" to Article(
            title = "हटाए गए (Deleted) डेटा को वापस पाना",
            description = "महत्वपूर्ण तस्वीरें या दस्तावेज़ खोना तनावपूर्ण हो सकता है। यहां बताया गया है कि आप उन्हें सुरक्षित रूप से कैसे प्राप्त कर सकते हैं।",
            example = "आपने गलती से अपनी गैलरी से एक महत्वपूर्ण फ़ोल्डर या तस्वीरें हटा दीं।",
            prevention = listOf("अपनी गैलरी या Google Photos में 'ट्रैश' या 'हाल ही में हटाया गया' (Recently Deleted) फ़ोल्डर जांचें (आमतौर पर 30-60 दिनों तक रखा जाता है)।", "Google Drive / OneDrive बैकअप जांचें।", "पीसी से कनेक्ट करें और Recuva जैसे सुरक्षित रिकवरी सॉफ्टवेयर का उपयोग करें (एसडी कार्ड के लिए)।", "अजीब अनुमतियां मांगने वाले संदिग्ध 'डेटा रिकवरी' मोबाइल ऐप्स डाउनलोड न करें।"),
            warning = "डेटा लॉस के तुरंत बाद अपने फोन में नई फ़ाइलें सहेजने से बचें, क्योंकि यह हटाए गए डेटा को अधिलेखित (overwrite) कर सकता है।"
        ),
        "How to Recover Stolen Bank Money" to Article(
            title = "बैंक से चोरी हुआ पैसा कैसे वापस लाएं",
            description = "यदि आपके बैंक खाते से धोखाधड़ी से पैसा डेबिट किया जाता है तो तुरंत उठाए जाने वाले महत्वपूर्ण कदम।",
            example = "आपको एक एसएमएस मिलता है जिसमें लिखा है कि ₹50,000 निकाले गए, लेकिन आपने कभी लेन-देन नहीं किया।",
            prevention = listOf("तुरंत 1930 पर कॉल करें (राष्ट्रीय साइबर अपराध हेल्पलाइन)। गोल्डन ऑवर पहले 1-2 घंटों के भीतर है।", "अपने डेबिट कार्ड को फ्रीज करने और खाते को ब्लॉक करने के लिए अपने बैंक कस्टमर केयर को कॉल करें।", "cybercrime.gov.in पर आधिकारिक शिकायत दर्ज करें।", "अपनी देयता (liability) सीमित करने के लिए 3 दिनों के भीतर अपनी बैंक शाखा में लिखित विवाद फॉर्म जमा करें।"),
            warning = "जितनी जल्दी आप 1930 और अपने बैंक को रिपोर्ट करेंगे, स्कैमर के प्राप्तकर्ता खाते को फ्रीज करने की संभावना उतनी ही अधिक होगी।"
        ),
        "PC Hacked Recovery" to Article(
            title = "पीसी हैक रिकवरी",
            description = "कम्प्यूटर के हैक होने या मैलवेयर/रैनसमवेयर से संक्रमित होने पर उसे रिकवर करने की मार्गदर्शिका।",
            example = "कर्सर अपने आप हिलता है, रैनसमवेयर पैसे की मांग करता है, या फर्जी एंटीवायरस पॉप-अप दिखाई देते हैं।",
            prevention = listOf("पीसी को इंटरनेट से तुरंत डिस्कनेक्ट करें (ईथरनेट प्लग निकालें, वाई-फाई बंद करें)।", "सिस्टम को ऑफलाइन स्कैन करें या सेफ मोड में बूट करें।", "यदि ज्यादा संक्रमित हो, तो जरूरी फ़ाइलों का बैकअप लें और विंडोज फिर से इंस्टॉल करें।", "रैनसमवेयर के मामले में कभी पैसे न दें।"),
            warning = "रैनसमवेयर के मामले में कभी पैसे न दें। इसकी कोई गारंटी नहीं है कि आपको फ़ाइलें वापस मिलेंगी।"
        ),
        "Viral Photo Report" to Article(
            title = "वायरल फोटो रिपोर्ट",
            description = "जब कोई बिना सहमति के आपकी फेक मोर्फ्ड (morphed) या निजी तस्वीरें सोशल मीडिया पर फैला रहा हो तो क्या करें।",
            example = "एक घोटालेबाज आपकी मोर्फ्ड तस्वीर बनाता है और उसे आपके दोस्तों को भेजने की धमकी देता है।",
            prevention = listOf("घबराएं नहीं। प्रोफाइल, फोटो और धमकियों का स्क्रीनशॉट लें।", "प्लेटफॉर्म के नेटिव टूल्स का उपयोग करके इंस्टाग्राम/फेसबुक पर पोस्ट रिपोर्ट करें।", "गंभीर मामलों में cybercrime.gov.in (महिला/बच्चे अनुभाग) पर शिकायत करें।", "हमलावर को ब्लॉक करें और अपने परिवार को चेतावनी दें।"),
            warning = "अश्लील तस्वीरें लीक करने की धमकी देने वाले स्कैमर्स को कभी पैसे न दें (Sextortion)। वे और मांगेंगे।"
        ),
        "Fake Profile Takedown" to Article(
            title = "फेक प्रोफाइल डिलीट",
            description = "इंस्टाग्राम, फेसबुक या ट्विटर से आपके नाम के फर्जी खातों को स्थायी रूप से हटाने के चरण।",
            example = "कोई आपके नाम और तस्वीरों का उपयोग करके इंस्टाग्राम अकाउंट बनाता है और पैसे मांगता है।",
            prevention = listOf("प्लेटफॉर्म पर 'इम्पर्सोनेशन (Impersonation)' के लिए सीधे खाता रिपोर्ट करें।", "कम से कम 5-10 दोस्तों से खाते को 'मेरे जानने वाले का दिखावा' के रूप में रिपोर्ट करने के लिए कहें।", "हेल्प सेंटर में आधिकारिक इम्पर्सोनेशन फॉर्म भरें (आईडी आवश्यक)।", "अपने वास्तविक खाते पर कहानी डालें और फॉलोअर्स को चेतावनी दें।"),
            warning = "प्लेटफॉर्म तब तेजी से प्रतिक्रिया करते हैं जब कई उपयोगकर्ता एक साथ खाते को रिपोर्ट करते हैं।"
        ),
        "Email Recovery" to Article(
            title = "ईमेल रिकवरी",
            description = "यदि आप पासवर्ड भूल गए हैं या यह हैक हो गया है तो अपना ईमेल खाता वापस कैसे पाएं।",
            example = "आप जीमेल में लॉग इन नहीं कर सकते हैं, और रिकवरी फोन नंबर किसी अज्ञात नंबर में बदल दिया गया है।",
            prevention = listOf("लॉगिन पृष्ठ पर जाएं और 'पासवर्ड भूल गए?' पर क्लिक करें।", "लॉग इन करने के लिए उस वाई-फाई और डिवाइस का उपयोग करें जिसका आप आमतौर पर उपयोग करते हैं।", "यदि हैकर ने रिकवरी विकल्प बदल दिए हैं, तो 'Try another way' पर क्लिक करते रहें।", "विस्तृत खाता पुनर्प्राप्ति फॉर्म (Account Recovery form) भरें।", "रिकवर होने पर प्रमाणक ऐप (Authenticator app) का उपयोग करके तुरंत 2FA सुरक्षित करें।"),
            warning = "हमेशा सत्यापित करें कि रिकवरी ईमेल और फोन नंबर विशेष रूप से आपके हैं।"
        ),
        "Lost Mobile Recovery" to Article(
            title = "मोबाइल चोरी/खोने पर रिकवरी",
            description = "यदि आपका मोबाइल खो गया है या चोरी हो गया है तो क्या करें। फोन को ब्लॉक करने और बैंक खातों के दुरुपयोग को रोकने के लिए कदम।",
            example = "आपका फोन बाजार में खो गया या आपकी जेब से चोरी हो गया।",
            prevention = listOf("किसी अन्य फोन का उपयोग करके तुरंत अपने बैंक को कॉल करें और अपना सिम और यूपीआई ब्लॉक करें।", "android.com/find (Google Find My Device) पर जाएं और दूर से ही अपने फोन का डेटा मिटा दें।", "पुलिस स्टेशन जाएं या पुलिस वेबसाइट पर ई-एफआईआर दर्ज करें।", "CEIR.gov.in (Central Equipment Identity Register) वेबसाइट पर जाएं और अपना IMEI नंबर और पुलिस शिकायत का उपयोग करके ब्लॉक अनुरोध दर्ज करें।"),
            warning = "इस बात का इंतजार न करें कि कोई इसे वापस कर देगा। अपनी सिम और यूपीआई को तुरंत ब्लॉक करें।"
        )
    )

    private val quizTranslations = mapOf(
        "Do you need to enter your UPI PIN to receive money?" to QuizQuestion(
            question = "क्या आपको पैसे प्राप्त करने के लिए यूपीआई पिन दर्ज करना होगा?",
            options = listOf("हाँ", "नहीं", "कभी-कभी", "बैंक पर निर्भर करता है"),
            correctAnswerIndex = 1
        ),
        "What should you do if your bank calls asking for your OTP to block a compromised card?" to QuizQuestion(
            question = "यदि आपका बैंक आपके ब्लॉक किए गए कार्ड के लिए ओटीपी मांगता है तो आपको क्या करना चाहिए?",
            options = listOf("तुरंत दे दें", "पहले उनकी पहचान आईडी मांगें", "फोन काटें और बैंक के आधिकारिक ग्राहक सेवा केंद्र पर कॉल करें", "केवल पहले 3 अंक साझा करें"),
            correctAnswerIndex = 2
        ),
        "You get a message: 'Your electricity will be disconnected tonight. Call this number.' What is this?" to QuizQuestion(
            question = "आपको एक संदेश मिलता है: 'आपकी बिजली आज रात काट दी जाएगी। इस नंबर पर कॉल करें।' यह क्या है?",
            options = listOf("बिजली बोर्ड की वैध चेतावनी", "एक सामान्य प्रक्रिया", "एक आम फ़िशिंग स्कैम", "बिलिंग त्रुटि"),
            correctAnswerIndex = 2
        ),
        "Which of these is a strong password?" to QuizQuestion(
            question = "इनमें से कौन सा एक मजबूत पासवर्ड है?",
            options = listOf("password123", "mohan1990", "MynameisRahul", "P@ss!W0rd#987*"),
            correctAnswerIndex = 3
        ),
        "Who should you call to report a cybercrime in India?" to QuizQuestion(
            question = "भारत में साइबर अपराध की रिपोर्ट करने के लिए आपको किसे कॉल करना चाहिए?",
            options = listOf("100", "1930", "101", "108"),
            correctAnswerIndex = 1
        )
    )

    private val storyTranslations = mapOf(
        "The Olx QR Code Scam" to FraudStory(
            title = "ओएलएक्स क्यूआर कोड का स्कैम",
            summary = "एक कॉलेज छात्र ने ऑनलाइन साइकिल बेचने की कोशिश में ₹20,000 गंवा दिए।",
            detailedStory = "राहुल ने अपनी साइकिल एक ऑनलाइन साइट पर सूचीबद्ध की। एक 'खरीदार' ने तुरंत कॉल किया और बिना मोलभाव किए सहमत हो गया। उसने कहा कि वह गूगल पे के जरिए भुगतान करेगा और व्हाट्सएप पर एक क्यूआर कोड भेजा। उसने राहुल से कहा कि वह पैसे 'प्राप्त' करने के लिए इसे स्कैन करे और अपना पिन दर्ज करे। इस बात से अनजान कि पिन का उपयोग केवल पैसे भेजने के लिए किया जाता है, राहुल ने दर्ज कर दिया और ₹20,000 तुरंत गायब हो गए।"
        ),
        "The Part-time Task Scam" to FraudStory(
            title = "अंशकालिक कार्य का झांसा",
            summary = "एक कामकाजी पेशेवर ने टेलीग्राम नौकरी घोटाले में ₹5 लाख गंवा दिए।",
            detailedStory = "स्नेहा को फिल्मों को रेटिंग देकर आसान पैसे कमाने की नौकरी का संदेश मिला। पहले कुछ कार्यों के लिए उन्हें ₹500 मिले। इस पर भरोसा करते हुए, उन्हें एक 'वीआईपी टास्क ग्रुप' में जोड़ा गया, जहां उन्हें बड़ी कमीशन के लिए ₹10,000 जमा करने थे। यह चक्र तब तक चलता रहा जब तक उन्होंने ₹5 लाख जमा नहीं कर दिए, जिसके बाद स्कैमर्स गायब हो गए।"
        )
    )

    private val newsTranslations = mapOf(
        "New AI Voice Cloning Scams Emerge" to NewsItem(
            title = "नए एआई वॉयस क्लोनिंग स्कैम आए सामने",
            date = "2023-11-20",
            summary = "स्कैमर्स रिश्तेदारों की आवाज क्लोन करने के लिए एआई का उपयोग आपातकालीन पैसे ऐंठने के लिए कर रहे हैं।"
        ),
        "Police Bust Inter-State OTP Scam Gang" to NewsItem(
            title = "पुलिस ने अंतर-राज्यीय ओटीपी स्कैम गिरोह का भंडाफोड़ किया",
            date = "2023-11-18",
            summary = "फर्जी कॉल सेंटर चलाने वाले एक बड़े गिरोह को केवाईसी घोटालों को अंजाम देते हुए पकड़ा गया है।"
        ),
        "Malicious Loan Apps Banned" to NewsItem(
            title = "हानिकारक लोन ऐप्स बैन किए गए",
            date = "2023-11-15",
            summary = "सरकार ने जबरन वसूली और डेटा चोरी में शामिल कई ऋण ऐप्स पर प्रतिबंध लगाने का आदेश दिया है।"
        )
    )

    private val scamTranslations = mapOf(
        1 to ScamTemplate(
            id = 1,
            title = "बैंक खाता ब्लॉक करने का डर",
            isSms = true,
            sender = "ID-93041-ALERT",
            body = "अति आवश्यक सूचना: संदिग्ध लॉगिन प्रयासों के कारण आपका बैंक खाता बंद कर दिया गया है। अपने कार्ड का उपयोग जारी रखने के लिए, तुरंत 24 घंटे के भीतर http://verify-mybank-portal-security.info पर अपना सीक्रेट पिन और पहचान सत्यापित करें ताकि आधिकारिक कानूनी कार्रवाई रोकी जा सके।",
            isScam = true,
            clues = listOf(
                ScamClue("अति आवश्यक सूचना", "कृत्रिम घबराहट पैदा करना! बैंक अधिकारी कभी भी चेतावनी की शुरुआत में बड़े अक्षरों में भयानक भाषा का उपयोग नहीं करते।"),
                ScamClue("सीक्रेट पिन", "शून्य अधिकार नियम! वैध बैंक कभी भी फोन या संदेश पर आपका गुप्त पिन, पासवर्ड या सुरक्षा नंबर नहीं मांगेंगे।"),
                ScamClue("http://verify-mybank-portal-security.info", "असुरक्षित बाहरी पता: वास्तविक बैंक हमेशा सुरक्षित HTTPS प्रोटोकॉल वाले प्रमाणित पोर्टल पते का उपयोग करते हैं।"),
                ScamClue("24 घंटे के भीतर", "जल्दी की जालसाजी! समय सीमा देने का उद्देश्य आपकी तर्कशक्ति को बाईपास कर तुरंत कदम उठाने पर मजबूर करना है।"),
                ScamClue("कानूनी कार्रवाई", "धमकी भरी भाषा! बैंक कभी भी सामान्य एसएमएस के माध्यम से कानूनी कार्रवाई की धमकियाँ नहीं भेजते।")
            )
        ),
        2 to ScamTemplate(
            id = 2,
            title = "घर से काम, भारी कमाई का ऑफर",
            isSms = false,
            sender = "hiring@earn-smart-rapid-cash.agency",
            subject = "URGENT: पार्ट-टाइम आसान यूट्यूब टास्क ऑफर",
            body = "हम एक आधिकारिक वैश्विक टैलेंट एजेंट हैं। हमने आपका बायोडाटा देखा और आपको सिर्फ यूट्यूब वीडियो देखने और लाइक करने पर दैनिक 10,000 रुपये तक कमाने वाले असाइनमेंट की पेशकश करने में खुशी हो रही है! पहले के कौशल की कोई आवश्यकता नहीं है। अपना कार्यक्षेत्र शुरू करने के लिए 500 रुपये का रिफंडेबल सुरक्षा नामांकन शुल्क जमा करें।",
            isScam = true,
            clues = listOf(
                ScamClue("hiring@earn-smart-rapid-cash.agency", "संदिग्ध प्रेषक: वास्तविक कंपनियाँ अपने कॉरपोरेट ईमेल डोमेन का उपयोग करती हैं, न कि .agency जैसे संदिग्ध डोमेन का।"),
                ScamClue("10,000 रुपये", "अवास्तविक पुरस्कार: केवल वीडियो देखने जैसी छोटी चीज़ों के लिए भारी वेतन का दावा करना एक क्लासिक जाल है।"),
                ScamClue("500 रुपये का रिफंडेबल सुरक्षा नामांकन शुल्क", "नौकरी के बदले पैसे की शर्त: वास्तविक कंपनियां काम देने के नाम पर कभी किसी शुल्क की मांग नहीं करतीं।")
            )
        ),
        3 to ScamTemplate(
            id = 3,
            title = "अवितरित पार्सल एसएमएस चेतावनी",
            isSms = true,
            sender = "POST-OFFICE-CARE",
            body = "अमान्य पते के कारण आपकी पार्सल डिलीवरी रोक दी गई है। विवरण की पुष्टि करने और केवल 15 रुपये का मामूली पुनः डिलीवरी सीमा शुल्क भरने के लिए, तुरंत 12 घंटे के भीतर http://package-shipment-express-tracker.top पोर्टल फॉर्म भरें।",
            isScam = true,
            clues = listOf(
                ScamClue("POST-OFFICE-CARE", "अस्पष्ट पहचान नाम: जालसाज़ प्रेषक की असली खराब पहचान छिपाने के लिए अल्फ़ान्यूमेरिक नाम का उपयोग करते हैं।"),
                ScamClue("http://package-shipment-express-tracker.top", "हानिकारक लिंक सुधार: यह यूआरएल असुरक्षित होने के साथ-साथ असामान्य .top एक्सटेंशन का उपयोग करता है।"),
                ScamClue("केवल 15 रुपये", "मामूली शुल्क का झांसा: छोटा शुल्क इसलिए मांगा जाता है ताकि आप निश्चिंत होकर खुशी-खुशी अपने क्रेडिट कार्ड या वॉलेट का पिन डाल दें।")
            )
        ),
        4 to ScamTemplate(
            id = 4,
            title = "गूगल से जुड़ा सुरक्षा अलर्ट",
            isSms = false,
            sender = "security@google.com",
            subject = "सुरक्षा चेतावनी: नया साइन-इन पाया गया",
            body = "नई दिल्ली में उबंटू लिनक्स चलाने वाले कंप्यूटर पर एक नया लॉगिन सत्यापित किया गया है। यदि यह प्रयास आपके द्वारा ही किया गया है, तो आपको कुछ करने की जरूरत नहीं है। यदि यह आप नहीं हैं, तो कृपया सत्र को समाप्त करने के लिए अपने गूगल खाते के प्रमाणित सुरक्षा उपकरण पेज पर जाएं।",
            isScam = false,
            clues = emptyList()
        )
    )

    private val osintTranslations = mapOf(
        "Truecaller (Web)" to OsintTool(
            "ट्रूकॉलर (Truecaller Web)", 
            "अज्ञात फोन नंबरों को सत्यापित करें और संभावित स्पैम कॉल करने वालों की पहचान करें।", 
            "https://www.truecaller.com/"
        ),
        "VirusTotal" to OsintTool(
            "वायरसटोटल (VirusTotal)", 
            "मैलवेयर और अन्य उल्लंघनों का पता लगाने के लिए संदिग्ध फ़ाइलों, डोमेन, आईपी और यूआरएल का विश्लेषण करें।", 
            "https://www.virustotal.com/"
        ),
        "Have I Been Pwned" to OsintTool(
            "हॅव आई बीन प्वॉन्ड (Have I Been Pwned)", 
            "जांचें कि क्या आपका ईमेल पता या फोन नंबर डेटा उल्लंघन में लीक हुआ है।", 
            "https://haveibeenpwned.com/"
        ),
        "URLScan.io" to OsintTool(
            "यूआरएल स्कैन (URLScan.io)", 
            "किसी संदिग्ध वेबसाइट लिंक पर जाने से पहले उसके व्यवहार और सामग्री का सुरक्षित रूप से निरीक्षण करें।", 
            "https://urlscan.io/"
        ),
        "Sanchar Saathi" to OsintTool(
            "संचार साथी (Sanchar Saathi)", 
            "खोए हुए फोन को ब्लॉक करने और आपके नाम पर मोबाइल कनेक्शन चेक करने का सरकारी पोर्टल।", 
            "https://sancharsaathi.gov.in/"
        )
    )

    private val socialMediaGuidesTranslations = mapOf(
        "WhatsApp" to SocialMediaGuide(
            platform = "WhatsApp (व्हाट्सएप)",
            symptoms = listOf("दोस्त आपसे अजीब संदेश प्राप्त कर रहे हैं", "अचानक लॉग आउट हो गए", "भेजे गए संदेश गायब हैं"),
            recoverySteps = listOf(
                "अपने फोन नंबर के साथ व्हाट्सएप में साइन इन करें।",
                "एसएमएस के माध्यम से प्राप्त 6-अंकीय कोड दर्ज करके अपना नंबर सत्यापित करें।",
                "तुरंत टू-स्टेप वेरिफिकेशन (Two-Step Verification) सेट करें।",
                "अपने संपर्कों को सूचित करें कि आपका खाता हैक हो गया था।"
            ),
            supportLink = "https://faq.whatsapp.com/1131628260641795"
        ),
        "Instagram" to SocialMediaGuide(
            platform = "Instagram (इंस्टाग्राम)",
            symptoms = listOf("अज्ञात पोस्ट या कहानियां", "पासवर्ड बदल गया", "ईमेल/फोन बदल दिया गया"),
            recoverySteps = listOf(
                "ईमेल परिवर्तन को पूर्ववत करने के लिए 'security@mail.instagram.com' से संदेश के लिए अपना ईमेल जांचें।",
                "लॉगिन स्क्रीन से लॉगिन लिंक का अनुरोध करें।",
                "'नीड मोर हेल्प' विकल्प का उपयोग करके सहायता का अनुरोध करें।",
                "यदि कहा जाए तो वीडियो सेल्फी के माध्यम से अपनी पहचान सत्यापित करें।"
            ),
            supportLink = "https://help.instagram.com/149494825257596"
        ),
        "Facebook" to SocialMediaGuide(
            platform = "Facebook (फेसबुक)",
            symptoms = listOf("अज्ञात मित्र अनुरोध भेजे गए", "अजीब संदेश भेजे गए", "पासवर्ड/ईमेल बदल दिया गया"),
            recoverySteps = listOf(
                "ब्राउज़र पर www.facebook.com/hacked पर जाएं।",
                "अपना पासवर्ड बदलकर अपने खाते को सुरक्षित करने के लिए संकेतों का पालन करें।",
                "हाल की गतिविधि की समीक्षा करें।",
                "टू-फैक्टर ऑथेंटिकेशन चालू करें।"
            ),
            supportLink = "https://www.facebook.com/hacked"
        ),
        "Google / Gmail" to SocialMediaGuide(
            platform = "Google / Gmail (गूगल / जीमेल)",
            symptoms = listOf("गूगल से सुरक्षा अलर्ट", "गायब ईमेल", "अज्ञात लिंक्ड डिवाइस"),
            recoverySteps = listOf(
                "Google Account Recovery पेज पर जाएं।",
                "अपनी क्षमता अनुसार सुरक्षा प्रश्नों के उत्तर दें।",
                "अतिरिक्त उपकरणों से साइन आउट करें।",
                "अपना पासवर्ड बदलें और 2-Step Verification सक्षम करें।"
            ),
            supportLink = "https://accounts.google.com/signin/recovery"
        ),
        "X (Twitter)" to SocialMediaGuide(
            platform = "X (Twitter/ट्विटर)",
            symptoms = listOf("अनपेक्षित ट्वीट पोस्ट किए गए", "खाता लॉक कर दिया गया", "अज्ञात स्पैम खातों को फॉलो कर रहा है"),
            recoverySteps = listOf(
                "लॉगिन स्क्रीन के माध्यम से पासवर्ड रीसेट का अनुरोध करें।",
                "सेटिंग्स में किसी भी अपरिचित थर्ड-पार्टी ऐप्स से एक्सेस रद्द करें।",
                "यदि यह बदल दिया गया था तो अपना संबद्ध ईमेल पता अपडेट करें।",
                "टू-फैक्टर ऑथेंटिकेशन (2FA) चालू करें।"
            ),
            supportLink = "https://help.twitter.com/en/safety-and-security/twitter-account-hacked"
        ),
        "Snapchat" to SocialMediaGuide(
            platform = "Snapchat (स्नैपचैट)",
            symptoms = listOf("आपकी जानकारी के बिना आपके खाते से भेजे गए संदेश", "बार-बार लॉग आउट हो जाना", "दोस्तों को अजीब स्नैप मिलते हैं"),
            recoverySteps = listOf(
                "ईमेल या एसएमएस निर्देशों के माध्यम से तुरंत अपना पासवर्ड बदलें।",
                "सेटिंग्स में अपना ईमेल और फोन नंबर सत्यापित करें।",
                "2FA (Login Verification) सक्षम करें।",
                "टू-फैक्टर ऑथेंटिकेशन सेटिंग्स में अज्ञात उपकरणों को हटा दें।"
            ),
            supportLink = "https://help.snapchat.com/hc/en-us/articles/7012351225876-My-account-is-compromised"
        )
    )

    private val glossaryTranslations = mapOf(
        "Malware" to GlossaryTerm(
            term = "मैलवेयर (Malware)",
            definition = "भ्रामक या दुर्भावनापूर्ण सॉफ़्टवेयर का संक्षिप्त रूप, यह एक ऐसा प्रोग्राम या फ़ाइल है जो कंप्यूटर उपयोगकर्ता के लिए हानिकारक है। इसमें वायरस, कीड़े (worms), ट्रोजन हॉर्स और स्पाईवेयर शामिल हैं।"
        ),
        "Phishing" to GlossaryTerm(
            term = "फ़िशिंग (Phishing)",
            definition = "एक साइबर अपराध जहां हमलावर ईमेल, संदेश या फोन कॉल में एक भरोसेमंद संस्था होने का नाटक करके लोगों को पासवर्ड या क्रेडिट कार्ड नंबर जैसी संवेदनशील जानकारी प्रकट करने के लिए बरगलाते हैं।"
        ),
        "MFA (Multi-Factor Authentication)" to GlossaryTerm(
            term = "MFA (मल्टी-फैक्टर ऑथेंटिकेशन)",
            definition = "एक सुरक्षा उपाय जिसके लिए आपको किसी खाते तक पहुंचने के लिए पहचान के दो या अधिक रूप प्रदान करने की आवश्यकता होती है, आमतौर पर एक पासवर्ड और आपके फोन पर भेजा गया एक कोड।"
        ),
        "End-to-End Encryption" to GlossaryTerm(
            term = "एंड-टू-एंड एन्क्रिप्शन",
            definition = "सुरक्षित संचार की एक विधि जो तीसरे पक्ष को डेटा तक पहुंचने से रोकती है जब इसे एक एंड सिस्टम या डिवाइस से दूसरे में स्थानांतरित किया जाता है। केवल प्रेषक और प्राप्तकर्ता ही संदेश पढ़ सकते हैं।"
        ),
        "Brute-Force Attack" to GlossaryTerm(
            term = "ब्रूट-फोर्स अटैक",
            definition = "एक हैकिंग विधि जो पासवर्ड, लॉगिन क्रेडेंशियल और एन्क्रिप्शन कुंजियों को क्रैक करने के लिए परीक्षण और त्रुटि का उपयोग करती है। हमलावर का सॉफ्टवेयर बस हर संभव संयोजन की कोशिश करता है जब तक कि उसे सही नहीं मिल जाता।"
        ),
        "Ransomware" to GlossaryTerm(
            term = "रैनसमवेयर (Ransomware)",
            definition = "एक प्रकार का दुर्भावनापूर्ण सॉफ़्टवेयर जिसे कंप्यूटर सिस्टम या फ़ाइलों तक पहुंच को तब तक अवरुद्ध करने के लिए डिज़ाइन किया गया है जब तक कि पैसे की राशि का भुगतान नहीं किया जाता है।"
        ),
        "Social Engineering" to GlossaryTerm(
            term = "सोशल इंजीनियरिंग",
            definition = "तकनीकी हैकिंग विधियों का उपयोग करने के बजाय लोगों को कार्रवाई करने या गोपनीय जानकारी को उजागर करने के लिए मनोवैज्ञानिक हेरफेर।"
        ),
        "VPN (Virtual Private Network)" to GlossaryTerm(
            term = "VPN (वर्चुअल प्राइवेट नेटवर्क)",
            definition = "एक ऐसी सेवा जो सार्वजनिक इंटरनेट जैसे कम सुरक्षित नेटवर्क पर एक सुरक्षित, एन्क्रिप्टेड कनेक्शन बनाती है। यह आपका आईपी (IP) पता छुपाता है और आपके इंटरनेट ट्रैफ़िक को एन्क्रिप्ट करता है।"
        ),
        "Zero-Day Exploit" to GlossaryTerm(
            term = "ज़ीरो-डे एक्सप्लॉइट (Zero-Day Exploit)",
            definition = "एक साइबर हमला जो उसी दिन होता है जब सॉफ्टवेयर में किसी कमजोरी का पता चलता है। सॉफ़्टवेयर निर्माता को फ़िक्स या पैच बनाने का मौका मिलने से पहले ही इसका शोषण किया जाता है।"
        ),
        "Keystroke Logger (Keylogger)" to GlossaryTerm(
            term = "कीस्ट्रोक लॉगर (Keylogger)",
            definition = "एक प्रकार की निगरानी तकनीक जो आपके कीबोर्ड पर आपके द्वारा किए गए हर कीस्ट्रोक को रिकॉर्ड करती है, जिसका उपयोग अक्सर साइबर अपराधियों द्वारा पासवर्ड और संवेदनशील डेटा चुराने के लिए किया जाता है।"
        )
    )
}
