package com.example.data

object AppData {
    val whatIsCyberFraudText = """
        Cyber fraud, or internet fraud, involves using digital platforms to deceive individuals and organizations into parting with their money, personal information, or assets. In today's highly connected world, digital crimes have evolved from simple email scams into highly sophisticated operations targeting specific vulnerabilities.
        
        Cybercriminals use deceptive emails, fake websites, malicious links, and social engineering tricks to exploit human psychology. They understand that fear, greed, and urgency make people bypass logical thinking. The impact of cyber fraud extends beyond financial loss; it causes severe emotional distress, loss of privacy, and damage to personal and professional reputation.
        
        It is fundamentally important to be proactive rather than reactive. Constant vigilance, a fundamental understanding of digital safety mechanisms, and an inherent skepticism towards unsolicited digital communications form the core pillars of a strong personal cyber security defense strategy.
    """.trimIndent()
    
    val howCriminalsWorkText = """
        1. Phishing: Attackers cast a wide net by sending mass emails pretending to be a legitimate organization. They forge the sender address, manipulate logos, and create a sense of urgency to steal credentials or inject malware.
        2. Smishing & Vishing: Scammers use SMS (Smishing) to trick you into clicking malicious links designed to silently download malware onto your device. In Voice Phishing (Vishing), they make highly convincing phone calls, often impersonating police officers, bank executives, or courier personnel.
        3. Social Engineering: The art of human manipulation. Instead of hacking systems, criminals hack human emotions. They create fake emergencies, offer unbelievable rewards, or exploit your natural helpfulness to make you divulge confidential information. 
        4. Dark Patterns & Malvertising: Fraudsters inject malicious advertisements into legitimate websites or create deceptive UI elements (dark patterns) that trick users into agreeing to hidden subscriptions or downloading harmful apps.
    """.trimIndent()

