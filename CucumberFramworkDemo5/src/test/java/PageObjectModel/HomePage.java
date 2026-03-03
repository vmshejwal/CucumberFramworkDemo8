package PageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
    public WebDriver driver;
    public HomePage(WebDriver driver)
    {
        this.driver=driver;
    }
    By clickonpracticeopt=By.xpath("//a[normalize-space()='Practice']");

    public void setClickonpracticeopt()
    {
        driver.findElement(clickonpracticeopt).click();;
    }

}
