package com.chetanpande.automation.tests.web;

import com.chetanpande.automation.base.BaseWebTest;
 import com.chetanpande.automation.pages.GoogleSearchPage;
 import org.testng.Assert;
 import org.testng.annotations.Test;

public class GoogleSearchTest extends BaseWebTest {

    @Test(
        groups = {"web", "search"},
        description = "Verify Google search for 'infosys' and first result"
    )
    public void testGoogleSearchAndFirstResult() {
        GoogleSearchPage googleSearchPage = new GoogleSearchPage(getDriver());
        
        googleSearchPage.navigateToGoogle();
        googleSearchPage.searchText("infosys");
        googleSearchPage.clickFirstSearchResult();
        
        String pageTitle = googleSearchPage.getPageTitle();
        System.out.println("Page Title: " + pageTitle);
        
        Assert.assertNotNull(pageTitle, "Page title should not be null");
        Assert.assertTrue(pageTitle.toLowerCase().contains("infosys"), "Page title should contain 'infosys'");
    }
}