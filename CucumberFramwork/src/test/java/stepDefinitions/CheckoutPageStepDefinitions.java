package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pageObjects.CheckOutPage;
import pageObjects.LandingPage;
import pageObjects.PageObjectManager;
import utilis.TestContextSetup;

public class CheckoutPageStepDefinitions

{
    public WebDriver driver;
    public String productName;
    public String offerPageProductName;
    public CheckOutPage checkOutPage;
    TestContextSetup testContextSetup;
    PageObjectManager pageObjectManager;

    public CheckoutPageStepDefinitions(TestContextSetup testContextSetup)
    {

        this.testContextSetup=testContextSetup;
        checkOutPage=testContextSetup.pageObjectManager.getCheckOutPage();
    }

    @Then("verify user has ability to enter promo code and place the order")
            public void verify_user_has_ability_to_enter_promo_code() throws InterruptedException {

        Assert.assertTrue(checkOutPage.verifyPromoBtn());
        Assert.assertTrue(checkOutPage.verifyPlaceOrderBtn());
        Thread.sleep(2000);

    }
    @Then("^User proceed to checkout and validate the (.+) items in checkout page$")
    public void User_proceed_to_checkout_and_validate(String name) throws InterruptedException {
            checkOutPage.checkoutitems();
           Thread.sleep(2000);

    }



}

