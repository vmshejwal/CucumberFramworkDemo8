package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OffersPage
{
    public WebDriver driver;
    public OffersPage(WebDriver driver)
    {
        this.driver= driver;
    }

     private By searchField= By.xpath("//input[@id='search-field']");
     private By searchsameProductName=By.cssSelector("tr td:nth-child(1)");

    public void getSearchField(String name2)
    {
        driver.findElement(searchField).sendKeys(name2);
    }
    public String getsearchsameProductname()
    {
        return driver.findElement(searchsameProductName).getText();
    }
}