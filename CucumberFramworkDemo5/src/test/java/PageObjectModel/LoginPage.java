package PageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    public WebDriver driver;
    public  LoginPage(WebDriver driver)
    {
        this.driver=driver;
    }
    By adduserid=By.xpath("//input[@id='username']");
    By adduserpassword=By.xpath("//input[@id='password']");
    By clickonsubmitbtn=By.xpath("//button[@id='submit']");

    public void setAdduserid()
    {
        driver.findElement(adduserid).sendKeys("student");
    }
    public  void setAdduserpassword()
    {
        driver.findElement(adduserpassword).sendKeys("Password123");
    }
    public void setClickonsubmitbtn()
    {
        driver.findElement(clickonsubmitbtn).click();
    }

}
