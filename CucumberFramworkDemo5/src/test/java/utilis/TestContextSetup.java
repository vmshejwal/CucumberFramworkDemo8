package utilis;

import PageObjectModel.PageObjectManager;
import org.openqa.selenium.WebDriver;

import java.io.IOException;

public class TestContextSetup {
    TestContextSetup testContextSetup;
    public WebDriver driver;
    public TestBase testBase;
    public PageObjectManager pageObjectManager;
    public TestContextSetup() throws IOException {
        testBase=new TestBase();
        pageObjectManager=new PageObjectManager(testBase.WebDriverManager());
    }
}
