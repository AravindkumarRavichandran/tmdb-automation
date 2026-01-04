package com.tmdb.automation.base;

import com.tmdb.automation.utils.ConfigReader;
import com.tmdb.automation.utils.LoggerUtil;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {

        driver = DriverFactory.getDriver();
        driver.manage().window().maximize();
        LoggerUtil.info("Browser launched and maximized");

      
        String url = ConfigReader.get("url");
        if (url == null || url.isEmpty()) {
            url = "https://tmdb-discover.surge.sh";
        }

        driver.get(url);
        LoggerUtil.info("Navigated to URL: " + url);
    }


    @AfterMethod
    public void tearDown() {

        DriverFactory.quitDriver();
        LoggerUtil.info("Browser closed");
    }
}



