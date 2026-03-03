package cucumberOptions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class TestNGRunner {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver;

       driver=new ChromeDriver();
       driver.get("https://rahulshettyacademy.com/loginpagePractise/");

       driver.manage().window().maximize();

     List<WebElement> links= driver.findElements(By.tagName("a"));

     System.out.println(links.size());

        String title=driver.getTitle();
        System.out.println(title);
        String windowid= driver.getWindowHandle();
        System.out.println(windowid);

        driver.findElement(By.xpath("//a[normalize-space()='Top Deals']")).click();
        Set<String> windowids=driver.getWindowHandles();
        List<String> windowlist= new ArrayList<>(windowids);
        System.out.println(windowids);
        Thread.sleep(5000);
        driver.switchTo().window(windowlist.get(1));
        Thread.sleep(5000);
        driver.findElement(By.xpath("//input[@id='search-field']")).sendKeys("Tomato");

       // driver.findElement(By.partialLinkText("Deals")).click();



    }
}
