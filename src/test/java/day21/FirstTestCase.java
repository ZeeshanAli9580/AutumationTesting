package day21;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FirstTestCase {

	/*
	 * test case 1. launch the Chrome browser 2. Open the URL
	 * "https://demo.opencart.com/"
	 *  3. validate the title and the title should be
	 * "Your Store " 
	 * 4. close the browser
	 */
	public static void main(String[] args) {
		System.out.println(" launch the Chrome browser ");
		// ChromeDriver driver= new ChromeDriver();
		WebDriver driver = new ChromeDriver();
		// 2. Open the URL "https://demo.opencart.com/"
		driver.get("https://demo.opencart.com/");

		// 3. validate the title and the title should be "Your Store "
		String act_titile = driver.getTitle();
		if (act_titile.equals("Your Store")) {
			System.out.println("The result is pass ");
		} else {
			System.out.println("the result is fail");
		}
		//close the browser
		//driver.close();

	}

}
