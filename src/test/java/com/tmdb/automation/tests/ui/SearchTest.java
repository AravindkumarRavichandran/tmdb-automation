package com.tmdb.automation.tests.ui;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.tmdb.automation.base.BaseTest;
import com.tmdb.automation.constants.SearchTestData;
import com.tmdb.automation.pages.HomePage;
import com.tmdb.automation.utils.ExtentTestManager;
import com.tmdb.automation.utils.LoggerUtil;

public class SearchTest extends BaseTest {

	@Test(description = "Verify movie search displays results for a valid movie title")
	public void searchWithValidMovieName() throws InterruptedException {

		ExtentTestManager.getTest().info("Starting valid movie search test");
		LoggerUtil.info("Executing valid movie search scenario");

		HomePage home = new HomePage(driver);
		SoftAssert softAssert = new SoftAssert();

		int searchResultCountForValidMovie;

		home.enterMovieNameInSearch(SearchTestData.VALID_MOVIE_TITLE);
		LoggerUtil.info("Entered valid movie title in search: " + SearchTestData.VALID_MOVIE_TITLE);

		searchResultCountForValidMovie = home.getSearchResultCount();
		LoggerUtil.info("Search result count for valid movie: " + searchResultCountForValidMovie);

		softAssert.assertTrue(searchResultCountForValidMovie > 0,
				"Expected at least one search result for a valid movie title");

		softAssert.assertAll();

		ExtentTestManager.getTest().pass("Search results successfully displayed for valid movie title");
		LoggerUtil.info("Valid movie search test completed successfully");
	}

	@Test(description = "Verify movie search displays no results for an invalid movie title")
	public void searchWithInvalidMovieName() throws InterruptedException {

		ExtentTestManager.getTest().info("Starting invalid movie search test");
		LoggerUtil.info("Executing invalid movie search scenario");

		HomePage home = new HomePage(driver);
		SoftAssert softAssert = new SoftAssert();

		int searchResultCountForInvalidMovie;

		home.enterMovieNameInSearch(SearchTestData.INVALID_MOVIE_TITLE);
		LoggerUtil.info("Entered invalid movie title in search: " + SearchTestData.INVALID_MOVIE_TITLE);

		searchResultCountForInvalidMovie = home.getSearchResultCount();
		LoggerUtil.info("Search result count for invalid movie: " + searchResultCountForInvalidMovie);

		softAssert.assertEquals(searchResultCountForInvalidMovie, 0,
				"Expected no search results for an invalid movie title");

		softAssert.assertAll();

		ExtentTestManager.getTest().pass("No search results displayed for invalid movie title as expected");
		LoggerUtil.info("Invalid movie search test completed successfully");
	}
}
