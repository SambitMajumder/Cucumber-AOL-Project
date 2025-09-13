package stepDefinition;

import java.io.IOException;
import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utilities.BrowserConnection;

public class _01AOLSD {
	static WebDriver driver;
	public static Logger Log = LogManager.getLogger(BrowserConnection.class.getName());

	@Given("User opens the browser")
	public void browerConnection() throws IOException, InterruptedException {
		BrowserConnection.intializeDriver();
		driver = BrowserConnection.getDriver();
		Log.info("Chrome Browser is launching...");
		System.out.println("Chrome Browser is launching..");
	}

	@When("Navigate to the website URL {string}")
	public void enterTheWebsiteUrl(String string) {
		driver.get(string);
		new WebDriverWait(driver, Duration.ofSeconds(90)).until(
				webDriver -> ((JavascriptExecutor)webDriver).executeScript("return document.readyState")
				.equals("complete")
				);
		Log.info("Opened the Website URL!");
		System.out.println("Opened the Website URL!");
	}
	
	@Then("Validate the Title of the Website")
	public void getWebsiteTitle() throws InterruptedException {
		String websiteTitle = driver.getTitle();
		Log.info("Website title is: " + websiteTitle);
	    System.out.println("Website title is: " + websiteTitle);
	    Thread.sleep(2000);
	}
	
	
	public static WebDriver getDriver() {
		return driver;
	}
}
