package com.tmdb.automation.tests.ui;


import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.tmdb.automation.base.BaseTest;
import com.tmdb.automation.pages.HomePage;
import com.tmdb.automation.utils.ExtentTestManager;
import com.tmdb.automation.utils.LoggerUtil;

public class FilterTest extends BaseTest {

    @Test(description = "Verify filtering by category, type, genre, year, rating and search")
    public void testFilters() {

        ExtentTestManager.getTest().info("Starting Filter Test");

        HomePage home = new HomePage(driver);
        SoftAssert softAssert = new SoftAssert();

        int initialCount = home.getMovieCount();
        LoggerUtil.info("Initial movie count: " + initialCount);

        home.selectCategory("Popular");
        softAssert.assertTrue(
                home.isFilterApplied("Popular"),
                "Category filter not applied correctly"
        );

        home.selectType("TV Shows");
        softAssert.assertTrue(
                home.isFilterApplied("TV Shows"),
                "Type filter not applied correctly"
        );


        home.selectGenre("Comedy");
        softAssert.assertTrue(
                home.isFilterApplied("Comedy"),
                "Genre filter not applied correctly"
        );

        home.enterYear("2022");
        softAssert.assertTrue(
                home.isFilterApplied("2022"),
                "Year filter not applied correctly"
        );

        home.selectStarRating("4");
        softAssert.assertTrue(
                home.isRatingApplied(4),
                "Rating filter not applied correctly"
        );

        softAssert.assertAll();

        ExtentTestManager.getTest().pass(
                "All filters applied and verified successfully"
        );
    }
    
    
}


