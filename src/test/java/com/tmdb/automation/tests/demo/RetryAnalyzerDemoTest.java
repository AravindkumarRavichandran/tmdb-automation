package com.tmdb.automation.tests.demo;

import org.testng.annotations.Test;
import org.testng.Assert;
import com.tmdb.automation.listeners.RetryListener;

public class RetryAnalyzerDemoTest {

	    private static boolean firstRun = true;

	    @Test(retryAnalyzer = RetryListener.class)
	    public void flakyTestDemo() {
	        if (firstRun) {
	            firstRun = false;
	            Assert.fail("Failing first time intentionally");
	        }
	        Assert.assertTrue(true);
	    }

}
