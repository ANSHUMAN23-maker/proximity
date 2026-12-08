package com.proximity.app.telephony

import android.Manifest
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.telecom.PhoneAccount
import android.telecom.TelecomManager
import androidx.core.content.ContextCompat

enum class CallDialOutcome {
    TELECOM_SERVICE,
    CALL_INTENT_FALLBACK,
    FAILED
}

object Upi123CallLauncher {
    fun isDialableTelUri(dtmfUriString: String): Boolean {
        val trimmed = dtmfUriString.trim()
        return trimmed.startsWith("tel:", ignoreCase = true) && trimmed.length > 4
    }

    fun initiateUpi123Call(context: Context, dtmfUriString: String): CallDialOutcome {
        if (!isDialableTelUri(dtmfUriString)) {
            return CallDialOutcome.FAILED
        }
        val hasCallPermission = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.CALL_PHONE
        ) == PackageManager.PERMISSION_GRANTED
        if (!hasCallPermission) {
            return CallDialOutcome.FAILED
        }

        val uri = Uri.parse(dtmfUriString.trim())
        val telecomManager = context.getSystemService(Context.TELECOM_SERVICE) as? TelecomManager
        if (telecomManager != null) {
            try {
                val extras = buildTelecomCallExtras(context, telecomManager)
                @Suppress("MissingPermission")
                telecomManager.placeCall(uri, extras)
                return CallDialOutcome.TELECOM_SERVICE
            } catch (_: SecurityException) {
            } catch (_: Exception) {
            }
        }

        return try {
            val callIntent = Intent(Intent.ACTION_CALL, uri).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(callIntent)
            CallDialOutcome.CALL_INTENT_FALLBACK
        } catch (_: SecurityException) {
            CallDialOutcome.FAILED
        } catch (_: Exception) {
            CallDialOutcome.FAILED
        }
    }

    fun placeUpi123Call(context: Context, dtmfUriString: String): Boolean =
        initiateUpi123Call(context, dtmfUriString) != CallDialOutcome.FAILED

    private fun buildTelecomCallExtras(context: Context, telecomManager: TelecomManager): Bundle {
        val extras = Bundle()
        val hasPhoneState = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.READ_PHONE_STATE
        ) == PackageManager.PERMISSION_GRANTED
        if (!hasPhoneState) {
            return extras
        }
        return try {
            @Suppress("MissingPermission")
            val defaultOutgoing = telecomManager.getDefaultOutgoingPhoneAccount(PhoneAccount.SCHEME_TEL)
            if (defaultOutgoing != null) {
                extras.putParcelable(TelecomManager.EXTRA_PHONE_ACCOUNT_HANDLE, defaultOutgoing)
            }
            extras
        } catch (_: SecurityException) {
            Bundle()
        } catch (_: Exception) {
            Bundle()
        }
    }
}
