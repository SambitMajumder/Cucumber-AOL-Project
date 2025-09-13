package utilities;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserConnection {
	public static WebDriver driver;

	public static void intializeDriver() throws IOException, InterruptedException {
		ReadPropertyFile readOb = new ReadPropertyFile();
		
		if (readOb.getBrowserName().equalsIgnoreCase("chrome")) {
			System.setProperty("webdriver.chrome.driver", readOb.getDriver());
			driver = new ChromeDriver();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.manage().window().maximize();
		} else if (readOb.getBrowserName().equalsIgnoreCase("firefox")) {
			// code for Fire Fox Browser
		} else {
			// code for IE
		}
		Thread.sleep(7000);
	}
	
	public static WebDriver getDriver() {
		return driver;
	}
}
