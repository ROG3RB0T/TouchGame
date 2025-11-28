package com.rog3rb0t.touchgame;

import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.ext.junit.rules.ActivityScenarioRule;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import static org.junit.Assert.*;

/**
 * Instrumented tests for GameActivity
 */
@RunWith(AndroidJUnit4.class)
public class GameActivityTest {

    @Rule
    public ActivityScenarioRule<GameActivity> activityRule =
            new ActivityScenarioRule<>(GameActivity.class);

    @Test
    public void testGameActivityLaunches() {
        activityRule.getScenario().onActivity(activity -> {
            assertNotNull("Activity should not be null", activity);
        });
    }

    @Test
    public void testGameViewExists() {
        activityRule.getScenario().onActivity(activity -> {
            assertNotNull("Game view should exist", activity.findViewById(R.id.gameView));
        });
    }

    @Test
    public void testScoreTextExists() {
        activityRule.getScenario().onActivity(activity -> {
            assertNotNull("Score text should exist", activity.findViewById(R.id.scoreText));
        });
    }

    @Test
    public void testRoundTextExists() {
        activityRule.getScenario().onActivity(activity -> {
            assertNotNull("Round text should exist", activity.findViewById(R.id.roundText));
        });
    }

    @Test
    public void testBannerContainerExists() {
        activityRule.getScenario().onActivity(activity -> {
            assertNotNull("Banner container should exist", activity.findViewById(R.id.bannerContainer));
        });
    }

    @Test
    public void testActivityHasKeepScreenOn() {
        activityRule.getScenario().onActivity(activity -> {
            assertTrue("Activity should have KEEP_SCREEN_ON flag",
                    (activity.getWindow().getAttributes().flags & 
                     android.view.WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON) != 0);
        });
    }
}
