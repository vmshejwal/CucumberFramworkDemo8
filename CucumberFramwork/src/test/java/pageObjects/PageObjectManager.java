package pageObjects;

import org.openqa.selenium.WebDriver;
import utilis.GenericUtilis;

public class PageObjectManager
{
    public WebDriver driver;
    public LandingPage landingPage;
    public OffersPage offerspage;
    public  CheckOutPage checkOutPage;
    //public GenericUtilis genericUtilis;

    public PageObjectManager (WebDriver driver)
    {
        this.driver=driver;
    }

    public LandingPage getLandingPage()
    {
        landingPage= new LandingPage(driver);
        return landingPage;
    }

    public OffersPage getOfferPage()
    {
        offerspage= new OffersPage(driver);
        return offerspage;
    }
    public CheckOutPage getCheckOutPage()
    {
        checkOutPage= new CheckOutPage(driver);
        return checkOutPage;
    }
    /*public GenericUtilis getGenericUtilis()
    {
        genericUtilis=new GenericUtilis(driver);
        return genericUtilis;
    }*/
}
