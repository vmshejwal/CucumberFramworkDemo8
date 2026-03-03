package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import pageObjects.LandingPage;
import pageObjects.PageObjectManager;
import utilis.TestContextSetup;

import java.util.Iterator;
import java.util.Set;

public class LandingPageStepDefinitions

{
    public WebDriver driver;
    public String productName;
    public String offerPageProductName;
    LandingPage landingPage;
    TestContextSetup testContextSetup;
    PageObjectManager pageObjectManager;

    public LandingPageStepDefinitions(TestContextSetup testContextSetup)
    {
      landingPage=testContextSetup.pageObjectManager.getLandingPage();
        this.testContextSetup=testContextSetup;
    }

    @Given("User is on Greencartlanding page")
    public void user_is_on_greencartlanding_page() throws InterruptedException {
        Assert.assertTrue(landingPage.getTileOfLandingpage().contains("GreenKart"));
        Thread.sleep(1000);
    }
    @When("^User searched with Shortname (.+) and extracted actual name of the product$")
    public void user_searched_with_shortname_and_extracted_actual_name_of_the_product(String name) {
        //LandingPage landingPage=new LandingPage(testContextSetup.driver);

        landingPage.searchItem(name);
        testContextSetup.productName = landingPage.getProductName();
       //testContextSetup.productName= landingPage.extractActualNameofProduct();
        System.out.println(testContextSetup.productName+"  "+"product name extracted from homepage");
    }
    @When("Added {string} items of the selected product to cart")
    public  void Added_items_of_the_selected_product(String quantity2) throws InterruptedException {
        landingPage.clickToincreseitemstoCart(Integer.parseInt(quantity2));
        landingPage.clickToAddtoCart();
        Thread.sleep(5000);
    }
}
