package PageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LogoutPage {
    public WebDriver driver;
    public LogoutPage(WebDriver driver)
    {
        this.driver=driver;
    }
    By checkmessage=By.xpath("//h1[normalize-space()='Logged In Successfully']");

    public void setCheckmessage()
    {
        String message=driver.findElement(checkmessage).getText();
        System.out.println(message);
    }
}