    val fraudTypes = listOf(
        Article(
            title = "Fake App & APK Installation Fraud",
            description = "Scammers trick you into downloading malicious apps outside the official Play Store. These apps steal OTPs and banking data.",
            example = "You receive a message from customer care asking you to download a 'KYC Verification' APK sent directly on WhatsApp. Once installed, it reads all your SMS.",
            prevention = listOf("Never install APKs from WhatsApp or unknown links.", "Only install apps from the Google Play Store.", "Check app permissions carefully."),
            warning = "If an app asks for SMS or accessibility permissions unnecessarily, delete it immediately."
        ),
        Article(
            title = "Banking Fraud",
            description = "Includes ATM Fraud, Debit/Credit Card Fraud. Criminals steal card details or PINs using skimmers or deceptive calls.",
            example = "A person calls pretending to be your bank manager saying your card is blocked and asks for the 16-digit number, CVV, and OTP to unblock it.",
            prevention = listOf("Never share PIN, CVV or OTP", "Block card immediately if lost", "Use virtual cards for online transactions"),
            warning = "Banks never ask for your PIN, CVV, or OTP on phone calls."
        ),
        Article(
            title = "UPI Fraud",
            description = "Involves QR Code Scam, Fake Payment Screenshots, and Collect Request Scams. Scammers trick you into sending money instead of receiving it.",
            example = "You list an item on OLX. A buyer agrees to buy it and says they are sending a QR code for payment. You scan it and enter your PIN, losing money.",
            prevention = listOf("You do NOT need to enter your UPI PIN to receive money.", "Always check the direction of payment in the app.", "Do not trust fake SMS alerts."),
            warning = "Entering your UPI PIN ALWAYS deducts money from your account."
        ),
        Article(
            title = "Social Media Fraud",
            description = "Fake profiles, impersonation, and romance scams. Hackers take over accounts to ask friends for emergency funds.",
            example = "You get a message from a friend's Facebook account saying they are in the hospital and desperately need 10,000 RS.",
            prevention = listOf("Call the person directly to verify.", "Use Two-factor authentication (2FA).", "Do not accept requests from unknown people."),
            warning = "Always double-check the identity before transferring money to friends/family claiming an emergency."
        ),
        Article(
            title = "Investment Fraud",
            description = "Promises of doubling money in days, fake stock market tips, crypto scams.",
            example = "A Telegram group admin promises guaranteed 200% returns in crypto trading. After you deposit money, they block you.",
            prevention = listOf("If it sounds too good to be true, it probably is.", "Invest only through SEBI registered platforms.", "Never share Demat credentials."),
            warning = "There is no magic trick to double your money overnight."
        ),
        Article(
            title = "Job Fraud",
            description = "Fake job offers, work from home task scams. Victims are asked to pay registration fees or invest money to get tasks.",
            example = "You receive a WhatsApp message offering a part-time job liking YouTube videos. Initially, they pay you a small amount, then ask for a 'premium' upgrade fee.",
            prevention = listOf("Never pay money to get a job.", "Verify the company credentials independently.", "Do not download apps sent via unknown links."),
            warning = "Legitimate companies do not ask candidates to pay for jobs."
        ),
        Article(
            title = "Recovering a Hacked Android Phone",
            description = "Steps to take if your phone is hacked, running slow, or showing strange pop-ups.",
            example = "Your phone starts sending messages on its own, the battery drains extremely fast, or unfamiliar apps appear on your screen.",
            prevention = listOf("Immediately disconnect from Wi-Fi and mobile data.", "Boot into Safe Mode and uninstall unknown apps.", "Run a scan using Play Protect.", "If nothing works, backup essential files (videos/photos) and perform a Factory Reset."),
            warning = "Change all your passwords (Google, Banking) immediately from a DIFFERENT, safe device."
        ),
        Article(
            title = "Recovering Deleted Data",
            description = "Losing precious photos or documents can be stressful. Here is how you can recover them safely.",
            example = "You accidentally deleted an important folder or photos from your gallery.",
            prevention = listOf("Check the 'Trash' or 'Recently Deleted' folder in your Gallery or Google Photos (usually kept for 30-60 days).", "Check Google Drive / OneDrive backups.", "Connect to a PC and use trusted recovery software like Recuva (for SD Cards).", "Do NOT download sketchy 'Data Recovery' mobile apps that ask for strange permissions."),
            warning = "Avoid saving new files to your phone immediately after data loss, as it might overwrite the deleted data."
        ),
        Article(
            title = "How to Recover Stolen Bank Money",
            description = "Crucial immediate steps to take if money is fraudulently debited from your bank account.",
            example = "You receive an SMS saying ₹50,000 was withdrawn, but you never made the transaction.",
            prevention = listOf("Call 1930 immediately (National Cyber Crime Helpline). Golden hour is within 1-2 hours.", "Call your bank customer care to freeze your debit card and block the account.", "File an official complaint on cybercrime.gov.in.", "Submit a written dispute form at your bank branch within 3 days to limit your liability."),
            warning = "The faster you report to 1930 and your bank, the higher the chances of freezing the scammer's receiving account."
        ),
        Article(
            title = "PC Hacked Recovery",
            description = "Step-by-step guide to recover your computer if it has been hacked or infected by malware/ransomware.",
            example = "Your cursor moves on its own, ransomware encrypts your files demanding money, or fake antivirus pop-ups appear persistently.",
            prevention = listOf("Immediately disconnect the PC from the internet (unplug Ethernet, turn off Wi-Fi).", "Do NOT turn off the PC if a ransomware screen is visible, sometimes memory dumps can save encryption keys, but quarantine it.", "Boot into Windows Safe Mode.", "Run a full system scan using Windows Defender or Malwarebytes offline.", "If deeply infected, backup non-executable files to an external drive and perform a fresh Windows installation."),
            warning = "Never pay the ransom. There is no guarantee you will get your files back."
        ),
        Article(
            title = "Viral Photo Report",
            description = "What to do when someone is circulating your private or morphed photos on social media without consent.",
            example = "A cyberbully or scammer creates an inappropriate morphed image of you and threatens to send it to your contacts.",
            prevention = listOf("Do not panic and do NOT delete the chat. Take screenshots of the profile, the photo, and any threatening messages. Save profile URLs.", "Report the post and the account immediately using the platform's native reporting tool (e.g., Instagram/Facebook report button).", "Go to cybercrime.gov.in and file a complaint under the Women/Child section for severe cases.", "Block the offender and alert your close friends/family about the fake morphed image so they do not fall for the blackmail."),
            warning = "Never pay scammers who threaten to leak photos (sextortion). They will only ask for more."
        ),
        Article(
            title = "Fake Profile Takedown",
            description = "Steps to permanently delete fake accounts impersonating you on Instagram, Facebook, or Twitter.",
            example = "Someone creates an Instagram account using your name and photos and starts messaging your friends for money.",
            prevention = listOf("Report the account for 'Impersonation' directly on the platform.", "Ask at least 5-10 friends to also report the account for 'pretending to be someone I know'.", "On Instagram: Fill out the official Impersonation form in the Help Center specifying you are the real person (requires an ID).", "Put up a story on your real account warning your followers not to accept requests from the fake ID."),
            warning = "Platforms react faster when multiple users report an account simultaneously."
        ),
        Article(
            title = "Email Recovery",
            description = "How to recover an email account (Gmail, Yahoo, Outlook) if you forgot the password or it got hacked.",
            example = "You cannot log into your Gmail, and the recovery phone number is changed to an unknown number.",
            prevention = listOf("Go to the login page and click 'Forgot password?'.", "Try a familiar Wi-Fi network and device you normally use to log in; Google recognizes trusted devices.", "If the hacker changed recovery options, keep clicking 'Try another way'.", "Fill out the detailed Microsoft/Google Account Recovery form providing exact dates of account creation and previous passwords.", "Secure it immediately with 2FA using an Authenticator app once recovered."),
            warning = "Always verify the recovery email and phone number are exclusively yours and update them if you change numbers."
        ),
        Article(
            title = "Lost Mobile Recovery",
            description = "What to do if your mobile phone is lost or stolen. Steps to block the phone and prevent misuse of your bank accounts.",
            example = "You lost your phone in the market or it was stolen from your pocket.",
            prevention = listOf("Use another phone to immediately call your bank and block your SIM and UPI.", "Go to android.com/find (Google Find My Device) and remotely erase your phone's data.", "File an FIR or log an e-FIR on the police website.", "Go to CEIR.gov.in (Central Equipment Identity Register) website and register a block request using your IMEI number and police complaint."),
            warning = "Do not wait to see if someone returns it. Block your SIM & UPI instantly."
        )
    )

