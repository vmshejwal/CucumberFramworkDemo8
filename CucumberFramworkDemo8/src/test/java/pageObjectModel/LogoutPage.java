package pageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LogoutPage
{
    public WebDriver driver;
    public LogoutPage(WebDriver driver)
    {
        this.driver=driver;
    }
    By logoutpagewording=By.xpath("//h1[normalize-space()='Shop Name']");
    public void setLogoutpagewording()
    {
        String logoutpagetext=driver.findElement(logoutpagewording).getText();
        System.out.println(logoutpagetext);
    }
}
