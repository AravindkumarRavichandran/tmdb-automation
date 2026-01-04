package com.tmdb.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;


import com.tmdb.automation.utils.WaitUtils;



public class PaginationPage {

    private WebDriver driver;
    private WaitUtils waitUtils;

    private By nextButton = By.xpath("//div[@id='react-paginate']//li[@class='next']/a");
    private By prevButton = By.xpath("//div[@id='react-paginate']//li[@class='prev']/a");
    private By pagination = By.xpath("//div[@id='react-paginate']/ul/li[9]/a");
    private By currpage =  By.xpath("//div[@id='react-paginate']//li[@class='selected']/a");


    public PaginationPage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver, 10);
    }
    
    public void scrollToPagination() {
    	WebElement selected = driver.findElement(pagination);
    	((JavascriptExecutor) driver)
    	.executeScript("arguments[0].scrollIntoView(true);", selected);
    
    }
    
    public String getCurrentPage() {
        WebElement currentPage = driver.findElement(currpage);
        return currentPage.getText();
    }

    public void goToNextPage() {
        WebElement next = waitUtils.waitForElementToBeClickable(nextButton);
        next.click();
    }

    public void waitForResults() {
        try {
        	waitUtils.waitForVisibility(pagination);
        } catch (Exception e) {
            throw new WebDriverException(e.getMessage());
        }
    }


    public void goToPreviousPage() {
    	WebElement prev = waitUtils.waitForElementToBeClickable(prevButton);
    	prev.click();
    }
}