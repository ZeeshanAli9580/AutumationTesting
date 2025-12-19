package day2;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorDemo {
    public static void main(String[] args) {
        System.out.println("This is a demo class for locators.");
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.flipkart.com/");// this will open the small window
        // will add manage to maximize the window
        driver.manage().window().maximize();
    }
}
