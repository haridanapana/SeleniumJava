package Selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MakeMyTrip {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\haribabu.d\\Downloads\\chromedriver.exe");
		// Instantiate a ChromeDriver class.
		WebDriver driver = new ChromeDriver();

		// Maximize the browser
		driver.manage().window().maximize();

		// Navigate to the URL
		driver.get("https://www.makemytrip.com/");

		// Wait for the page to load
		Thread.sleep(5000); // Adjust the sleep time as needed
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		if (driver.findElement(By.xpath("//span[contains(@class,'commonModal__close')]")).isEnabled()) {
			driver.findElement(By.xpath("//span[contains(@class,'commonModal__close')]")).click();
		}
		driver.findElement(
				By.xpath("//*[contains(text(), 'One Way')]/following-sibling::*[contains(text(), 'Round Trip')]"))
				.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("//input[@id='fromCity']")).click();
		driver.findElement(By.xpath("//input[contains(@placeholder,'From']")).sendKeys("Hyderabad");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//input[@id='toCity']")).click();
		driver.findElement(By.xpath("//input[contains(@placeholder,'To']")).sendKeys("Bengaluru");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//a[contains(text(),'Search')]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		System.out.println(driver.findElement(By.xpath("//span[contains(text(),'Flights from')]")).getText());
		driver.close();

	}

}
