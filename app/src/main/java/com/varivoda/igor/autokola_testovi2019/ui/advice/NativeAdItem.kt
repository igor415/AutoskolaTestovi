package com.varivoda.igor.autokola_testovi2019.ui.advice

import android.content.Context
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.viewinterop.AndroidView
import com.varivoda.igor.autokola_testovi2019.AdConsent
import com.google.android.gms.ads.AdLoader
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.nativead.MediaView
import com.google.android.gms.ads.nativead.NativeAd
import com.google.android.gms.ads.nativead.NativeAdView
import com.varivoda.igor.autokola_testovi2019.R

@Composable
fun NativeAdItem(
    modifier: Modifier = Modifier,
    adUnitId: String = stringResource(R.string.native_ad_id)
) {
    val context = LocalContext.current

    if (LocalInspectionMode.current) return
    val canRequestAds by AdConsent.canRequestAds.collectAsState()
    if (!canRequestAds) return

    var nativeAd by remember(context, adUnitId) {
        mutableStateOf<NativeAd?>(null)
    }

    DisposableEffect(context, adUnitId) {

        var disposed = false
        var loadedAd: NativeAd? = null

        AdLoader.Builder(context, adUnitId)
            .forNativeAd { ad ->
                if (disposed) {
                    ad.destroy()
                } else {
                    loadedAd?.destroy()
                    loadedAd = ad
                    nativeAd = ad
                }
            }
            .build()
            .loadAd(AdRequest.Builder().build())

        onDispose {
            disposed = true
            loadedAd?.destroy()
        }
    }

    val ad = nativeAd ?: return

    key(ad) {
        AndroidView(
            modifier = modifier.fillMaxWidth(),
            factory = { ctx ->
                createNativeAdView(ctx, ad)
            }
        )
    }
}

private fun createNativeAdView(
    context: Context,
    ad: NativeAd
): NativeAdView {

    val adView = NativeAdView(context)

    val container = LinearLayout(context).apply {
        orientation = LinearLayout.VERTICAL

        setPadding(
            context.dp(16),
            context.dp(16),
            context.dp(16),
            context.dp(16)
        )

        background = roundedBackground(
            context,
            "#FFFFFF",
            16
        )
    }

    adView.addView(
        container,
        android.view.ViewGroup.LayoutParams(
            -1,
            -2
        )
    )

    // Oznaka oglasa

    val label = TextView(context).apply {
        text = "Oglas"
        textSize = 11f
        setTextColor(Color.parseColor("#0C2345"))
        setTypeface(null, Typeface.BOLD)

        background = roundedBackground(
            context,
            "#FDE047",
            4
        )

        setPadding(
            context.dp(8),
            context.dp(4),
            context.dp(8),
            context.dp(4)
        )
    }

    container.addView(
        label,
        LinearLayout.LayoutParams(-2, -2).apply {
            bottomMargin = context.dp(12)
        }
    )

    // Horizontalni sadržaj kartice

    val row = LinearLayout(context).apply {
        orientation = LinearLayout.HORIZONTAL
        gravity = Gravity.CENTER_VERTICAL
    }

    container.addView(
        row,
        LinearLayout.LayoutParams(-1, -2)
    )

    // Ikona oglasa

    val icon = ImageView(context).apply {
        scaleType = ImageView.ScaleType.FIT_CENTER
        setImageDrawable(ad.icon?.drawable)

        background = roundedBackground(
            context,
            "#F4F6F9",
            12
        )

        clipToOutline = true

        visibility = if (ad.icon == null)
            View.GONE else View.VISIBLE
    }

    row.addView(
        icon,
        LinearLayout.LayoutParams(
            context.dp(48),
            context.dp(48)
        ).apply {
            marginEnd = context.dp(12)
        }
    )

    // Naslov i opis

    val textContainer = LinearLayout(context).apply {
        orientation = LinearLayout.VERTICAL
    }

    row.addView(
        textContainer,
        LinearLayout.LayoutParams(0, -2, 1f)
    )

    val headline = TextView(context).apply {
        text = ad.headline
        textSize = 15f
        setTextColor(Color.parseColor("#172033"))
        setTypeface(null, Typeface.BOLD)
    }

    textContainer.addView(headline)

    val body = TextView(context).apply {
        text = ad.body
        textSize = 13f
        setTextColor(Color.parseColor("#64748B"))

        visibility = if (ad.body == null)
            View.GONE else View.VISIBLE
    }

    textContainer.addView(
        body,
        LinearLayout.LayoutParams(-1, -2).apply {
            topMargin = context.dp(4)
        }
    )

    // Slika ili video oglasa

    val media = MediaView(context).apply {
        mediaContent = ad.mediaContent

        visibility = if (ad.mediaContent == null)
            View.GONE else View.VISIBLE
    }

    container.addView(
        media,
        LinearLayout.LayoutParams(
            -1,
            context.dp(180)
        ).apply {
            topMargin = context.dp(12)
        }
    )

    // Call to action

    val button = TextView(context).apply {
        text = ad.callToAction
        textSize = 14f
        gravity = Gravity.CENTER
        setTextColor(Color.WHITE)
        setTypeface(null, Typeface.BOLD)

        background = roundedBackground(
            context,
            "#0C2345",
            10
        )

        minimumHeight = context.dp(44)

        visibility = if (ad.callToAction == null)
            View.GONE else View.VISIBLE
    }

    container.addView(
        button,
        LinearLayout.LayoutParams(-1, -2).apply {
            topMargin = context.dp(12)
        }
    )

    // Registracija elemenata oglasa

    adView.headlineView = headline
    adView.bodyView = body
    adView.iconView = icon
    adView.mediaView = media
    adView.callToActionView = button

    adView.setNativeAd(ad)

    return adView
}

private fun Context.dp(value: Int): Int {
    return (value * resources.displayMetrics.density + 0.5f)
        .toInt()
}

private fun roundedBackground(
    context: Context,
    color: String,
    radius: Int
): GradientDrawable {
    return GradientDrawable().apply {
        setColor(Color.parseColor(color))
        cornerRadius = context.dp(radius).toFloat()
    }
}