package pageObjects;

import org.openqa.selenium.WebDriver;

public class PageObjectManager {
    public WebDriver driver;
    LoginPageObjects loginPageObjects;
    LogoutPageObjects logoutPageObjects;
    public PageObjectManager(WebDriver driver)
    {
        this.driver=driver;
    }
    public LoginPageObjects getloginPageObjects()
    {
        loginPageObjects=new LoginPageObjects(driver);
        return loginPageObjects;
    }
    public LogoutPageObjects getlogoutPageObjects()
    {
        logoutPageObjects=new LogoutPageObjects(driver);
        return logoutPageObjects;
    }
}
