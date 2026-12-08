package com.proximity.app.ui.terms

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.core.view.WindowCompat
import com.proximity.app.R
import com.proximity.app.dependency.appServices
import com.proximity.app.theme.AppTheme

class PrivacyPolicyScreen : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        val services = appServices()

        setContent {
            val settings by services.preferencesStore.settingsFlow.collectAsState()
            AppTheme(settings = settings) {
                MarkdownDocumentView(
                    titleRes = R.string.privacy_title,
                    lines = PRIVACY_LINES,
                    onBackClick = { finish() }
                )
            }
        }
    }
}

private val PRIVACY_LINES = listOf(
    "# Privacy Policy",
    "**Application:** Proximity (`com.anshuman.proximity.app`)",
    "**Effective Date:** December 6, 2026 | **Jurisdiction:** India",
    "**Public URL:** `https://anshuman23-maker.github.io/literate-pancake/privacy-policy.html`",
    "---",
    "## 1. Introduction & Scope",
    "This Privacy Policy explains how Proximity (\"we\", \"our\", or \"the App\") handles information when you use our mobile application. Proximity is a local-first, non-custodial offline payment initiation utility for India. We do not operate backend servers, user accounts, advertising networks, or third-party analytics SDKs.",
    "---",
    "## 2. Information Processed on Your Device",
    "All data processed by Proximity remains strictly on your device unless you explicitly initiate a transaction or open an external carrier portal:",
    "* **Configuration Preferences:** Your selected bank name, primary SIM operator, theme mode, and setup status are stored locally in private app preferences.",
    "* **Local Transaction Records:** Recipient name, 10-digit mobile number or UPI VPA, payment amount, bank name, bank reference ID, timestamp, status, and a synthesized privacy-safe confirmation excerpt (for example, `Rs 500.00 debited - HDFC Bank`). Raw SMS messages and UPI PINs are **never** stored.",
    "---",
    "## 3. Permissions & Sensitive APIs",
    "Proximity requests only the permissions required for its user-initiated features:",
    "* **Camera (`CAMERA`):** Used solely to scan UPI QR codes or decode QR images you pick from your gallery. Camera frames are processed locally in memory and never saved or uploaded.",
    "* **Phone & Call State (`CALL_PHONE`, `READ_PHONE_STATE`):** Used solely when you confirm a payment or connectivity check to dial `*99#` USSD or NPCI `UPI 123Pay` IVR (`08045163666` / `08045163581`) and detect when the call ends.",
    "* **Incoming SMS Confirmation (`RECEIVE_SMS`, optional):** Used solely during an active 10-minute payment verification window to parse incoming bank debit/failure alerts in memory. Proximity never reads your SMS inbox, never stores raw SMS text, and never transmits SMS data off your device. If denied, you can still use the app with manual or USSD confirmation.",
    "* **Contacts (`READ_CONTACTS`, optional):** Accessed only when you tap **Choose from contacts** to select a recipient's 10-digit mobile number locally.",
    "* **Notifications (`POST_NOTIFICATIONS`, optional):** Used to display local payment progress and outcome alerts.",
    "* **USSD Accessibility Service (optional, session-scoped):** Enabled only if you explicitly opt in after reviewing the in-app disclosure. While a `*99#` QR payment is active, it reads system USSD confirmation dialogs solely to extract outcome, amount, recipient, and reference ID, skips all password/PIN fields (`isPassword`), and automatically disables itself (`disableSelf()`) when the payment ends or the app moves to the background.",
    "---",
    "## 4. Third-Party Services & External Portals",
    "Proximity does not sell, rent, or share your personal data with advertisers or data brokers. When you choose to initiate a payment or recharge, your device communicates directly with:",
    "* **NPCI & Your Bank:** `*99#` USSD and `UPI 123Pay` IVR calls are processed directly by your telecom carrier, NPCI, and your bank under their respective privacy policies.",
    "* **Telecom Operator Recharge Portals:** Selecting **Recharge** opens your chosen operator's official HTTPS portal (`jio.com`, `airtel.in`, `myvi.in`, `bsnl.co.in`) inside an in-app WebView with JavaScript enabled, and may hand off `upi://` or `intent://` links to payment apps you choose. Data entered on those portals is governed by the respective operator's privacy policy.",
    "---",
    "## 5. Data Security, Encryption & Backups",
    "Local transaction history is stored in an AES-256 encrypted SQLCipher database protected by a 256-bit key stored in the Android Keystore (`AES/GCM/NoPadding`). Android cloud backups and device-to-device data transfers are disabled (`allowBackup=false`). Copied UPI VPAs are marked sensitive on Android 13+ and cleared from the clipboard when the scanner closes.",
    "---",
    "## 6. Data Retention, Deletion & User Rights",
    "Under applicable Indian law (including the **Digital Personal Data Protection Act, 2023**) and general privacy principles, you retain full control over your local data:",
    "* **Delete Single Records:** Open any item in **History** and tap **Delete Transaction**.",
    "* **Delete All Data:** Clear app storage in **Android Settings > Apps > Proximity > Storage > Clear Storage**, or uninstall Proximity to permanently erase all preferences, keys, and encrypted records.",
    "---",
    "## 7. Children's Privacy",
    "Proximity is intended strictly for individuals aged **18 years and older** who are eligible to operate a UPI-linked bank account in India. We do not knowingly collect or process data from minors.",
    "---",
    "## 8. Changes to This Policy & Contact",
    "We may update this Privacy Policy from time to time and will update the effective date above. For privacy inquiries, data rights requests, or grievance redressal, contact:",
    "* **Support & Grievance Email:** `teamsproximity@gmail.com`"
)
