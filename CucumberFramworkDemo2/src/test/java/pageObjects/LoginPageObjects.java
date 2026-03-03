package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utilis.TestContextSetup;

public class LoginPageObjects
{
    public WebDriver driver;
    public LoginPageObjects(WebDriver driver)
    {
        this.driver=driver;
    }
    By clickonloginbutton= By.xpath("//button[normalize-space()='Login']");
    By enteremailID=By.xpath("//input[@placeholder='Your Email']");
    By enterpassword=By.xpath("//input[@placeholder='Password']");
    By clickonsigninbutton=By.xpath("//button[normalize-space()='Sign In']");
    By checkloginpagemessage=By.xpath("//h6[normalize-space()='Sign in your account']");

    public void setClickonloginbutton()
    {
           driver.findElement(clickonloginbutton).click();
    }
    public void setenteremailID()
    {
        driver.findElement(enteremailID).clear();
        driver.findElement(enteremailID).sendKeys("vaibhavshejwal77@gmail.com");
    }
    public void setEnterpassword()
    {
        driver.findElement(enterpassword).clear();
        driver.findElement(enterpassword).sendKeys("Welcome@1234");
    }
    public void setClickonsigninbutton()
    {
        driver.findElement(clickonsigninbutton).click();
    }
    public void setCheckloginpagemessage()
    {
        String userIsBackAgainOnLoginPage=driver.findElement(checkloginpagemessage).getText();
        System.out.println(userIsBackAgainOnLoginPage);

    }
}
