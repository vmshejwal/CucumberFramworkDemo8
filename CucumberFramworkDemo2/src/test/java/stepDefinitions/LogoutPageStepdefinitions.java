package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import pageObjects.LoginPageObjects;
import pageObjects.LogoutPageObjects;
import pageObjects.PageObjectManager;
import utilis.TestContextSetup;

public class LogoutPageStepdefinitions {
    public WebDriver driver;
    TestContextSetup testContextSetup;
    LoginPageObjects loginPageObjects;
    LogoutPageObjects logoutPageObjects;
    PageObjectManager pageObjectManager;
    public LogoutPageStepdefinitions(TestContextSetup testContextSetup)
    {
        loginPageObjects= testContextSetup.pageObjectManager.getloginPageObjects();
        logoutPageObjects= testContextSetup.pageObjectManager.getlogoutPageObjects();
        this.testContextSetup= testContextSetup;
    }

    @Then("User logged in correctly capture evidence that user logged in correctly")
    public void user_logged_in_correctly_capture_evidence_that_user_logged_in_correctly() throws InterruptedException {

        //logoutPageObjects=new LogoutPageObjects(testContextSetup);

        logoutPageObjects.setChecklogoutmessage();;
       /*String userlogincorrectlymessage =testContextSetup.driver.findElement(By.xpath("//h6[normalize-space()='Welcome back, Vaibhav Shejwal! You have 1 document']")).getText() ;
       System.out.println(userlogincorrectlymessage);*/
        Thread.sleep(3000);
    }
    @Then("Click on logout button and capture evidence for user again reached on login page")
    public void click_on_logout_button_and_capture_evidence_for_user_again_reached_on_login_page() {
        //logoutPageObjects=new LogoutPageObjects(testContextSetup);
        //loginPageObjects=new LoginPageObjects(testContextSetup);
        logoutPageObjects.setsearchlogoutoptionusingdropdown();
        logoutPageObjects.setclickonlogoutoption();
        loginPageObjects.setCheckloginpagemessage();


       /* // Click the dropdown icon to open the menu
        WebElement dropdownIcon = testContextSetup.driver.findElement(By.xpath("(//i[@class='icon-fa-caret-down m-left-1 p-inline-0'])[1]"));
        dropdownIcon.click();

// Select the "Log Out" option from the list
        WebElement logoutOption = testContextSetup.driver.findElement(By.xpath("(//button[normalize-space()='Log Out'])[1]"));
        logoutOption.click();

// Verify user is redirected back to login page
        String userIsBackAgainOnLoginPage = testContextSetup.driver.findElement(By.xpath("//h6[normalize-space()='Sign in your account']")).getText();
        System.out.println(userIsBackAgainOnLoginPage);
        //By.xpath("//button[normalize-space()='Log Out']")*/

    }
}
