package com.tmdb.automation.listeners;

import com.tmdb.automation.utils.ExtentTestManager;
import com.tmdb.automation.utils.ScreenshotUtils;
import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import org.testng.*;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ExtentReportListener implements ITestListener {

    private static ExtentReports extent;

    @Override
    public void onStart(ITestContext context) {

        // Ensure reports directory exists
        String reportDirPath = System.getProperty("user.dir") + "/reports/";
        File reportDir = new File(reportDirPath);
        if (!reportDir.exists()) {
            reportDir.mkdirs();
        }

        String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
        String reportPath = reportDirPath + "Extent-Report-" + timeStamp + ".html";

        ExtentSparkReporter reporter = new ExtentSparkReporter(reportPath);

        try {
            reporter.loadXMLConfig("src/test/resources/extent-config.xml");
        } catch (IOException e) {
            throw new RuntimeException("Failed to load extent-config.xml", e);
        }

        extent = new ExtentReports();
        extent.attachReporter(reporter);

        extent.setSystemInfo("Project", "TMDB Automation");
        extent.setSystemInfo("Tester", "Aravind Kumar");
    }

    @Override
    public void onTestStart(ITestResult result) {
    	
    	//create one ExtentTest for this method
        ExtentTest test = extent.createTest(
                result.getMethod().getMethodName(),
                result.getMethod().getDescription()
        );
        ExtentTestManager.setTest(test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentTest test = ExtentTestManager.getTest();
        if (test != null) {
            test.pass("Test Passed");
        }
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTest test = ExtentTestManager.getTest();

        if (test != null) {
            test.fail(result.getThrowable());

            try {
            	//Take screenshot
                String screenshotPath =
                    ScreenshotUtils.capture(result.getMethod().getMethodName());

                if (screenshotPath != null) {
                	//Attach screenshot to report
                    test.addScreenCaptureFromPath(screenshotPath);
                }
            } catch (Exception e) {
                test.warning("Screenshot capture failed: " + e.getMessage());
            }
        }
    }


    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentTest test = ExtentTestManager.getTest();
        if (test != null) {
            test.skip("Test Skipped: " + result.getThrowable());
        }
    }

    @Override
    public void onFinish(ITestContext context) {
        if (extent != null) {
            extent.flush();
        }
        ExtentTestManager.removeTest(); 
    }
}
