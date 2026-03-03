package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pageObjects.LoginPageObject;
import pageObjects.LogoutPageObject;
import pageObjects.PageObjectManager;
import utilis.TestContextSetup;


public class LoginPageStepDefinitions
{
   // public WebDriver driver;
    TestContextSetup testContextSetup;
    public LoginPageObject loginPageObject;
    public LogoutPageObject logoutPageObject;



    public LoginPageStepDefinitions (TestContextSetup testContextSetup)
    {

        this.testContextSetup=testContextSetup;
        loginPageObject= testContextSetup.pageObjectManager.getLoginPageObject();
    }


    @Given("User is able to open url")
    public void user_is_able_to_open_url() {


    }
    @When("User can reach login page and add login details and able to login")
    public void user_can_reach_login_page_and_add_login_details_and_able_to_login() throws InterruptedException {
        //loginPageObject=new LoginPageObject(testContextSetup.driver);
        loginPageObject.getClickonpracticeoption();
        loginPageObject.getclickonTestLoginPageoption();
        loginPageObject.getenterusername();
        loginPageObject.getenterpassword();
        loginPageObject.getclickonsubmitbutton();

       /* testContextSetup.driver.findElement(By.xpath("//a[normalize-space()='Practice']")).click();
        Thread.sleep(4000);
        testContextSetup.driver.findElement(By.xpath("//a[normalize-space()='Test Login Page']")).click();
        testContextSetup.driver.findElement(By.xpath("//input[@id='username']")).sendKeys("student");
        testContextSetup.driver.findElement(By.xpath("//input[@id='password']")).sendKeys("Password123");
        testContextSetup.driver.findElement(By.xpath("//button[@id='submit']")).click();
        Thread.sleep(4000);*/
        //input[@id='username']

    }

}
