package utilis;

import org.openqa.selenium.WebDriver;
import pageObjects.PageObjectManager;

import java.io.IOException;

public class TestContextSetup
{
    public WebDriver driver;
    public String productName;
    public PageObjectManager pageObjectManager;
    public TestBase testBase;
    public GenericUtilis genericUtilis;
    public TestContextSetup() throws IOException {
        testBase=new TestBase();
        pageObjectManager=new PageObjectManager(testBase.WebDriverManager());
        genericUtilis=new GenericUtilis(testBase.WebDriverManager());
    }
}
