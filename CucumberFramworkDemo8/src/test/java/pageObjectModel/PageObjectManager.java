package pageObjectModel;

import org.openqa.selenium.WebDriver;

public class PageObjectManager {
    public WebDriver driver;
    //public LoginPage loginPage;
    //public LogoutPage logoutPage;
    public PageObjectManager(WebDriver driver)
    {
        this.driver=driver;
    }

    public LoginPage loginPage()
    {
        LoginPage loginPage= new LoginPage(driver);
        return loginPage;
    }

    public LogoutPage logoutPage()
    {
        LogoutPage logoutPage=new LogoutPage(driver);
        return logoutPage;
    }
}
