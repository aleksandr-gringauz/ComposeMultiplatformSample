package com.example.composemultiplatformsample

import android.app.Application
import android.util.Log
import com.datadog.android.Datadog
import com.datadog.android.DatadogSite
import com.datadog.android.compose.enableComposeActionTracking
import com.datadog.android.core.configuration.Configuration
import com.datadog.android.privacy.TrackingConsent
import com.datadog.android.rum.Rum
import com.datadog.android.rum.RumConfiguration
import com.datadog.android.sessionreplay.SessionReplay
import com.datadog.android.sessionreplay.SessionReplayConfiguration
import com.datadog.android.sessionreplay.TextAndInputPrivacy
import com.datadog.android.sessionreplay.compose.ComposeExtensionSupport

class SampleApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        initializeDatadog()
    }

    private fun initializeDatadog() {
        val clientToken = BuildConfig.DD_CLIENT_TOKEN
        val rumApplicationId = BuildConfig.DD_RUM_APPLICATION_ID

        if (clientToken.isBlank() || rumApplicationId.isBlank()) {
            Log.w(
                "SampleApplication",
                "Datadog credentials missing. Set dd_client_token and " +
                    "dd_rum_application_id in local.properties."
            )
            return
        }

        val configuration = Configuration.Builder(
            clientToken = clientToken,
            env = "prod",
            variant = ""
        )
            .useSite(DatadogSite.US1)
            .build()

        Datadog.initialize(this, configuration, TrackingConsent.GRANTED)

        Datadog.setVerbosity(Log.VERBOSE)

        val rumConfiguration = RumConfiguration.Builder(rumApplicationId)
            .trackUserInteractions()
            .trackLongTasks(250L)
            .trackBackgroundEvents(true)
            .enableComposeActionTracking()
            .build()

        Rum.enable(rumConfiguration)

        val sessionReplayConfig = SessionReplayConfiguration.Builder(100f)
            .setTextAndInputPrivacy(TextAndInputPrivacy.MASK_SENSITIVE_INPUTS)
            .addExtensionSupport(ComposeExtensionSupport())
            .build()
        SessionReplay.enable(sessionReplayConfig)
    }
}
