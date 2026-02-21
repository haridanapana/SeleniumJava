package Selenium;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v113.emulation.Emulation;

import java.util.Optional;

public class GeolocationEmulation {
	public static void main(String[] args) {
		// Set the path to the ChromeDriver executable
		System.setProperty("webdriver.chrome.driver", "C:\\chromeDriver\\chromedriver.exe");

		// Initialize ChromeOptions
		ChromeOptions options = new ChromeOptions();

		// Start ChromeDriver
		ChromeDriver driver = new ChromeDriver(options);

		// Access Chrome DevTools Protocol (CDP)
		DevTools devTools = driver.getDevTools();
		devTools.createSession();

		// Set geolocation coordinates (latitude, longitude, accuracy)
		double latitude = 37.7749; // Example: San Francisco
		double longitude = -122.4194;
		double accuracy = 1;

		devTools.send(
				Emulation.setGeolocationOverride(Optional.of(latitude), Optional.of(longitude), Optional.of(accuracy)));

		// Open a website to test geolocation
		driver.get("https://www.google.com/maps");

		// Wait for a while to observe the behavior
		try {
			Thread.sleep(10000); // 10 seconds
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		// Close the browser
		driver.quit();
	}
}
