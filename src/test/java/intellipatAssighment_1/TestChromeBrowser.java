package intellipatAssighment_1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestChromeBrowser {
    public static void main(String[] args) {
        System.out.println("Test Chrome Browser");
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.flipkart.com/");
        //System.out.println("Browser title is: ");
        driver.close();
    }
}
