package stepDefinitions;

import PageObjectModel.*;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utilis.TestBase;
import utilis.TestContextSetup;

public class LoginLogoutPage {
    public TestContextSetup testContextSetup;
    public PageObjectManager pageObjectManager;
    public TestBase testBase;
    public HomePage homePage;
    public LoginPage loginPage;
    public LogoutPage logoutPage;
    public PracticePage practicePage;
    public LoginLogoutPage(TestContextSetup testContextSetup)
    {
        this.testContextSetup=testContextSetup;
        homePage=testContextSetup.pageObjectManager.getHomePage();
        loginPage=testContextSetup.pageObjectManager.getLoginPage();
        logoutPage=testContextSetup.pageObjectManager.getLogoutPage();
        practicePage=testContextSetup.pageObjectManager.getPracticePage();
    }


    @Given("User has reached to login page correctly")
    public void user_has_reached_to_login_page_correctly() throws InterruptedException {
homePage.setClickonpracticeopt();
practicePage.setClickonloginpage();
Thread.sleep(4000);
    }
    @When("User added all the user id and passowrd correctly")
    public void user_added_all_the_user_id_and_passowrd_correctly() {
loginPage.setAdduserid();
loginPage.setAdduserpassword();
loginPage.setClickonsubmitbtn();
    }
    @Then("Click on login button and check user able login correctly")
    public void click_on_login_button_and_check_user_able_login_correctly() {
logoutPage.setCheckmessage();
    }
}
