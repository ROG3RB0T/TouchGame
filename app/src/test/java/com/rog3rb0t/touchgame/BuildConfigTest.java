package com.rog3rb0t.touchgame;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Unit tests for BuildConfig values
 */
public class BuildConfigTest {

    @Test
    public void testWelcomeTextsAreNotEmpty() {
        assertNotNull("Welcome title should not be null", BuildConfig.WELCOME_TITLE);
        assertFalse("Welcome title should not be empty", BuildConfig.WELCOME_TITLE.isEmpty());
        
        assertNotNull("Instruction 1 should not be null", BuildConfig.WELCOME_INSTRUCTION_1);
        assertFalse("Instruction 1 should not be empty", BuildConfig.WELCOME_INSTRUCTION_1.isEmpty());
        
        assertNotNull("Instruction 2 should not be null", BuildConfig.WELCOME_INSTRUCTION_2);
        assertFalse("Instruction 2 should not be empty", BuildConfig.WELCOME_INSTRUCTION_2.isEmpty());
        
        assertNotNull("Instruction 3 should not be null", BuildConfig.WELCOME_INSTRUCTION_3);
        assertFalse("Instruction 3 should not be empty", BuildConfig.WELCOME_INSTRUCTION_3.isEmpty());
        
        assertNotNull("Instruction 4 should not be null", BuildConfig.WELCOME_INSTRUCTION_4);
        assertFalse("Instruction 4 should not be empty", BuildConfig.WELCOME_INSTRUCTION_4.isEmpty());
        
        assertNotNull("Instruction 5 should not be null", BuildConfig.WELCOME_INSTRUCTION_5);
        assertFalse("Instruction 5 should not be empty", BuildConfig.WELCOME_INSTRUCTION_5.isEmpty());
        
        assertNotNull("Instruction 6 should not be null", BuildConfig.WELCOME_INSTRUCTION_6);
        assertFalse("Instruction 6 should not be empty", BuildConfig.WELCOME_INSTRUCTION_6.isEmpty());
        
        assertNotNull("Button text should not be null", BuildConfig.WELCOME_BUTTON_TEXT);
        assertFalse("Button text should not be empty", BuildConfig.WELCOME_BUTTON_TEXT.isEmpty());
    }

    @Test
    public void testAdMobIdsAreConfigured() {
        assertNotNull("Banner ad unit ID should not be null", BuildConfig.ADMOB_BANNER_AD_UNIT_ID);
        assertFalse("Banner ad unit ID should not be empty", BuildConfig.ADMOB_BANNER_AD_UNIT_ID.isEmpty());
        assertTrue("Banner ad unit ID should start with ca-app-pub", 
                   BuildConfig.ADMOB_BANNER_AD_UNIT_ID.startsWith("ca-app-pub-"));
        
        assertNotNull("Interstitial ad unit ID should not be null", BuildConfig.ADMOB_INTERSTITIAL_AD_UNIT_ID);
        assertFalse("Interstitial ad unit ID should not be empty", BuildConfig.ADMOB_INTERSTITIAL_AD_UNIT_ID.isEmpty());
        assertTrue("Interstitial ad unit ID should start with ca-app-pub", 
                   BuildConfig.ADMOB_INTERSTITIAL_AD_UNIT_ID.startsWith("ca-app-pub-"));
    }

    @Test
    public void testVersionInfo() {
        assertEquals("Version code should be 2", 2, BuildConfig.VERSION_CODE);
        assertEquals("Version name should be 1.1", "1.1", BuildConfig.VERSION_NAME);
        // BuildConfig.DEBUG will be true in debug builds
        assertNotNull("Debug flag should be available", (Boolean) BuildConfig.DEBUG);
    }
}
