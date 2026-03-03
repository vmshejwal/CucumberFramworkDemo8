package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import pageObjects.LoginPageObjects;
import pageObjects.PageObjectManager;
import utilis.TestContextSetup;

public class LoginPageStepdefinitions {
    public WebDriver driver;
    TestContextSetup testContextSetup;
    LoginPageObjects loginPageObjects;
    PageObjectManager pageObjectManager;
    public LoginPageStepdefinitions(TestContextSetup testContextSetup)
    {
        loginPageObjects= testContextSetup.pageObjectManager.getloginPageObjects();
        this.testContextSetup=testContextSetup;
    }
    @Given("First user needs to reach login page correctly")
    public void first_user_needs_to_reach_login_page_correctly() throws InterruptedException {
        //loginPageObjects=new LoginPageObjects(testContextSetup);

        loginPageObjects.setClickonloginbutton();
        /*testContextSetup.driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
        Thread.sleep(8000);*/
    }
    @When("User is at login page add login details correctly and click on submit button")
    public void user_is_at_login_page_add_login_details_correctly_and_click_on_submit_button() throws InterruptedException {
       // loginPageObjects =new LoginPageObjects(testContextSetup);
        loginPageObjects.setenteremailID();
        loginPageObjects.setEnterpassword();
        loginPageObjects.setClickonsigninbutton();

       /* testContextSetup.driver.findElement(By.xpath("//input[@placeholder='Your Email']")).clear();
        testContextSetup.driver.findElement(By.xpath("//input[@placeholder='Your Email']")).sendKeys("vaibhavshejwal77@gmail.com");
        testContextSetup.driver.findElement(By.xpath("//input[@placeholder='Password']")).clear();
        testContextSetup.driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("Welcome@1234");
        testContextSetup.driver.findElement(By.xpath("//button[normalize-space()='Sign In']")).click();*/
        Thread.sleep(8000);

    }

}
