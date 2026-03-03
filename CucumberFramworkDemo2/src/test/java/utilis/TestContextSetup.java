package utilis;

import org.openqa.selenium.WebDriver;
import pageObjects.PageObjectManager;

import java.io.IOException;

public class TestContextSetup
{
   public WebDriver driver;
   public PageObjectManager pageObjectManager;
   public TestBase testBase;
   public TestContextSetup() throws InterruptedException, IOException {

      testBase=new TestBase();
      pageObjectManager =new PageObjectManager(testBase.WebDriverManager());
   }
}
