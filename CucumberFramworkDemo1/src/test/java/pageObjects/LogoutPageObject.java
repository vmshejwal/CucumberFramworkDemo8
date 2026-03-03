package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utilis.TestContextSetup;

public class LogoutPageObject
{
    public WebDriver driver;

public LogoutPageObject(WebDriver driver)
{
    this.driver=driver;
    //this.testContextSetup=testContextSetup;
}
By getloutpagetext= By.xpath("//strong[contains(text(),'Congratulations student. You successfully logged i')]");
By clickonlogotbutton=By.xpath("//a[normalize-space()='Log out']");

    public void getGetloutpagetext() {
        String logoutpage=driver.findElement(getloutpagetext).getText();
        System.out.println("After successful"+" "+logoutpage+" "+"User logout correctly");
    }
    public void getclickonlogotbutton() {
        driver.findElement(clickonlogotbutton).click();
    }


}
