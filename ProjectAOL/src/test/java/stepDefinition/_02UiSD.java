package stepDefinition;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObject.Homepage;
import utilities.BrowserConnection;

public class _02UiSD {
	static WebDriver driver;
	public static Logger Log = LogManager.getLogger(BrowserConnection.class.getName());
	Homepage page;
	
	@Given("Get the driver from AOLSD")
	public void gettingTheDriver() {
		driver = _01AOLSD.getDriver();
		page = new Homepage(driver);
	}
	
	@When("The Advertisement container present")
	public void containerPresent() {
		boolean present = page.isContainerPresent();
		Assert.assertTrue("The Advertisement Container is not present", present);
		System.out.println("The Advertisement Container is present");
		Log.info("The Advertisement Container is present");
	}
	
	@Then("The Container present in right side of the Homepage")
	public void cssLayout() {
		boolean layoutRight = page.isCotainerPresentInTheRightSide();
		Assert.assertTrue("The Advertisement Container is not present in the right side", layoutRight);
		System.out.println("The Advertisement Container is present in the right side");
		Log.info("The Advertisement Container is present in the right side");
	}
	
	public static WebDriver getDriver() {
		return driver;
	}
}
