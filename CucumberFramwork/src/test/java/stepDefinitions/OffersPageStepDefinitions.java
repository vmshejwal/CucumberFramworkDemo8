package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import pageObjects.LandingPage;
import pageObjects.OffersPage;
import pageObjects.PageObjectManager;
import utilis.GenericUtilis;
import utilis.TestContextSetup;

import java.util.Iterator;
import java.util.Set;

public class OffersPageStepDefinitions

{
    public WebDriver driver;
    public String productName;
    public String offerPageProductName;
    TestContextSetup testContextSetup;
    OffersPage offersPage;
    LandingPage landingPage;
    PageObjectManager pageObjectManager;

    public OffersPageStepDefinitions(TestContextSetup testContextSetup)
    {
        offersPage= testContextSetup.pageObjectManager.getOfferPage();
        this.testContextSetup=testContextSetup;
    }

    @Then("^User searched for (.+) shortname in offers page$")
    public void user_searched_for_same_shortname_in_offers_page (String shortname) throws InterruptedException {

        switchToOffersPage();
        offersPage.getSearchField(shortname);
       Thread.sleep(2000);
       offerPageProductName = offersPage.getsearchsameProductname();
       System.out.println(offerPageProductName);

    }
    public void switchToOffersPage()
    {
        landingPage  =testContextSetup.pageObjectManager.getLandingPage();
        landingPage.clickTopDeals();
        testContextSetup.genericUtilis.switchWindowToChild();
    }
    @Then("validate product name in offers page matches with Landing page")
    public void validate_product_name_in_offer_page()
    {
        Assert.assertEquals(testContextSetup.productName,offerPageProductName);

    }
}
