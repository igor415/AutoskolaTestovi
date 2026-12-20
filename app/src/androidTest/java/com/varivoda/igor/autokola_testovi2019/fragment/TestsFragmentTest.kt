package com.varivoda.igor.autokola_testovi2019.fragment

import android.Manifest
import android.content.Intent
import android.os.Build
import android.os.SystemClock
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.filters.MediumTest
import androidx.test.platform.app.InstrumentationRegistry
import com.varivoda.igor.autokola_testovi2019.MainActivity
import com.varivoda.igor.autokola_testovi2019.R
import com.varivoda.igor.autokola_testovi2019.data.entity.TestEntity
import com.varivoda.igor.autokola_testovi2019.di.ServiceLocator
import com.varivoda.igor.autokola_testovi2019.util.FakeMainRepository
import org.junit.After
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@MediumTest
@RunWith(AndroidJUnit4::class)
class TestsFragmentTest {

    private val instrumentation = InstrumentationRegistry.getInstrumentation()
    private lateinit var activity: MainActivity
    private lateinit var repository: FakeMainRepository

    @Before
    fun setUp() {
        repository = FakeMainRepository()
        ServiceLocator.mainRepository = repository
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            instrumentation.uiAutomation.grantRuntimePermission(
                instrumentation.targetContext.packageName,
                Manifest.permission.POST_NOTIFICATIONS
            )
        }
    }

    @After
    fun tearDown() {
        if (::activity.isInitialized) instrumentation.runOnMainSync { activity.finish() }
        ServiceLocator.resetMainRepository()
    }

    @Test
    fun activeTestsAreDisplayed() {
        repository.setTestsList(listOf(TestEntity(1), TestEntity(2)))
        openTests()
        onView(withText("Ispit 1")).check(matches(isDisplayed()))
        onView(withText("Ispit 2")).check(matches(isDisplayed()))
    }

    @Test
    fun emptyRepositoryShowsNoRows() {
        repository.setTestsList(emptyList())
        openTests()
        onView(withId(R.id.testsRecyclerView)).check { view, error ->
            if (error != null) throw error
            val list = view as androidx.recyclerview.widget.RecyclerView
            assertTrue(list.adapter?.itemCount == 0)
        }
    }

    @Test
    fun tappingTestOpensExamInstructions() {
        openTests()
        onView(withText("Ispit 1")).perform(click())
        onView(withId(R.id.start)).check(matches(isDisplayed()))
    }

    private fun openTests() {
        val intent = Intent(instrumentation.targetContext, MainActivity::class.java)
            .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
        activity = instrumentation.startActivitySync(intent) as MainActivity
        val deadline = SystemClock.uptimeMillis() + 5000
        var homeReady = false
        while (!homeReady && SystemClock.uptimeMillis() < deadline) {
            instrumentation.runOnMainSync {
                homeReady = activity.findViewById<android.view.View>(R.id.bottomLayout).isShown
            }
            if (!homeReady) SystemClock.sleep(50)
        }
        assertTrue("The bottom tabs should be visible after the splash screen", homeReady)
        onView(withId(R.id.tests)).perform(click())
    }
}
