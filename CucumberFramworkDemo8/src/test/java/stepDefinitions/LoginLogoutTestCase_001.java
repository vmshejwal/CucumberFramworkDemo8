package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjectModel.LoginPage;
import pageObjectModel.LogoutPage;
import pageObjectModel.PageObjectManager;
import utilies.TestBase;
import utilies.TestContextSetup;

public class LoginLogoutTestCase_001 {
    public TestContextSetup testContextSetup;
    public TestBase testBase;
    public PageObjectManager pageObjectManager;
    public LoginPage loginPage;
    public LogoutPage logoutPage;
    public LoginLogoutTestCase_001(TestContextSetup testContextSetup)
    {
        this.testContextSetup=testContextSetup;
        loginPage=testContextSetup.pageObjectManager.loginPage();
        logoutPage=testContextSetup.pageObjectManager.logoutPage();

    }
    @Given("User have reached to login page")
    public void user_have_reached_to_login_page() {

    }
    @When("User add login deatils correctly is can login correctly")
    public void user_add_login_deatils_correctly_is_can_login_correctly() throws InterruptedException {
        loginPage.setUserid();
        loginPage.setPassword();
        loginPage.setTickcheckbox();
        loginPage.setClicksignbtn();
        Thread.sleep(5000);
    }
    @Then("User is on logout page capture evidence and click on logout option")
    public void user_is_on_logout_page_capture_evidence_and_click_on_logout_option() {
        logoutPage.setLogoutpagewording();
    }

}
