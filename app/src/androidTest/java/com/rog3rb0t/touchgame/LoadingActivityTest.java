package com.rog3rb0t.touchgame;

import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.platform.app.InstrumentationRegistry;
import androidx.test.espresso.Espresso;
import androidx.test.espresso.action.ViewActions;
import androidx.test.espresso.matcher.ViewMatchers;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import static org.junit.Assert.*;

/**
 * Instrumented tests for LoadingActivity
 */
@RunWith(AndroidJUnit4.class)
public class LoadingActivityTest {

    @Rule
    public ActivityScenarioRule<LoadingActivity> activityRule =
            new ActivityScenarioRule<>(LoadingActivity.class);

    @Test
    public void testLoadingActivityLaunches() {
        activityRule.getScenario().onActivity(activity -> {
            assertNotNull("Activity should not be null", activity);
        });
    }

    @Test
    public void testProgressBarExists() {
        Espresso.onView(ViewMatchers.withId(R.id.progressBar))
                .check((view, noViewFoundException) -> {
                    if (noViewFoundException != null) {
                        throw noViewFoundException;
                    }
                    assertNotNull("ProgressBar should exist", view);
                });
    }

    @Test
    public void testLoadingTextExists() {
        Espresso.onView(ViewMatchers.withId(R.id.loadingText))
                .check((view, noViewFoundException) -> {
                    if (noViewFoundException != null) {
                        throw noViewFoundException;
                    }
                    assertNotNull("Loading text should exist", view);
                });
    }

    @Test
    public void testAppContext() {
        String appPackage = InstrumentationRegistry.getInstrumentation()
                .getTargetContext().getPackageName();
        assertEquals("Package name should match", "com.rog3rb0t.touchgame", appPackage);
    }
}
