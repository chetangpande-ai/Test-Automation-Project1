package com.chetanpande.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class GoogleSearchPage {
    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(name = "q")
    private WebElement searchInput;

    @FindBy(css = "div.g .yuRUbf a")
    private WebElement firstSearchResult;

    @FindBy(css = "div.FPdoLc input[name='btnI']")
    private WebElement feelingLuckyButton;

    @FindBy(css = "#islmp img")
    private WebElement randomImage;

    public GoogleSearchPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public void navigateToGoogle() {
        driver.get("https://www.google.com");
    }

    public void searchText(String searchTerm) {
        wait.until(ExpectedConditions.elementToBeClickable(searchInput));
        searchInput.clear();
        searchInput.sendKeys(searchTerm);
        searchInput.sendKeys(Keys.ENTER);
    }

    public void clickFeelingLuckyButton() {
        wait.until(ExpectedConditions.elementToBeClickable(feelingLuckyButton));
        feelingLuckyButton.click();
    }

    public void selectRandomImage() {
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("#islmp img")));
        randomImage.click();
    }

    public String getPageTitle() {
        return driver.getTitle();
    }
}