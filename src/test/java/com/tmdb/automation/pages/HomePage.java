package com.tmdb.automation.pages;

import org.openqa.selenium.*;
import com.tmdb.automation.utils.WaitUtils;



public class HomePage {

    private WebDriver driver;
    private WaitUtils waitUtils;


    // Locators
    private By pageNotFound = By.xpath("//title[text()='page not found']");
    private By moviePosters = By.xpath("//img[@alt='Movie Poster']");
    private String categoryXpath = "//li[a[text()='%s']]";
    private By typeDropdown = By.xpath("//div[contains(@class, 'css-1uccc91-singleValue')]");
    private By genreDropdown = By.xpath("(//div[@class=' css-1hwfws3'])[2]");
    private By genreTextBox = By.xpath("//input[@id='react-select-3-input']");
    private By yearDropdown = By.xpath("(//div[@class=' css-1hwfws3'])[3]");
    private By yearInput = By.xpath("//input[@id='react-select-4-input']");
    private By pagination = By.xpath("//div[@id='react-paginate']/ul/li[9]/a");
    private By loadingSpinner = By.cssSelector(".loading");
    private By searchBox = By.xpath("//input[@name='search']");
    private String ratingStar = "//ul[@class='rc-rate']//div[@role='radio' and @aria-posinset='%s']";
    private String selectedRatingStar = "//ul[@class='rc-rate']//div[@role='radio' and @aria-posinset='%s' and @aria-checked='true']";


    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver, 10);
    }

    public void waitForResults() {
        try {
        	waitUtils.waitForInvisibility(loadingSpinner);
        	waitUtils.waitForVisibility(pagination);
        } catch (Exception e) {
            throw new WebDriverException(e.getMessage());
        }
    }

    public Boolean pageContentLoads() {
        return driver.findElements(pageNotFound).isEmpty();
    }

    public void selectCategory(String categoryName) {
        String categoriesXpath = String.format(categoryXpath, categoryName);
        WebElement categoriesBtn = driver.findElement(By.xpath(categoriesXpath));
        categoriesBtn.click();
        waitForResults();
    }

    public void selectStarRating(String rating) {
        String ratingsXpath = String.format(ratingStar, rating);
        WebElement selectRating = driver.findElement(By.xpath(ratingsXpath));
        selectRating.click();
        waitForResults();
    }


    public void selectType(String type) {
        WebElement dropdown = driver.findElement(typeDropdown);
        dropdown.click();
        WebElement option = dropdown.findElement(By.xpath(String.format("//div[text()='%s']", type)));
        option.click();
        waitForResults();
    }

    public void selectGenre(String genre) {
        WebElement dropdown = driver.findElement(genreDropdown);
        dropdown.click();
        WebElement textBox = dropdown.findElement(genreTextBox);
        textBox.sendKeys(genre);
        textBox.sendKeys(Keys.ENTER);
        waitForResults();
    }

    
    public void enterYear(String year) {
        WebElement dropdown = driver.findElement(yearDropdown);
        dropdown.click();
        WebElement input = dropdown.findElement(yearInput);
        input.clear();
        input.sendKeys(year);
        input.sendKeys(Keys.ENTER);
        waitForResults();
    }

    public int getMovieCount() {
        waitForResults();
        return Integer.parseInt(driver.findElement(pagination).getText());
    }


    public boolean isFilterApplied(String filterText) {
        return driver.getPageSource().contains(filterText);
    }

    public boolean isRatingApplied(int stars) {
        try {
        	String ratingsXpath = String.format(selectedRatingStar, stars);
            WebElement selectedStar = driver.findElement(By.xpath(ratingsXpath));
            return selectedStar.isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public void enterMovieNameInSearch(String movieName) {
        WebElement search = driver.findElement(searchBox);
        search.clear();
        search.sendKeys(movieName);
        search.sendKeys(Keys.ENTER);
        waitForResults();
    }

    public int getSearchResultCount() throws InterruptedException {
        Thread.sleep(2000);
        return driver.findElements(moviePosters).size();
    }





}