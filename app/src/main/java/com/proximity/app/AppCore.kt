package com.proximity.app

import android.app.Activity
import android.app.Application
import android.os.Bundle
import com.proximity.app.accessibility.UssdDialogReaderService
import com.proximity.app.dependency.AppServicesProvider
import com.proximity.app.dependency.KeepAccessibilityOnBackground
import com.proximity.app.dependency.ServiceRegistry

class AppCore : Application(), AppServicesProvider {

    override lateinit var services: ServiceRegistry
        private set

    @Volatile
    override var isInForeground: Boolean = false
        private set

    private var startedActivityCount = 0

    override fun onCreate() {
        super.onCreate()
        services = ServiceRegistry(this)
        services.initializeBackgroundServices()

        registerActivityLifecycleCallbacks(object : ActivityLifecycleCallbacks {
            override fun onActivityCreated(activity: Activity, savedInstanceState: Bundle?) {}
            override fun onActivityStarted(activity: Activity) {
                startedActivityCount++
                isInForeground = startedActivityCount > 0
            }
            override fun onActivityResumed(activity: Activity) {}
            override fun onActivityPaused(activity: Activity) {}
            override fun onActivityStopped(activity: Activity) {
                startedActivityCount = (startedActivityCount - 1).coerceAtLeast(0)
                isInForeground = startedActivityCount > 0
                if (startedActivityCount == 0 &&
                    !activity.isChangingConfigurations &&
                    activity !is KeepAccessibilityOnBackground &&
                    !services.paymentLifecycleManager.isUssdPaymentInFlight() &&
                    !UssdDialogReaderService.ussdPaymentActive
                ) {
                    UssdDialogReaderService.disableService()
                }
            }
            override fun onActivitySaveInstanceState(activity: Activity, outState: Bundle) {}
            override fun onActivityDestroyed(activity: Activity) {}
        })
    }

    override fun onTerminate() {
        services.shutdown()
        super.onTerminate()
    }
}
