package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pageObjects.LoginPageObject;
import pageObjects.LogoutPageObject;
import utilis.TestContextSetup;

public class LogoutPageStepDefinitions
{
//public WebDriver driver;
//public String logoutPageStepDefinitions;
TestContextSetup testContextSetup;
LogoutPageObject logoutPageObject;
public LoginPageObject loginPageObject;

public LogoutPageStepDefinitions (TestContextSetup testContextSetup)
{

    this.testContextSetup=testContextSetup;
    logoutPageObject = testContextSetup.pageObjectManager.getLogoutPageObject();
    loginPageObject= testContextSetup.pageObjectManager.getLoginPageObject();
}

    @Then("User can capture page title successfully")
    public void user_can_capture_page_title_successfully() {
        logoutPageObject.getGetloutpagetext();

       /* String message = testContextSetup.driver.findElement(By.xpath("//strong[contains(text(),'Congratulations student. You successfully logged i')]")).getText();
        System.out.println(message);*/
    }
    @Then("User perform logout operation")
    public void user_perform_logout_operation() {

        logoutPageObject.getclickonlogotbutton();
        loginPageObject.getverifyTestLoginText();

       /* testContextSetup.driver.findElement(By.xpath("//a[normalize-space()='Log out']")).click();
        String loginpage=testContextSetup.driver.findElement(By.xpath("//h2[normalize-space()='Test login']")).getText();
        System.out.println("After successful"+" "+loginpage+" "+"User logout correctly");*/
    }
}
