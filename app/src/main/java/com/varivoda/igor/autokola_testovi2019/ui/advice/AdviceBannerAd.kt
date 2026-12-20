package com.varivoda.igor.autokola_testovi2019.ui.advice

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import com.varivoda.igor.autokola_testovi2019.AdConsent
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.AdView

@Composable
fun AdviceBannerAd() {

    val context = LocalContext.current
    val canRequestAds by AdConsent.canRequestAds.collectAsState()
    if (!canRequestAds) return

    BoxWithConstraints(
        modifier = Modifier.fillMaxWidth()
    ) {

        val adWidth = maxWidth.value.toInt()

        if (adWidth > 0) {

            val adView = remember(context, adWidth) {

                AdView(context).apply {

                    adUnitId =
                        "ca-app-pub-3757299167176644/3984962955"

                    setAdSize(
                        AdSize
                            .getCurrentOrientationAnchoredAdaptiveBannerAdSize(
                                context,
                                adWidth
                            )
                    )

                    loadAd(
                        AdRequest.Builder().build()
                    )
                }
            }

            DisposableEffect(adView) {
                onDispose {
                    adView.destroy()
                }
            }

            AndroidView(
                modifier = Modifier.fillMaxWidth(),
                factory = { adView }
            )
        }
    }
}