package pageObjectModel;

import org.openqa.selenium.WebDriver;

public class PageObjectManager {
    public WebDriver driver;
    public PageObjectManager(WebDriver driver)
    {
         this.driver=driver;
    }
    public HomePage homePage()
    {
        HomePage homePage=new HomePage(driver);
        return homePage;
    }
    public LoginPage loginPage()
    {
        LoginPage loginPage=new LoginPage(driver);
        return loginPage;
    }
    public LogoutPage logoutPage()
    {
        LogoutPage logoutPage=new LogoutPage(driver);
        return logoutPage;
    }


}
