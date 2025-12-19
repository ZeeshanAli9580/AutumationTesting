package day21;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment_1 {
    public static void main(String[] args) {
        /*
         * Assignment 1.
         * 1. launch the Chrome browser
         * 2. Open the URL "https://www.flipkart.com/"
         * 3. validate the title and the title should be "Online Shopping India Mobile, Cameras, Lifestyle & more Online @ Flipkart.com "
         * 4. close the browser
         */
        System.out.println(" launching the Chrome browser ");

        // Load the driver
        WebDriver driver = new ChromeDriver();
        // 2. Open the URL "https://www.flipkart.com/"
        driver.get("https://www.flipkart.com/");
        // 3. validate the title and the title should be "Online Shopping India Mobile, Cameras, Lifestyle & more Online @ Flipkart.com "
        String actual_title = driver.getTitle();
        System.out.println();
        System.out.println(actual_title);
        String expected_title = "Online Shopping India Mobile, Cameras, Lifestyle & more Online @ Flipkart.com";
        if (actual_title.equals(expected_title)) {
            System.out.println("The result is pass ");
        } else {
            System.out.println("the result is fail");

        }
        driver.close();
    }
}

