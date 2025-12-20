package intellipatAssighment_1;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class TestMozillaBrowser {
    public static void main(String[] args) {
        WebDriver driver = new FirefoxDriver();
        System.out.println("Hello firfox driver loaded");
        driver.get("https://www.flipkart.com/");
        System.err.println("url Opened");
        driver.close();
    }
    
}
