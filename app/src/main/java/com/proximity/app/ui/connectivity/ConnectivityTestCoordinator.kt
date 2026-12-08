package com.proximity.app.ui.connectivity

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import com.proximity.app.R
import com.proximity.app.accessibility.UssdDialogReaderService
import com.proximity.app.data.UserPreferencesStore

class ConnectivityTestCoordinator(private val preferencesStore: UserPreferencesStore) {

    fun markUssdPassed() {
        preferencesStore.update { it.copy(ussdTestPassed = true, ussdReportedNotWorking = false) }
    }

    fun markUssdReportedIssue() {
        preferencesStore.update { it.copy(ussdTestPassed = false, ussdReportedNotWorking = true) }
    }

    fun markUpi123Passed() {
        preferencesStore.update { it.copy(upi123TestPassed = true) }
    }

    fun markAllTestsCompleted() {
        UssdDialogReaderService.disableService()
        preferencesStore.update { it.copy(connectivityTestsCompleted = true) }
    }

    fun dialUssdTest(context: Context) {
        UssdDialogReaderService.reset()
        UssdDialogReaderService.ussdPaymentActive = true
        dialUriSafely(context, "tel:*99%23")
    }

    fun dialUpi123Test(context: Context) {
        dialUriSafely(context, "tel:${preferencesStore.settingsFlow.value.upi123IvrNumber}")
    }

    private fun dialUriSafely(context: Context, uriStr: String) {
        try {
            context.startActivity(Intent(Intent.ACTION_CALL, Uri.parse(uriStr)))
        } catch (_: SecurityException) {
            try {
                context.startActivity(Intent(Intent.ACTION_DIAL, Uri.parse(uriStr)))
            } catch (_: Exception) {
                Toast.makeText(context, R.string.error_no_dialer_app, Toast.LENGTH_SHORT).show()
            }
        } catch (_: Exception) {
            Toast.makeText(context, R.string.error_no_dialer_app, Toast.LENGTH_SHORT).show()
        }
    }
}
