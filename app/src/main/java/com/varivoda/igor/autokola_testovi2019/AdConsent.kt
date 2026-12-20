package com.varivoda.igor.autokola_testovi2019

import android.app.Activity
import com.google.android.gms.ads.MobileAds
import com.google.android.ump.ConsentInformation
import com.google.android.ump.ConsentRequestParameters
import com.google.android.ump.UserMessagingPlatform
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import timber.log.Timber

object AdConsent {
    private val _canRequestAds = MutableStateFlow(false)
    val canRequestAds = _canRequestAds.asStateFlow()
    private val _privacyOptionsRequired = MutableStateFlow(false)
    val privacyOptionsRequired = _privacyOptionsRequired.asStateFlow()
    private var initialized = false

    fun gather(activity: Activity) {
        val info = UserMessagingPlatform.getConsentInformation(activity)
        info.requestConsentInfoUpdate(
            activity,
            ConsentRequestParameters.Builder().build(),
            {
                update(activity, info)
                if (!activity.isFinishing && !activity.isDestroyed) {
                    UserMessagingPlatform.loadAndShowConsentFormIfRequired(activity) { error ->
                        if (error != null) Timber.w("UMP: %s", error.message)
                        update(activity, info)
                    }
                }
            },
            { error ->
                Timber.w("UMP: %s", error.message)
                update(activity, info)
            }
        )
        update(activity, info)
    }

    fun showPrivacyOptions(activity: Activity) {
        _canRequestAds.value = false
        UserMessagingPlatform.showPrivacyOptionsForm(activity) { error ->
            if (error != null) Timber.w("UMP: %s", error.message)
            update(activity, UserMessagingPlatform.getConsentInformation(activity))
        }
    }

    private fun update(activity: Activity, info: ConsentInformation) {
        _privacyOptionsRequired.value = info.privacyOptionsRequirementStatus ==
            ConsentInformation.PrivacyOptionsRequirementStatus.REQUIRED
        val allowed = info.canRequestAds()
        if (allowed && !initialized) {
            initialized = true
            MobileAds.initialize(activity.applicationContext) {}
        }
        _canRequestAds.value = allowed
    }
}