    val preventionTips = listOf(
        "Never Share OTP: Not with bank officials, not with police, not with customer care. OTP is strictly confidential.",
        "Verify Before Payment: Always double-check UPI IDs, merchant names, and amounts before hitting send.",
        "Create Fortified Passwords: Use a complex combination of uppercase, lowercase letters, numbers, and symbols. Avoid using birthdays or names.",
        "Enable Two-Factor Authentication (2FA): Add an extra layer of security on your emails, social media, and banking apps.",
        "Scrutinize Unknown Links: Avoid clicking on links received via SMS, WhatsApp, or Email, especially those claiming package delivery errors or bank account blocks.",
        "Use Official Stores: Install Apps ONLY from trusted sources like Google Play Store or Apple App Store. Never install direct APK files.",
        "Report Promptly: If compromised, immediately freeze your accounts and report the incident to 1930 and cybercrime.gov.in."
    )

    val stories = listOf(
        FraudStory(
            title = "The Olx QR Code Deception",
            summary = "A young college student lost ₹20,000 trying to sell an old bicycle online through social engineering.",
            detailedStory = "Rahul listed his old bicycle on a popular classified site for ₹5,000. Within minutes, a 'buyer' called, claiming to be an army officer. The buyer agreed to the price instantly without bargaining and requested to pay via Google Pay to 'lock the deal'. He sent a QR code on WhatsApp and instructed Rahul to scan it, claiming it was a special 'merchant code' to receive funds securely. Unaware that scanning a QR code and entering a PIN is exclusively an authorization to SEND money, Rahul followed the instructions. Instantly, ₹20,000 was debited from his account. The scammer had manipulated the QR code for a much higher amount, exploiting Rahul's eagerness to close the sale."
        ),
        FraudStory(
            title = "The Part-Time YouTube Task Trap",
            summary = "A highly educated working professional lost her entire life savings of ₹5 Lakhs to an intricate Telegram job scam.",
            detailedStory = "Sneha received a polite WhatsApp message offering easy supplementary income by simply liking and subscribing to specific corporate YouTube videos. Skeptical but curious, she completed the first three tasks. To her surprise, she immediately received ₹500 in her bank account. This built immense trust. She was then added to an exclusive 'VIP Telegram Group' consisting of hundreds of fake members actively sharing screenshots of huge payouts. The group admin presented a 'Prepaid Task', requiring her to deposit ₹10,000 to unlock higher commission rates. She deposited it, and her virtual dashboard showed a massive profit. However, to withdraw it, she had to complete a 'chain of tasks', requiring deposits of ₹50,000, then ₹2 Lakhs, and so on. By the time she realized it was a sunk-cost trap, she had depleted her ₹5 Lakhs savings, and the scammers deleted the group."
        ),
         FraudStory(
            title = "The Digital Arrest Extortion",
            summary = "An elderly retired teacher was extorted for ₹8 Lakhs by criminals impersonating CBI and Customs officials.",
            detailedStory = "Mr. Sharma received a menacing automated phone call claiming an illegal FedEx package containing narcotics was intercepted at Mumbai customs under his name. The call was transferred to a 'CBI Officer' who conducted a fake interrogation via a Skype video call. The scammers were sitting in a room dressed like police officers with a fake national emblem in the background. They claimed Mr. Sharma was under 'Digital Arrest' and threatened him with immediate jail time unless he transferred his funds to a 'Secure RBI Verification Account' for an audit. Terrified and isolated for 8 continuous hours on the video call, he broke his fixed deposits and transferred ₹8 Lakhs. The scammers vanished immediately after receiving the funds."
        )
    )

