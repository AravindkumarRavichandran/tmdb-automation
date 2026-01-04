package com.tmdb.automation.utils;

import com.tmdb.automation.base.DriverFactory;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.nio.file.Files;

public class ScreenshotUtils {

    public static String capture(String testName) {
        try {
            File src = ((TakesScreenshot) DriverFactory.getDriver())
                    .getScreenshotAs(OutputType.FILE);

            String reportsDir = System.getProperty("user.dir") + "/reports/";
            String path = reportsDir + testName + "_" + System.currentTimeMillis() + ".png";


            Files.copy(src.toPath(), new File(path).toPath());

            return path;
        } catch (Exception e) {
            e.printStackTrace(); 
            return null;
        }
    }
}


