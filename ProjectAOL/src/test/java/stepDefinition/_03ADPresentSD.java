package stepDefinition;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import pageObject.Homepage;
import utilities.BrowserConnection;

public class _03ADPresentSD {
	static WebDriver driver;
	public static Logger Log = LogManager.getLogger(BrowserConnection.class.getName());
	Homepage page;
	
	@Given("Get the driver from uiSD")
	public void gettingTheDriver() {
		driver = _02UiSD.getDriver();
		page = new Homepage(driver);
	}
	
	@Then("Validate Advertisement is loaded in the Advertisement Container")
	public void cssLayout() throws InterruptedException {
		//boolean loadedAD = page.isContainerHasAd();
		//Assert.assertTrue("The Advertisement is not loaded in the container", loadedAD);
		Thread.sleep(3000);
		List<String> loadedAD = page.getActiveAds();
		Assert.assertFalse("No Advertisement loaded!", loadedAD.isEmpty());
		System.out.println("The Advertisement is loaded in the container");
		Log.info("The Advertisement is loaded in the container");
	}

	public static WebDriver getDriver() {
		return driver;
	}
}