    val news = listOf(
        NewsItem(
            title = "New AI Deepfake Voice Cloning Scams Targeting Grandparents", 
            date = "2023-11-20", 
            summary = "Highly sophisticated scammers are taking seconds of audio from social media videos to clone the voices of young adults using AI. They use these cloned voices to call elderly relatives, faking horrific accidents or legal emergencies to extort large sums of money. Authorities advise setting up a family safe-word to verify identities."
        ),
        NewsItem(
            title = "Major Inter-State OTP Scam Syndicate Busted in Pan-India Raid", 
            date = "2023-11-18", 
            summary = "A massive coordinated law enforcement raid dismantled a highly organized gang operating out of fake corporate call centers. The syndicate was responsible for executing widespread KYC update scams via SMS links, leading to the compromise of thousands of bank accounts. Over 500 mobile phones and hundreds of fake SIM cards were seized."
        ),
        NewsItem(
            title = "Government Executes Blanket Ban on Malicious Instant Loan Apps", 
            date = "2023-11-15", 
            summary = "In a major crackdown on digital extortion, the central government has ordered internet service providers and app stores to completely block access to over 100 unregulated micro-loan applications. These apps were found illegally scraping users' contact lists and photo galleries to blackmail them into paying exorbitant hidden interest rates."
        )
    )

    val quizQuestions = listOf(
        QuizQuestion("Do you need to enter your UPI PIN to receive money?", listOf("Yes", "No", "Sometimes", "Depends on the bank"), 1),
        QuizQuestion("What should you do if your bank calls asking for your OTP to block a compromised card?", listOf("Give it immediately", "Ask for their ID first", "Hang up and call the bank's official customer care", "Share only the first 3 digits"), 2),
        QuizQuestion("You get a message: 'Your electricity will be disconnected tonight. Call this number.' What is this?", listOf("Legitimate warning from the electricity board", "A standard procedure", "A common phishing scam", "A billing error"), 2),
        QuizQuestion("Which of these is a strong password?", listOf("password123", "mohan1990", "MynameisRahul", "P@ss!W0rd#987*"), 3),
        QuizQuestion("Who should you call to report a cybercrime in India?", listOf("100", "1930", "101", "108"), 1)
    )

