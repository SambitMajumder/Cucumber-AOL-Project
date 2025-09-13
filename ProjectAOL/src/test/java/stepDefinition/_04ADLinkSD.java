package stepDefinition;

import java.util.Set;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObject.Homepage;
import utilities.BrowserConnection;

public class _04ADLinkSD {
	static WebDriver driver;
	public static Logger Log = LogManager.getLogger(BrowserConnection.class.getName());
	Homepage page;
	String parentWindow ="";
	
	@Given("Get The driver from ADPresentSD")
	public void gettingTheDriver() {
		driver = _03ADPresentSD.getDriver();
		page = new Homepage(driver);
		parentWindow = driver.getWindowHandle();
	}
	
	@When("Click the Advertisement Link")
	public void clickTheAdvertisementLink() throws InterruptedException {
		page.clickAdvertisement();
		Thread.sleep(2000);
	}
	
	@Then("New Advertisement page should be opened")
	public void verifyNewAdvertisementPage() throws InterruptedException {
		Set<String> windowHandles = driver.getWindowHandles();
		for(String currentWindow : windowHandles) {
			if(!currentWindow.equals(parentWindow)) {
				driver.switchTo().window(currentWindow);
				Thread.sleep(2000);
				System.out.println("Switched to the new window -> Page Title: " + driver.getTitle());
				break;
			}
		}
		
		System.out.println("The current opened window URL: -> " + driver.getCurrentUrl());
		driver.switchTo().window(parentWindow);
		String parentWindowURL = driver.getCurrentUrl();
		System.out.println("Switched to parent window -> " + parentWindowURL);
		Assert.assertEquals("URL mismatch", "https://www.aol.com/", parentWindowURL);
		Thread.sleep(1000);
	}
	
	public static WebDriver getDriver() {
		return driver;
	}
}
