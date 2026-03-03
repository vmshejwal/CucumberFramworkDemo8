package PageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PracticePage {
    public WebDriver driver;
    public PracticePage(WebDriver driver)
    {
        this.driver=driver;
    }
    By clickonloginpage= By.xpath("//a[normalize-space()='Test Login Page']");

    public void setClickonloginpage()
    {
        driver.findElement(clickonloginpage).click();
    }

}
