package pageObjects;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utilis.TestContextSetup;

import java.time.Duration;

public class LogoutPageObjects {
    public WebDriver driver;
    public LogoutPageObjects(WebDriver driver)
    {
        this.driver=driver;
    }

    By checklogoutmessage = By.xpath("//h6[normalize-space()='Welcome back, Vaibhav Shejwal! You have 1 document']");
    By searchlogoutoptionusingdropdown= By.xpath("(//i[@class='icon-fa-caret-down m-left-1 p-inline-0'])[1]");
    By clickonlogoutoption= By.xpath("(//button[normalize-space()='Log Out'])[1]");
    By clickondownloadresumeoption= By.xpath("//i[@class='icon icon-fi-download']");
    By capturealertmessage=By.cssSelector(".text-center.m-top-no.m-inline-no.m-bottom-1");

    public void setChecklogoutmessage()
    {
       String capturedchecklogoutmessage = driver.findElement(checklogoutmessage).getText();
       System.out.println(capturedchecklogoutmessage);
    }
    public void setsearchlogoutoptionusingdropdown()
    {
        driver.findElement(searchlogoutoptionusingdropdown).click();

    }
    public void setclickonlogoutoption()
    {
        driver.findElement(clickonlogoutoption).click();

    }
    public void setclickondownloadresumeoption() throws InterruptedException {
        driver.findElement(clickondownloadresumeoption).click();
        Thread.sleep(8000);

    }
    public void setcapturealertmessage()
    {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement frame = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//iframe[@id='newFrameId']")));
        driver.switchTo().frame(frame);
        String ifrmaemessagecaptured = driver.findElement(capturealertmessage).getText();
        System.out.println(ifrmaemessagecaptured);
        driver.findElement(By.xpath("//i[@class='icon modal-close icon-fi-close text-label ugyeXRyVp1Kg8kYay3xMiA==']")).click();
        driver.switchTo().defaultContent();

    }



}
