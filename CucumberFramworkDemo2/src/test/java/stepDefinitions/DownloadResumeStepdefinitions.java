package stepDefinitions;

import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;
import pageObjects.LoginPageObjects;
import pageObjects.LogoutPageObjects;
import pageObjects.PageObjectManager;
import utilis.TestContextSetup;

public class DownloadResumeStepdefinitions {
    public WebDriver driver;
    TestContextSetup testContextSetup;
    LoginPageObjects loginPageObjects;
    LogoutPageObjects logoutPageObjects;
    PageObjectManager pageObjectManager;
    public DownloadResumeStepdefinitions(TestContextSetup testContextSetup)
    {
        loginPageObjects= testContextSetup.pageObjectManager.getloginPageObjects();
        logoutPageObjects= testContextSetup.pageObjectManager.getlogoutPageObjects();
        this.testContextSetup= testContextSetup;
    }


    @Then("User should click on download option then user experiencing alert message")
    public void User_should_click_on_download_option_then_user_experiencing_alert_message() throws InterruptedException {
        logoutPageObjects.setclickondownloadresumeoption();
        Thread.sleep(4000);
        logoutPageObjects.setcapturealertmessage();



    }
}
