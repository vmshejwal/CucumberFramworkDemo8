package utilies;

import pageObjectModel.PageObjectManager;

import java.io.IOException;

public class TestContextSetup {
    public TestContextSetup testContextSetup;
    public TestBase testBase;
    public PageObjectManager pageObjectManager;
    public TestContextSetup() throws IOException {
        testBase= new TestBase();
        pageObjectManager=new PageObjectManager(testBase.WebDriverManager());
    }
}
