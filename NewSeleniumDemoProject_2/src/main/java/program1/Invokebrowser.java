package program1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;



public class Invokebrowser {
    public static void main(String[] args) {
        // Step 1: Set the path to ChromeDriver
        //System.setProperty("webdriver.chrome.driver", "C:\\drivers");
        WebDriverManager.chromedriver().setup();
        // Step 2: Initialize WebDriver
        WebDriver driver = new ChromeDriver();

        // Step 3: Open a website
        driver.get("https://www.google.com");

        // Step 4: Print page title
        System.out.println("Page title is: " + driver.getTitle());

        // Step 5: Close browser
        driver.quit();
    }
}