    val scamTemplates = listOf(
        ScamTemplate(
            id = 1,
            title = "Bank Account Block Threat",
            isSms = true,
            sender = "ID-93041-ALERT",
            body = "URGENT ALERT: Your bank account has been locked due to suspicious login attempts. To restore access and keep using your card, click to verify your secret PIN and full identity profile at http://verify-mybank-portal-security.info immediately within 24 hours to prevent official legal actions.",
            isScam = true,
            clues = listOf(
                ScamClue("URGENT ALERT", "Artificial panic! Serious alerts or messages from bank authorities never rely on pure uppercase fearmongering to start their notifications."),
                ScamClue("secret PIN", "Zero authority rules! Authentic banks explicitly clarify they will never requested your secret PIN, credit password or security numbers."),
                ScamClue("http://verify-mybank-portal-security.info", "Unsecure external address: Real Indian or international banks only execute services on domain suffixes with HTTPS security and authenticated internal portals."),
                ScamClue("within 24 hours", "Urgency Trap! Pushing you to execute immediately is used to bypass your logical caution and critical thinking."),
                ScamClue("prevent official legal actions", "Extortion language! Banks never warn you with aggressive legal punishments through raw SMS channels.")
            )
        ),
        ScamTemplate(
            id = 2,
            title = "Work-from-Home High Paying Offer",
            isSms = false,
            sender = "hiring@earn-smart-rapid-cash.agency",
            subject = "URGENT: Part-time Easy Youtube Task Offer",
            body = "We are an official global talent agent. We saw your resumes and are happy to offer a dynamic assignment earning high commissions up to 10,000 RS daily just for watching or liking specific YouTube video channels! Prior skills are totally empty. To unlock your workspace, please pay a fully refundable safety enrollment fee of 500 RS to verified payment credentials inside.",
            isScam = true,
            clues = listOf(
                ScamClue("hiring@earn-smart-rapid-cash.agency", "Fishy sender: Genuine corporates communicate strictly via corporate domains, never suspicious domains like .agency or non-standard suffix addresses."),
                ScamClue("10,000 RS daily", "Unrealistic reward check: High commissions matching major engineering salaries for trivial actions (like 'liking' videos) is a classic bait."),
                ScamClue("pay a fully refundable safety enrollment fee of 500 RS", "Payment for hire bait: Authentic businesses with real career opportunities never demand candidates to pay registration, hardware, or startup fees.")
            )
        ),
        ScamTemplate(
            id = 3,
            title = "Unclaimed Package SMS Delivery",
            isSms = true,
            sender = "POST-OFFICE-CARE",
            body = "Your package delivery was suspended immediately owing to invalid address characters. To confirm details and pay a simple, low re-delivery custom balance of 15 RS, immediately fill the portal form http://package-shipment-express-tracker.top within 12 hours.",
            isScam = true,
            clues = listOf(
                ScamClue("POST-OFFICE-CARE", "Vague identifier name: Spoofed alphanumeric strings mask the actual malicious sender identity."),
                ScamClue("http://package-shipment-express-tracker.top", "Malicious link direction: Uses an unsecure HTTP URL coupled with highly unusual dot-top (.top) extensions."),
                ScamClue("pay a simple, low re-delivery custom balance of 15 RS", "Micro-charge fishing: Demanding a tiny fee is designed to make you complacent, so you voluntarily enter your credit card or payment credentials.")
            )
        ),
        ScamTemplate(
            id = 4,
            title = "Google Linked Account Activity Status",
            isSms = false,
            sender = "security@google.com",
            subject = "Security Alert: New sign-in detected",
            body = "A new login attempt was verified on an active computer running Ubuntu Linux in New Delhi. If this sign-in was indeed initiated by your workstation, you don't need to take further steps. If this wasn't you, please navigate into the authentic device overview page inside your Google Account to safely unlink the session.",
            isScam = false,
            clues = emptyList()
        )
    )

