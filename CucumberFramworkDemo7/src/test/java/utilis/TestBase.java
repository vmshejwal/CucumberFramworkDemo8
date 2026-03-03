package utilis;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class TestBase {
    public WebDriver driver;
    public WebDriver WebDriverManager () throws IOException {
        FileInputStream fis= new FileInputStream(System.getProperty("user.dir")+"//src//test//resources//global.properties");
        Properties proper= new Properties();
        proper.load(fis);
        String browser= proper.getProperty("browser");
if(driver==null)
{
                    if(browser.equalsIgnoreCase("chrome"))
                          {
                              driver=new ChromeDriver();
                          }
                                else if (browser.equalsIgnoreCase("firefox"))
                                {
                                    driver=new FirefoxDriver();
                                }
                                     String url= proper.getProperty("QAUrl");
                                     driver.get(url);
                                     driver.manage().window().maximize();
}
return driver;
    }

}
