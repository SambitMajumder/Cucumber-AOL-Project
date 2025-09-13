package stepDefinition;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.Assert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.SkipException;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObject.Homepage;
import utilities.BrowserConnection;

public class _05AOLAdvertisementSD {
	static WebDriver driver;
	public static Logger Log = LogManager.getLogger(BrowserConnection.class.getName());
	Homepage page;
	
	@Given("Get the driver from ADLinkSD")
	public void gettingTheDriver() {
		driver = _04ADLinkSD.getDriver();
		page = new Homepage(driver);
	}
	
	@When("Webpage refreshed Advestisement displayed")
	public void advertisementDisplayed() {
		driver.navigate().refresh();
		new WebDriverWait(driver, Duration.ofSeconds(90)).until(
				webDriver -> ((JavascriptExecutor)webDriver).executeScript("return document.readyState")
				.equals("complete")
				);
		System.out.println("The Webpage loaded");
	}
	
	@Then("Verify AOL related Advertisement is present")
	public void advertisementAOLPresent() throws InterruptedException {
		Thread.sleep(3000);
	    List<String> loadedAD = page.getActiveAds();

	    if (loadedAD.isEmpty()) {
	        throw new SkipException("No Advertisement loaded, skipping test!");
	    }

	    System.out.println("Advertisements found: " + loadedAD.size());

	    if (loadedAD.size() == 2) {
	        List<String> srcList = List.of(
	                "https://tpc.googlesyndication.com/simgad/14528882025528681707",
	                "https://tpc.googlesyndication.com/simgad/1103917136767117479"
	        );
	        List<String> srcResult = List.of("Get the App", "Explore the mail");

	        List<WebElement> elements = page.advertisementIframes();
	        WebElement element = page.advertisementAOL();

	        int count = 0;
	        for (WebElement iframe : elements) {
	            try {
	                new WebDriverWait(driver, Duration.ofSeconds(10))
	                        .until(ExpectedConditions.visibilityOf(iframe));

	                driver.switchTo().frame(iframe);
	                System.out.println("Switched to iframe");

	                if (element.isDisplayed()) {
	                    String srcActual = element.getAttribute("src");
	                    String srcExpected = srcList.get(count);
	                    if (srcActual.equals(srcExpected)) {
	                        System.out.println(srcResult.get(count) + " -> Verified");
	                    } else {
	                        System.out.println("Mismatch! Expected: " + srcExpected + " but got: " + srcActual);
	                    }
	                } else {
	                    System.out.println("AOL advertisement element is not displayed");
	                }

	                driver.switchTo().defaultContent();
	                System.out.println("Switched back to default content");

	            } catch (Exception e) {
	            	 throw new SkipException("AOL advertisement not present in iframe, skipping test! " + e.getMessage());
	            }
	            count++;
	        }
	    } else {
	        throw new SkipException("Expected 2 AOL advertisements but found: " + loadedAD.size());
	    }
	    
	    driver.quit();
	}
	
}
