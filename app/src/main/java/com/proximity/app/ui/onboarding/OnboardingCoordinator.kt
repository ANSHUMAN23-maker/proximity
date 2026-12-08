package com.proximity.app.ui.onboarding

import com.proximity.app.data.UserPreferencesStore

class OnboardingCoordinator(private val preferencesStore: UserPreferencesStore) {

    fun completeOnboarding(
        bankId: String,
        primarySimId: String
    ) {
        preferencesStore.update {
            it.copy(
                setupCompleted = true,
                selectedBankId = bankId
            )
        }
        preferencesStore.selectPrimaryCarrier(primarySimId)
    }
}
