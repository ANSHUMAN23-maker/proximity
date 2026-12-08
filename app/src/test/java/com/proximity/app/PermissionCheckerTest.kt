package com.proximity.app

import android.Manifest
import com.proximity.app.utils.PermissionChecker
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.Shadows

@RunWith(RobolectricTestRunner::class)
class PermissionCheckerTest {

    @Test
    fun `requiredCorePermissions excludes ANSWER_PHONE_CALLS`() {
        val perms = PermissionChecker.requiredCorePermissions().toSet()
        assertFalse(perms.contains(Manifest.permission.ANSWER_PHONE_CALLS))
        assertTrue(perms.contains(Manifest.permission.CALL_PHONE))
        assertTrue(perms.contains(Manifest.permission.READ_PHONE_STATE))
        assertTrue(perms.contains(Manifest.permission.CAMERA))
        assertTrue(perms.contains(Manifest.permission.RECEIVE_SMS))
        assertTrue(perms.contains(Manifest.permission.READ_CONTACTS))
    }

    @Test
    fun `areEssentialOnboardingPermissionsGranted allows denied RECEIVE_SMS and READ_CONTACTS`() {
        val app = RuntimeEnvironment.getApplication()
        val shadowApp = Shadows.shadowOf(app)

        assertFalse(PermissionChecker.areEssentialOnboardingPermissionsGranted(app))

        shadowApp.grantPermissions(
            Manifest.permission.CALL_PHONE,
            Manifest.permission.READ_PHONE_STATE,
            Manifest.permission.CAMERA
        )

        assertTrue(PermissionChecker.areEssentialOnboardingPermissionsGranted(app))
        assertFalse(PermissionChecker.areCorePermissionsGranted(app))
    }
}
