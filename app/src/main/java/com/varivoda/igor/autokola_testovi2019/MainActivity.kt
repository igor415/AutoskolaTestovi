package com.varivoda.igor.autokola_testovi2019

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.databinding.DataBindingUtil
import androidx.navigation.findNavController
import androidx.navigation.navOptions
import com.varivoda.igor.autokola_testovi2019.databinding.ActivityMainBinding
import com.varivoda.igor.autokola_testovi2019.notifications.createChannel

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        AdConsent.gather(this)
        val binding = DataBindingUtil.setContentView<ActivityMainBinding>(this, R.layout.activity_main)
        createChannel()

        val nav = findNavController(R.id.myNavHostFragment)
        val tabs = listOf(
            Triple(R.id.homeFragment, binding.home, binding.homeParent),
            Triple(R.id.testsFragment, binding.tests, binding.testsParent),
            Triple(R.id.settingsFragment2, binding.settingsFragment, binding.settingsFragmentParent)
        )
        val selectedColor = ContextCompat.getColor(this, R.color.mainBlueColor)
        val accentColor = ContextCompat.getColor(this, R.color.bottomBarUnselectedColor)
        nav.addOnDestinationChangedListener { _, destination, _ ->
            binding.bottomLayout.visibility = when (destination.id) {
                R.id.testFragment, R.id.splashFragment, R.id.adviceFragment,
                     R.id.mistakesFragment, R.id.statisticsFragment, R.id.signsFragment
                    , R.id.trafficSignDetailsFragment, R.id.trafficSignsQuizFragment,
                        R.id.crossroadsFragment, R.id.crossroadsListFragment, R.id.crossroadsRulesFragment,
                            R.id.crossroadsPracticeFragment, R.id.firstAidFragment,
                                 R.id.firstAidQuizFragment, R.id.firstAidTipsFragment,
                                     R.id.firstAidProcedureDetailsFragment, R.id.firstAidProceduresFragment,
                                         R.id.firstAidQuestionsFragment, R.id.trafficSignCategoryFragment,
                                              R.id.trafficSignsFavoritesFragment, R.id.mistakesPracticeFragment,
                                                  R.id.dailyQuestionFragment-> View.GONE
                else -> View.VISIBLE
            }
            val selectedTab = when (destination.id) {
                R.id.testsFragment, R.id.settingsFragment2 -> destination.id
                else -> R.id.homeFragment
            }
            tabs.forEach { (id, label, card) ->
                val selected = id == selectedTab
                card.setCardBackgroundColor(if (selected) accentColor else selectedColor)
                label.setTextColor(if (selected) selectedColor else accentColor)
                label.compoundDrawablesRelative.forEach { it?.mutate()?.setTint(label.currentTextColor) }
                label.isSelected = selected
            }
        }
        tabs.forEach { (id, label, _) ->
            label.setOnClickListener {
                if (nav.currentDestination?.id == id) return@setOnClickListener
                if (id == R.id.homeFragment) {
                    nav.popBackStack(R.id.homeFragment, false)
                } else {
                    nav.navigate(id, null, navOptions {
                        popUpTo(R.id.homeFragment)
                        launchSingleTop = true
                    })
                }
            }
        }

        val insetsController = WindowCompat.getInsetsController(window, window.decorView)
        insetsController.isAppearanceLightStatusBars = false
        insetsController.isAppearanceLightNavigationBars = false
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { view, windowInsets ->
            val insets = windowInsets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(insets.left, insets.top, insets.right, insets.bottom)
            windowInsets
        }
    }


}