    val osintLinks = listOf(
        OsintTool(
            "Truecaller (Web)", 
            "Verify unknown phone numbers and identify potential spam callers.", 
            "https://www.truecaller.com/"
        ),
        OsintTool(
            "VirusTotal", 
            "Analyze suspicious files, domains, IPs, and URLs to detect malware and other breaches.", 
            "https://www.virustotal.com/"
        ),
        OsintTool(
            "Have I Been Pwned", 
            "Check if your email address or phone number has been compromised in a data breach.", 
            "https://haveibeenpwned.com/"
        ),
        OsintTool(
            "URLScan.io", 
            "Safely inspect the behavior and content of a suspicious website link before visiting it.", 
            "https://urlscan.io/"
        ),
        OsintTool(
            "Sanchar Saathi", 
            "Official Govt Portal to block lost phones & check mobile connections in your name.", 
            "https://sancharsaathi.gov.in/"
        )
    )
    val socialMediaGuides = listOf(
        SocialMediaGuide(
            platform = "WhatsApp",
            symptoms = listOf("Friends receiving weird messages from you", "Logged out unexpectedly", "Missing sent messages"),
            recoverySteps = listOf(
                "Sign in into WhatsApp with your phone number.",
                "Verify your phone number by entering the 6-digit code you receive via SMS.",
                "Set up Two-Step Verification (Settings > Account > Two-step verification) immediately.",
                "Inform your contacts that your account was compromised."
            ),
            supportLink = "https://faq.whatsapp.com/1131628260641795"
        ),
        SocialMediaGuide(
            platform = "Instagram",
            symptoms = listOf("Unknown posts or stories", "Password changed", "Email/Phone changed"),
            recoverySteps = listOf(
                "Check your email for a message from 'security@mail.instagram.com' to undo email changes.",
                "Request a login link from the login screen (Get help logging in).",
                "Request a security code or support using the 'Need more help?' option.",
                "Verify your identity via a video selfie if prompted."
            ),
            supportLink = "https://help.instagram.com/149494825257596"
        ),
        SocialMediaGuide(
            platform = "Facebook",
            symptoms = listOf("Unexpected friend requests sent", "Suspicious messages sent", "Password/Email altered"),
            recoverySteps = listOf(
                "Go to www.facebook.com/hacked on a browser.",
                "Follow the prompts to secure your account by changing your password.",
                "Review recent activity and undo unauthorized actions.",
                "Turn on Two-Factor Authentication."
            ),
            supportLink = "https://www.facebook.com/hacked"
        ),
        SocialMediaGuide(
            platform = "Google / Gmail",
            symptoms = listOf("Security alerts from Google", "Missing emails", "Unknown linked devices"),
            recoverySteps = listOf(
                "Go to the Google Account Recovery page.",
                "Answer the security questions as best as you can.",
                "Review device activity in your Google Account security settings and sign out of unknown devices.",
                "Change your password and enable 2-Step Verification."
            ),
            supportLink = "https://accounts.google.com/signin/recovery"
        ),
        SocialMediaGuide(
            platform = "X (Twitter)",
            symptoms = listOf("Unexpected tweets posted", "Account locked", "Following unknown spam accounts"),
            recoverySteps = listOf(
                "Request a password reset via the login screen.",
                "Revoke access from any unrecognized third-party apps in Settings.",
                "Update your associated email address if it was changed.",
                "Turn on Two-Factor Authentication via text or authenticator app."
            ),
            supportLink = "https://help.twitter.com/en/safety-and-security/twitter-account-hacked"
        ),
        SocialMediaGuide(
            platform = "Snapchat",
            symptoms = listOf("Messages sent from your account without you knowing", "You keep having to log back in", "Friends get weird snaps"),
            recoverySteps = listOf(
                "Change your password immediately via Email or SMS instructions.",
                "Verify your email address and phone number in settings.",
                "Enable 2FA (Login Verification).",
                "Forget devices you don't recognize in the Two-Factor Auth settings."
            ),
            supportLink = "https://help.snapchat.com/hc/en-us/articles/7012351225876-My-account-is-compromised"
        )
    )

