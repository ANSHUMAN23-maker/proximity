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

class TermsScreen : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        val services = appServices()

        setContent {
            val settings by services.preferencesStore.settingsFlow.collectAsState()
            AppTheme(settings = settings) {
                MarkdownDocumentView(
                    titleRes = R.string.terms_title,
                    lines = TERMS_LINES,
                    onBackClick = { finish() }
                )
            }
        }
    }
}

private val TERMS_LINES = listOf(
    "# Terms of Service \u2014 Proximity",
    "**Applicable jurisdiction:** India",
    "---",
    "## 1. Acceptance of Terms",
    "By downloading, installing, or using Proximity (\"the App\"), you (\"User\") agree to be bound by these Terms of Service (\"Terms\"). If you do not agree to these Terms, do not install or use the App.",
    "These Terms constitute a legally binding agreement under the **Indian Contract Act, 1872**.",
    "---",
    "## 2. Description of the App",
    "Proximity is a local-first Android application that enables offline UPI-based payments and mobile recharges without requiring an active internet connection. The App acts solely as a **client-side offline payment initiation utility** by providing a unified interface to initiate regulated payment channels on your device.",
    "* **QR Code Payments via USSD (`*99#`):** Scans UPI QR codes offline and dials `*99*1*3#` via your device's cellular voice/USSD network. An optional, **session-scoped, auto-disabling Android Accessibility Service** is used solely while a QR USSD payment is in flight to read system USSD confirmation dialogs (for outcome, amount, recipient name, and reference ID) and automatically disables itself at the OS level immediately afterward\u2014never reading or capturing UPI PINs.",
    "* **Payment to Mobile Number via `UPI123Pay`:** Initiates UPI payments to a 10-digit Indian mobile number by calling NPCI's official `UPI123Pay` IVR (`08045163666`) with automated DTMF routing.",
    "* **Mobile Recharge via Carrier Portal (Walled Garden):** Opens your selected telecom operator's official recharge portal (`www.jio.com`, `www.airtel.in`, `www.myvi.in`, `www.bsnl.co.in`) bound to your cellular interface.",
    "The App:",
    "* Stores all operational settings and encrypted transaction history locally on your device",
    "* Does **not** read, capture, store, process, or transmit your UPI PIN, OTP, bank account number, or IFSC code",
    "* Does **not** independently process, hold, clear, or settle any funds",
    "---",
    "## 3. Eligibility",
    "* Be at least **18 years of age**",
    "* Be a resident of India possessing a valid Indian bank account linked to an Indian mobile number and UPI",
    "* Have an active mobile SIM connection with a telecom operator supporting `*99#` USSD services and/or `UPI123Pay`",
    "* Have legal capacity to enter into a binding agreement under the **Indian Contract Act, 1872**",
    "---",
    "## 4. Nature of Service \u2014 Client-Side Utility",
    "Proximity is an independent utility and is not affiliated with, endorsed by, or partnered with NPCI, BHIM, any bank, or any telecom operator. Proximity operates strictly as a client-side **offline payment initiation utility** interface. All underlying payment transactions are processed, authorized, and settled directly by:",
    "* The **National Payments Corporation of India (NPCI)** \u2014 for `*99#` USSD and `UPI123Pay` transactions",
    "* Your **bank** \u2014 for transaction authorization, UPI PIN verification, and fund settlement",
    "* Your **telecom operator** \u2014 for USSD transport, voice IVR connectivity, and mobile recharge processing",
    "---",
    "## 5. Regulatory & Statutory Alignment",
    "* **Payment and Settlement Systems Act, 2007 (PSS Act) & RBI / NPCI Guidelines:** All payment authorizations occur directly on NPCI and bank switches. Proximity never stores Sensitive Authentication Data (SAD).",
    "* **Telecom Regulatory Authority of India (TRAI):** USSD (`*99#`) and voice call charges are governed by your telecom operator tariff plan. Reliance Jio does not support `*99#` USSD.",
    "* **Prevention of Money Laundering Act, 2002 (PMLA):** All KYC and AML checks are performed by your bank and NPCI.",
    "* **Information Technology Act, 2000:** Local transaction records are encrypted at rest using AES-256 SQLCipher backed by the Android Keystore (`AES/GCM/NoPadding`).",
    "* **Consumer Protection Act, 2019:** Transaction disputes are resolved directly between the User and their respective bank, telecom operator, or NPCI grievance redressal mechanism.",
    "---",
    "## 6. Disclaimer of Warranties & Limitation of Liability",
    "THE APP IS PROVIDED ON AN **\"AS IS\"** AND **\"AS AVAILABLE\"** BASIS WITHOUT WARRANTIES OF ANY KIND. To the maximum extent permitted under Indian law, the developers and contributors of Proximity shall not be liable for any direct, indirect, incidental, or consequential financial losses arising from failed, delayed, or interrupted USSD, IVR, or carrier recharge sessions.",
    "---",
    "## 7. Dispute Resolution & Governing Law",
    "These Terms are governed by the laws of India. Any dispute relating to these Terms shall be subject to arbitration under the **Arbitration and Conciliation Act, 1996** in India.",
    "---",
    "## 8. Official Support & Grievance Redressal",
    "* **Official Support Email:** `teamsproximity@gmail.com`",
    "* **Privacy Policy:** `https://anshuman23-maker.github.io/literate-pancake/privacy-policy.html`",
    "* **NPCI / Banking Disputes:** Please contact your bank directly or visit NPCI's official dispute redressal portal at `https://www.npci.org.in`"
)
