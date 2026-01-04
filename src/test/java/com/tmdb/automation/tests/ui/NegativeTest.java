package com.tmdb.automation.tests.ui;

import org.openqa.selenium.NoSuchElementException;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.tmdb.automation.base.BaseTest;
import com.tmdb.automation.pages.HomePage;
import com.tmdb.automation.utils.ExtentTestManager;
import com.tmdb.automation.utils.LoggerUtil;

public class NegativeTest extends BaseTest {

    @Test(description = "Verify invalid year does not affect results")
    public void testInvalidYear() {

        ExtentTestManager.getTest().info("Starting Negative Test: Invalid Year");

        HomePage home = new HomePage(driver);

        int initialMovieCount = home.getMovieCount();
        home.enterYear("9999");
        int movieCount = home.getMovieCount();

        LoggerUtil.info("Movie count for invalid year: " + movieCount);

        Assert.assertEquals(
                movieCount,
                initialMovieCount,
                "Movie count should remain unchanged for invalid year"
        );

        ExtentTestManager.getTest().pass("Application handled invalid year correctly");
    }

    @Test(description = "Verify invalid URL slug is handled")
    public void testInvalidSlug() {

        ExtentTestManager.getTest().info("Starting Negative Test: Invalid URL Slug");

        driver.get("https://tmdb-discover.surge.sh/xyz");
        HomePage home = new HomePage(driver);

        boolean pageLoaded = home.pageContentLoads();

        Assert.assertFalse(pageLoaded, "Invalid slug should not load movie content");

        ExtentTestManager.getTest().pass("Application handled invalid slug correctly");
    }

    @Test(description = "Verify invalid rating selection is blocked")
    public void testInvalidRatingSelection() {

        ExtentTestManager.getTest().info("Starting Negative Test: Invalid Rating Selection");

        HomePage home = new HomePage(driver);

        try {
            LoggerUtil.info("Attempting to select invalid rating (-1)");
            ExtentTestManager.getTest().info("Attempting to select invalid rating (-1)");

            home.selectStarRating("-1");

            // reaches here → application bug
            ExtentTestManager.getTest().fail("Application allowed invalid rating selection");
            Assert.fail("Invalid rating should not be selectable");

        } catch (NoSuchElementException e) {

            // Expected behavior
            LoggerUtil.info("Expected exception caught: " + e.getMessage());

            Assert.assertFalse(
                    home.isRatingApplied(-1),
                    "Invalid rating should not be applied"
            );

            ExtentTestManager.getTest().pass(
                    "Application correctly blocked invalid rating selection"
            );
        }
    }
}


