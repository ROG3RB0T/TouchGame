package com.rog3rb0t.touchgame;

import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.espresso.Espresso;
import androidx.test.espresso.assertion.ViewAssertions;
import androidx.test.espresso.matcher.ViewMatchers;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import static org.junit.Assert.*;

/**
 * Instrumented tests for WelcomeActivity
 */
@RunWith(AndroidJUnit4.class)
public class WelcomeActivityTest {

    @Rule
    public ActivityScenarioRule<WelcomeActivity> activityRule =
            new ActivityScenarioRule<>(WelcomeActivity.class);

    @Test
    public void testWelcomeActivityLaunches() {
        activityRule.getScenario().onActivity(activity -> {
            assertNotNull("Activity should not be null", activity);
        });
    }

    @Test
    public void testWelcomeTitleExists() {
        Espresso.onView(ViewMatchers.withId(R.id.welcomeTitle))
                .check(ViewAssertions.matches(ViewMatchers.isDisplayed()));
    }

    @Test
    public void testStartButtonExists() {
        Espresso.onView(ViewMatchers.withId(R.id.startButton))
                .check(ViewAssertions.matches(ViewMatchers.isDisplayed()));
    }

    @Test
    public void testAllInstructionsExist() {
        Espresso.onView(ViewMatchers.withId(R.id.instruction1))
                .check(ViewAssertions.matches(ViewMatchers.isDisplayed()));
        
        Espresso.onView(ViewMatchers.withId(R.id.instruction2))
                .check(ViewAssertions.matches(ViewMatchers.isDisplayed()));
        
        Espresso.onView(ViewMatchers.withId(R.id.instruction3))
                .check(ViewAssertions.matches(ViewMatchers.isDisplayed()));
        
        Espresso.onView(ViewMatchers.withId(R.id.instruction4))
                .check(ViewAssertions.matches(ViewMatchers.isDisplayed()));
        
        Espresso.onView(ViewMatchers.withId(R.id.instruction5))
                .check(ViewAssertions.matches(ViewMatchers.isDisplayed()));
        
        Espresso.onView(ViewMatchers.withId(R.id.instruction6))
                .check(ViewAssertions.matches(ViewMatchers.isDisplayed()));
    }

    @Test
    public void testStartButtonHasCorrectText() {
        Espresso.onView(ViewMatchers.withId(R.id.startButton))
                .check(ViewAssertions.matches(ViewMatchers.withText(BuildConfig.WELCOME_BUTTON_TEXT)));
    }
}
