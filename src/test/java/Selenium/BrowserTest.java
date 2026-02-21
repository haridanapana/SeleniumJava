package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserTest {

	public static void main(String args[]) {
		System.setProperty("webdriver.chrome.driver", "C:\\chromeDriver\\chromedriver.exe");
		// Instantiate a ChromeDriver class.
		WebDriver driver = new ChromeDriver();

		// Maximize the browser
		driver.manage().window().maximize();

		try {
			// Navigate to the URL
			driver.get("https://www.hematology.org/meetings/annual-meeting/schedule-and-program/cme");

			// Wait for the page to load
			Thread.sleep(5000); // Adjust the sleep time as needed

			// Locate the elements containing the venue details
			System.out.println("Title:" + driver.findElement(By.xpath("//*[@id=\"CE Credit\"]/h3")).getText());
			System.out.println("*********");
			System.out.println(
					"Venue:" + driver.findElement(By.xpath("//*[@id=\"CE Credit\"]/table[1]/tbody/tr/td")).getText());
			System.out.println("*********");
			System.out.println("Description:" + driver
					.findElement(
							By.xpath("//table/following-sibling::text()[normalize-space()][preceding-sibling::h4]"))
					.getText());
			driver.close();
		} catch (Exception e) {

		}
	}
}
