package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utilis.TestContextSetup;

public class LoginPageObject
{
    //TestContextSetup testContextSetup;
    public WebDriver driver;

    public LoginPageObject(WebDriver driver)
    {
        this.driver=driver;
        //this.testContextSetup=testContextSetup;
    }

    By clickonpracticeoption= By.xpath("//a[normalize-space()='Practice']");
    By clickonTestLoginPageoption= By.xpath("//a[normalize-space()='Test Login Page']");
    By enterusername=By.xpath("//input[@id='username']");
    By enterpassword=By.xpath("//input[@id='password']");
    By clickonsubmitbutton=By.xpath("//button[@id='submit']");
    By verifyTestLoginText= By.xpath("//h2[normalize-space()='Test login']");

    public void getClickonpracticeoption() {
        driver.findElement(clickonpracticeoption).click();
    }
    public void getclickonTestLoginPageoption() {
        driver.findElement(clickonTestLoginPageoption).click();
    }
    public void getenterusername() {
        driver.findElement(enterusername).sendKeys("student");
    }
    public void getenterpassword() {
        driver.findElement(enterpassword).sendKeys("Password123");
    }
    public void getclickonsubmitbutton() {
        driver.findElement(clickonsubmitbutton).click();
    }
    public void getverifyTestLoginText() {
        String loginpage=driver.findElement(verifyTestLoginText).getText();
        System.out.println("After successful"+" "+loginpage+" "+"User logout correctly");

    }

}
