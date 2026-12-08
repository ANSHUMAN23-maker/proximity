package com.proximity.app.dependency

import android.content.Context

interface AppServicesProvider {
    val services: ServiceRegistry
    val isInForeground: Boolean
}

interface KeepAccessibilityOnBackground

fun Context.appServices(): ServiceRegistry =
    (applicationContext as AppServicesProvider).services

fun Context.isAppInForeground(): Boolean =
    (applicationContext as? AppServicesProvider)?.isInForeground ?: false
