package com.chetanpande.automation.tests.web;

import com.chetanpande.automation.base.BaseWebTest;
import com.chetanpande.automation.pages.GoogleSearchPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class GoogleSearchTest extends BaseWebTest {

    @Test(
        groups = {"web", "search", "lucky"},
        description = "Verify Google 'I'm Feeling Lucky' image search"
    )
    public void testGoogleFeelingLuckyImageSearch() {
        GoogleSearchPage googleSearchPage = new GoogleSearchPage(getDriver());
        
        googleSearchPage.navigateToGoogle();
        googleSearchPage.searchText("nature");
        googleSearchPage.clickFeelingLuckyButton();
        googleSearchPage.selectRandomImage();
        
        String pageTitle = googleSearchPage.getPageTitle();
        System.out.println("Page Title: " + pageTitle);
        
        Assert.assertNotNull(pageTitle, "Page title should not be null");
        Assert.assertTrue(pageTitle.toLowerCase().contains("nature"), "Page title should contain search term");
    }
}