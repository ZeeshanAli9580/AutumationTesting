package intellipatAssighment_1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class TestEdgeBrowser {
    public static void main(String[] args) {
        System.out.println("Test Edge Browser");
        WebDriver driver = new EdgeDriver();
        driver.get("https://www.flipkart.com/");
        System.out.println("Browser title is: "+    driver.getTitle());
        driver.close();
    }
}
