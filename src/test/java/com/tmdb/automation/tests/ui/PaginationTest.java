package com.tmdb.automation.tests.ui;


import org.testng.Assert;
import org.testng.annotations.Test;

import com.tmdb.automation.base.BaseTest;
import com.tmdb.automation.pages.PaginationPage;
import com.tmdb.automation.utils.ExtentTestManager;

public class PaginationTest extends BaseTest {

    @Test(description = "Verify pagination Next button navigates to next page")
    public void testPagination() throws InterruptedException {

        ExtentTestManager.getTest().info("Starting Pagination Test");

        PaginationPage pagination = new PaginationPage(driver);

        pagination.waitForResults();
        
        pagination.scrollToPagination();

        int firstPage = Integer.parseInt(pagination.getCurrentPage());
        ExtentTestManager.getTest().info("Current page: " + firstPage);

        pagination.goToNextPage();
        pagination.waitForResults();

        int nextPage = Integer.parseInt(pagination.getCurrentPage());
        ExtentTestManager.getTest().info("Navigated to page: " + nextPage);
        

        Assert.assertTrue(
                nextPage > firstPage,
                "Pagination did not move to next page"
        );

        ExtentTestManager.getTest().pass("Pagination navigation verified successfully");
    }
}
