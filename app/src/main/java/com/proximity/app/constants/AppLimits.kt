package com.proximity.app.constants

object AppLimits {
    const val VERIFICATION_DEADLINE_MS = 10 * 60 * 1000L
    const val SMS_WINDOW_DURATION_MS = 10 * 60 * 1000L + 30_000L
    const val QR_RETURN_GRACE_MS = 5_000L
    const val MIN_UPI123_CALL_DURATION_MS = 5_000L
    const val SMS_DEDUP_WINDOW_MS = 60_000L
    const val QR_SCAN_COOLDOWN_MS = 2_000L
}
