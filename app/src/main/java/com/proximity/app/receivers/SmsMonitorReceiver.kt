package com.proximity.app.receivers

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.provider.Telephony
import com.proximity.app.dependency.appServices
import com.proximity.app.dependency.isAppInForeground
import com.proximity.app.ui.payment.PaymentResultScreen
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeoutOrNull

class SmsMonitorReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context?, intent: Intent?) {
        if (context == null || intent?.action != Telephony.Sms.Intents.SMS_RECEIVED_ACTION) return
        val services = runCatching { context.appServices() }.getOrNull() ?: return

        val messages = Telephony.Sms.Intents.getMessagesFromIntent(intent) ?: return
        if (messages.isEmpty()) return

        val sender = messages.firstOrNull()?.displayOriginatingAddress
        val combinedBody = messages.joinToString(separator = "") { it.displayMessageBody.orEmpty() }
        if (combinedBody.isBlank()) return

        val pendingResult = goAsync()
        services.appScope.launch(Dispatchers.IO) {
            try {

                val updatedRecord = withTimeoutOrNull(8_500L) {
                    services.paymentLifecycleManager.ingestBankSms(sender, combinedBody)
                }
                if (updatedRecord != null && context.isAppInForeground()) {
                    try {
                        val launchIntent = Intent(context, PaymentResultScreen::class.java).apply {
                            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_SINGLE_TOP
                            putExtra(PaymentResultScreen.EXTRA_PAYMENT_RECORD, updatedRecord)
                        }
                        context.startActivity(launchIntent)
                    } catch (_: Exception) {

                    }
                }
            } catch (_: Throwable) {

            } finally {
                pendingResult.finish()
            }
        }
    }
}
