package pageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage
{
    public WebDriver driver;
    private String userid00="rahulshettyacademy";
    private String passcode="Learning@830$3mK2";
    public LoginPage(WebDriver driver)
    {
        this.driver=driver;
    }
    By userid=By.xpath("//input[@id='username']");
    By password=By.xpath("(//input[@id='password'])[1]");
    By selectuserbtn=By.xpath("//label[2]//span[2]");
    By tickcheckbox=By.xpath("//input[@id='terms']");
    By clicksignbtn=By.xpath("//input[@id='signInBtn']");

    public void setUserid()
    {
        driver.findElement(userid).sendKeys(userid00);
    }
    public void setPassword()
    {
        driver.findElement(password).sendKeys(passcode);
    }

    public void setSelectuserbtn()
    {
        driver.findElement(selectuserbtn).click();
    }

    public void setTickcheckbox()
    {
        driver.findElement(tickcheckbox).click();
    }
    public void setClicksignbtn()
    {
        driver.findElement(clicksignbtn).click();
    }

}
