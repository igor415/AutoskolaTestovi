package com.varivoda.igor.autokola_testovi2019.ui.settings

import android.app.AlertDialog
import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.Fragment
import com.google.android.gms.ads.AdRequest
import com.varivoda.igor.autokola_testovi2019.AdConsent
import com.varivoda.igor.autokola_testovi2019.App
import com.varivoda.igor.autokola_testovi2019.R
import com.varivoda.igor.autokola_testovi2019.data.pref.Preferences
import com.varivoda.igor.autokola_testovi2019.databinding.FragmentSettingsBinding
import com.varivoda.igor.autokola_testovi2019.ui.shared.toast
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.navigation.fragment.findNavController

class SettingsFragment : Fragment() {

    private var toastDesign: AlertDialog? = null
    private lateinit var preferences: Preferences

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        preferences =
            (requireContext().applicationContext as App).preferences

        return ComposeView(requireContext()).apply {

            setViewCompositionStrategy(
                ViewCompositionStrategy
                    .DisposeOnViewTreeLifecycleDestroyed
            )

            setContent {

                var selectedToastDesign by remember {
                    mutableStateOf(preferences.getToastDesign())
                }

                var soundEnabled by remember {
                    mutableStateOf(!preferences.getSoundSwitch())
                }

                val appVersion = remember {
                    getAppVersion()
                }

                val privacyOptionsRequired by AdConsent.privacyOptionsRequired.collectAsState()

                MaterialTheme {

                    SettingsScreen(
                        privacyOptionsRequired = privacyOptionsRequired,
                        onPrivacyOptionsClick = { AdConsent.showPrivacyOptions(requireActivity()) },
                        toastDesign = selectedToastDesign,
                        soundEnabled = soundEnabled,
                        appVersion = appVersion,

                        onToastDesignClick = {

                            showToastDesignPopup { design ->

                                preferences.saveToastDesign(design)

                                selectedToastDesign = design

                                context?.toast(
                                    "Uspješno ste promijenili temu obavijesti.",
                                    preferences,
                                    true
                                )
                            }
                        },

                        onSoundChanged = { enabled ->

                            soundEnabled = enabled

                            preferences.saveSoundSwitch(!enabled)
                        },

                        onRateClick = {
                            rateApp()
                        },

                        onOtherAppsClick = {
                            openExternalWebsite(
                                "https://play.google.com/store/apps/developer?id=Igor+Varivoda"
                            )
                        },

                        onPrivacyPolicyClick = {
                            openExternalWebsite(
                                "https://igor415.github.io/AutoskolaTestovi/"
                            )
                        },

                        onBackClick = {
                            findNavController().popBackStack()
                        }
                    )
                }
            }
        }
    }

    private fun showToastDesignPopup(
        onDesignSelected: (String) -> Unit
    ) {

        toastDesign?.dismiss()

        toastDesign = ToastDesignPopup().open(
            requireContext(),
            requireActivity(),
            preferences.getToastDesign()
        ) { design ->

            onDesignSelected(design)
        }

        toastDesign?.show()
    }

    private fun getAppVersion(): String {

        return try {

            requireContext().packageManager.getPackageInfo(
                requireContext().packageName,
                0
            ).versionName.orEmpty()

        } catch (e: Exception) {
            ""
        }
    }

    private fun rateApp() {

        val packageName = requireContext().packageName

        val intent = Intent(
            Intent.ACTION_VIEW,
            Uri.parse("market://details?id=$packageName")
        )

        try {

            startActivity(intent)

        } catch (e: ActivityNotFoundException) {

            openExternalWebsite(
                "https://play.google.com/store/apps/details?id=$packageName"
            )
        }
    }

    private fun openExternalWebsite(url: String) {

        try {

            startActivity(
                Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse(url)
                )
            )

        } catch (e: ActivityNotFoundException) {

            Toast.makeText(
                requireContext(),
                "Nije moguće otvoriti poveznicu.",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    override fun onDestroyView() {

        toastDesign?.dismiss()
        toastDesign = null

        super.onDestroyView()
    }
}