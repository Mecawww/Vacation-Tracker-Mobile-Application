package com.example.d308vacation;

import androidx.test.core.app.ActivityScenario;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import com.example.d308vacation.UI.ExcursionDetails;

import org.junit.Test;
import org.junit.runner.RunWith;

import static org.junit.Assert.*;

@RunWith(AndroidJUnit4.class)
public class ExcursionDetailInstrumentedTest {

    @Test
    public void testValidDate() {
        ActivityScenario<ExcursionDetails> scenario = ActivityScenario.launch(ExcursionDetails.class);
        scenario.onActivity(activity -> {
            activity.setVacationStart("10/01/2025");
            activity.setVacationEnd("10/10/2025");

            String testDate = "10/05/2025";
            assertTrue(activity.validateDate(testDate));
        });
    }

    @Test
    public void testBeforeStart() {
        ActivityScenario<ExcursionDetails> scenario = ActivityScenario.launch(ExcursionDetails.class);
        scenario.onActivity(activity -> {
            activity.setVacationStart("10/01/2025");
            activity.setVacationEnd("10/10/2025");

            String testDate = "09/25/2025";
            assertFalse(activity.validateDate(testDate));
        });
    }

    @Test
    public void testAfterEnd() {
        ActivityScenario<ExcursionDetails> scenario = ActivityScenario.launch(ExcursionDetails.class);
        scenario.onActivity(activity -> {
            activity.setVacationStart("10/01/2025");
            activity.setVacationEnd("10/10/2025");

            String testDate = "10/15/2025";
            assertFalse(activity.validateDate(testDate));
        });
    }

    @Test
    public void testEmpty() {
        ActivityScenario<ExcursionDetails> scenario = ActivityScenario.launch(ExcursionDetails.class);
        scenario.onActivity(activity -> {
            activity.setVacationStart("10/01/2025");
            activity.setVacationEnd("10/10/2025");

            String testDate = "";
            assertFalse(activity.validateDate(testDate));
        });
    }

    @Test
    public void testNull() {
        ActivityScenario<ExcursionDetails> scenario = ActivityScenario.launch(ExcursionDetails.class);
        scenario.onActivity(activity -> {
            activity.setVacationStart("10/01/2025");
            activity.setVacationEnd("10/10/2025");

            String testDate = null;
            assertFalse(activity.validateDate(testDate));
        });
    }
}