    val glossaryTerms = listOf(
        GlossaryTerm(
            term = "Malware",
            definition = "Short for malicious software, it's a program or file that is harmful to a computer user. This includes viruses, worms, Trojan horses, and spyware."
        ),
        GlossaryTerm(
            term = "Phishing",
            definition = "A cybercrime where attackers trick people into revealing sensitive information, like passwords or credit card numbers, by pretending to be a trustworthy entity in an email, message, or phone call."
        ),
        GlossaryTerm(
            term = "MFA (Multi-Factor Authentication)",
            definition = "A security measure that requires you to provide two or more forms of identification to access an account, typically a password and a code sent to your phone."
        ),
        GlossaryTerm(
            term = "End-to-End Encryption",
            definition = "A method of secure communication that prevents third parties from accessing data while it's transferred from one end system or device to another. Only the sender and receiver can read the message."
        ),
        GlossaryTerm(
            term = "Brute-Force Attack",
            definition = "A hacking method that uses trial and error to crack passwords, login credentials, and encryption keys. The attacker's software simply tries every possible combination until it finds the right one."
        ),
        GlossaryTerm(
            term = "Ransomware",
            definition = "A type of malicious software designed to block access to a computer system or files until a sum of money is paid."
        ),
        GlossaryTerm(
            term = "Social Engineering",
            definition = "The psychological manipulation of people into performing actions or divulging confidential information rather than using technical hacking methods."
        ),
        GlossaryTerm(
            term = "VPN (Virtual Private Network)",
            definition = "A service that creates a secure, encrypted connection over a less secure network, such as the public internet. It hides your IP address and encrypts your internet traffic."
        ),
        GlossaryTerm(
            term = "Zero-Day Exploit",
            definition = "A cyber attack that occurs on the same day a weakness is discovered in software. It's exploited before the software creator has a chance to create a fix or patch."
        ),
        GlossaryTerm(
            term = "Keystroke Logger (Keylogger)",
            definition = "A type of surveillance technology that records every keystroke you make on your keyboard, often used by cybercriminals to steal passwords and sensitive data."
        )
    )

