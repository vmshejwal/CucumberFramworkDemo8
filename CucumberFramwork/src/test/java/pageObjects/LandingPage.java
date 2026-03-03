package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LandingPage
{
    public WebDriver driver;

    public LandingPage(WebDriver driver)
    {
          this.driver=driver;
    }
    private By search= By.xpath("//input[@type='search']");
    private By productname=By.xpath("//h4[text()='Tomato - 1 Kg']");
    private By topDeals=By.linkText("Top Deals");
    private By increaseitemtocart= By.xpath("//a[normalize-space()='+']");
    private By addtocart=By.xpath("//button[text()='ADD TO CART']");



    public void searchItem(String name)
    {
        driver.findElement(search).sendKeys(name);
    }
    public void getsearchItem()
    {
        driver.findElement(search).getText();
    }
    public String getProductName()
    {
       return driver.findElement(productname).getText().split("-")[0].trim();

    }
    /*public String extractActualNameofProduct()
    {
           String actualword = getProductName();
        actualword
           return actualword;
    }*/
    public void clickTopDeals()
    {
        driver.findElement(topDeals).click();
    }

    public String getTileOfLandingpage()
    {
        return driver.getTitle();
    }

    public void clickToincreseitemstoCart(int quantity)
    {
                 int i=quantity-1;
                while (i>0)
                     {
                         driver.findElement(increaseitemtocart).click();
                         i--;
                     }


    }
    public  void clickToAddtoCart()
    {
        driver.findElement(addtocart).click();
    }




}
