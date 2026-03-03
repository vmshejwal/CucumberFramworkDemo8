package PageObjectModel;

import org.openqa.selenium.WebDriver;
import utilis.TestContextSetup;

public class PageObjectManager {
   public WebDriver driver;
    PageObjectManager pageObjectManager;

    HomePage homePage;
    LoginPage loginPage;
    LogoutPage logoutPage;
    TestContextSetup testContextSetup;
    public PageObjectManager(WebDriver driver)
    {
        this.driver=driver;
    }
    public HomePage getHomePage()
    {
        HomePage homePage=new HomePage(driver);
        return homePage;
    }
    public LoginPage getLoginPage()
    {
        LoginPage loginPage=new LoginPage(driver);
        return loginPage;
    }
    public LogoutPage getLogoutPage()
    {
        LogoutPage logoutPage=new LogoutPage(driver);
        return logoutPage;
    }
    public PracticePage getPracticePage()
    {
        PracticePage practicePage=new PracticePage(driver);
        return practicePage;
    }


}