    val securityTips = listOf(
        SecurityTip(
            title = "Look Closer at the Sender's Domain",
            titleHi = "भेजने वाले का डोमेन ध्यान से देखें",
            description = "Phishing emails often use sender addresses designed to look like authentic corporations with minor alterations (e.g. support@paypa1.com instead of paypal.com). Always check the exact text before trusting it.",
            descriptionHi = "फ़िशिंग ईमेल अक्सर भेजने वाले के ऐसे पते का उपयोग करते हैं जो मामूली बदलावों (जैसे paypal.com के बजाय support@paypa1.com) के साथ प्रामाणिक निगमों जैसे दिखते हैं। विश्वास करने से पहले हमेशा स्पेलिंग की जांच करें।",
            actionText = "Verify Domain",
            actionTextHi = "डोमेन सत्यापित करें",
            category = "Domain Spoofing",
            categoryHi = "डोमेन स्पूफिंग"
        ),
        SecurityTip(
            title = "Beware of Artificial Urgency Traps",
            titleHi = "कृत्रिम आपातकालीन खतरों से सावधान रहें",
            description = "Scammers use immediate deadlines (such as 'Your account will be blocked inside 2 hours') to panic you into revealing critical credentials. Stand steady and call the official support number.",
            descriptionHi = "स्कैमर आपको डराने के लिए तत्काल समय सीमा (जैसे '2 घंटे में आपका खाता ब्लॉक हो जाएगा') का उपयोग करते हैं ताकि आप हड़बड़ी में क्रेडेंशियल साझा कर दें। शांत रहें और बैंक के आधिकारिक नंबर पर कॉल करें।",
            actionText = "Detect Panic",
            actionTextHi = "पैनिक पहचानें",
            category = "Social Engineering",
            categoryHi = "सोशल इंजीनियरिंग"
        ),
        SecurityTip(
            title = "Banks Will Never Request PINs or OTPs",
            titleHi = "बैंक कभी भी PIN या OTP नहीं मांगेंगे",
            description = "Regardless of how convincing or formal a phone call or SMS is, bank personnel will never ask you for confidential details like OTPs, CVV codes, or net banking passwords.",
            descriptionHi = "कोई फ़ोन कॉल या एसएमएस कितना भी आश्वस्त करने वाला या औपचारिक क्यों न हो, बैंक अधिकारी आपसे कभी भी ओटीपी, सीवीवी कोड या नेट बैंकिंग पासवर्ड जैसे गोपनीय विवरण नहीं मांगेंगे।",
            actionText = "Protect Secret Code",
            actionTextHi = "सीक्रेट कोड बचाएं",
            category = "Vishing Secrets",
            categoryHi = "विशिंग सीक्रेट्स"
        ),
        SecurityTip(
            title = "Safely Inspect Suspicious Links Offline",
            titleHi = "संदेहास्पद लिंक्स की ऑफ़लाइन जांच करें",
            description = "Do not blindly click random links sent in unsolicited messages. Use dedicated tools (like URLScan or VirusTotal in OSINT screen) to scan their integrity before loading them in your mobile browser.",
            descriptionHi = "अअज्ञात संदेशों में भेजे गए किसी भी लिंक पर सीधे क्लिक न करें। मोबाइल ब्राउज़र में लोड करने से पहले उनकी सत्यता जांचने के लिए (OSINT स्क्रीन में उपलब्ध URLScan या VirusTotal) टूल्स का उपयोग करें।",
            actionText = "Scan URL Safely",
            actionTextHi = "यूआरएल सेफ स्कैन करें",
            category = "Link Phishing",
            categoryHi = "लिंक फ़िशिंग"
        ),
        SecurityTip(
            title = "Entering UPI PIN Deducts Money",
            titleHi = "UPI PIN दर्ज करने से पैसे कटते हैं",
            description = "A golden rule of digital payment systems in India: You exclusively require your UPI PIN to SEND money, never to RECEIVE money or scratch card rewards.",
            descriptionHi = "भारत में डिजिटल भुगतान प्रणालियों का एक स्वर्ण नियम: आपको पैसे भेजने के लिए विशेष रूप से अपने यूपीआई पिन की आवश्यकता होती है, पुरस्कार या धन प्राप्त करने के लिए कभी नहीं।",
            actionText = "Review Payment Rule",
            actionTextHi = "पेमेंट नियम देखें",
            category = "UPI Defense",
            categoryHi = "यूपीआई सुरक्षा"
        ),
        SecurityTip(
            title = "Never Install Direct APKs Sent in Chats",
            titleHi = "चैट में भेजे गए सीधे APK इंस्टॉल न करें",
            description = "Scammers send utility update files (.apk) on WhatsApp under fake customer support guises. These apps run keyloggers to capture bank passwords and read your security texts.",
            descriptionHi = "स्कैमर व्हाट्सऐप पर फर्जी कस्टमर सपोर्ट बनकर यूटिलिटी अपडेट फाइलें (.apk) भेजते हैं। ये ऐप बैंक के पासवर्ड और आपकी सुरक्षा एसएमएस चोरी करने के लिए कीलॉगर चलाते हैं।",
            actionText = "Check App Safety",
            actionTextHi = "ऐप सुरक्षा जांचें",
            category = "APK Malware Protection",
            categoryHi = "एपीके मैलवेयर से बचाव"
        ),
        SecurityTip(
            title = "Activate App-Based Two-Factor Auth",
            titleHi = "ऐप-आधारित टू-फैक्टर ऑथेंटिकेशन ऑन करें",
            description = "Avoid relying solely on SMS for authentication. Use standard authenticator apps (such as Google Authenticator) to protect your online emails and corporate cloud portals.",
            descriptionHi = "सत्यापन के लिए केवल एसएमएस पर निर्भर रहने से बचें। अपने ईमेल क्रेडेंशियल्स और बैंकिंग खातों की सुरक्षा के लिए संकेत ऑथेंटिकेटर ऐप्स (जैसे Google Authenticator) का उपयोग करें।",
            actionText = "Secure Accounts",
            actionTextHi = "खातों को सुरक्षित करें",
            category = "Double Shielding",
            categoryHi = "डबल सुरक्षा"
        )
    )
}

data class SecurityTip(
    val title: String,
    val titleHi: String,
    val description: String,
    val descriptionHi: String,
    val actionText: String,
    val actionTextHi: String,
    val category: String,
    val categoryHi: String
)

data class GlossaryTerm(
    val term: String,
    val definition: String
)

data class SocialMediaGuide(
    val platform: String,
    val symptoms: List<String>,
    val recoverySteps: List<String>,
    val supportLink: String
)

data class OsintTool(

    val title: String,
    val description: String,
    val url: String
)
