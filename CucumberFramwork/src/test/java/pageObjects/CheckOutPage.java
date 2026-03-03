package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckOutPage
{
    public WebDriver driver;

    public CheckOutPage(WebDriver driver)
    {
          this.driver=driver;
    }

    private By clickoncartbutton=By.xpath("//img[@alt='Cart']");
    private By proceedtocheckout=By.xpath("//button[text()='PROCEED TO CHECKOUT']");
    private By promobutton= By.xpath("//button[@class='promoBtn']");
    private By placeorder=By.xpath("//button[text()='Place Order']");

    public void checkoutitems()
    {
        driver.findElement(clickoncartbutton).click();
        driver.findElement(proceedtocheckout).click();
    }
    public Boolean verifyPromoBtn()
    {
        return driver.findElement(promobutton).isDisplayed();
    }
    public Boolean verifyPlaceOrderBtn()
    {
        return driver.findElement(placeorder).isDisplayed();
    }




}
