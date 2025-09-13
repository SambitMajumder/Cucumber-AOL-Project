package pageObject;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Homepage {
	WebDriver driver;

	public Homepage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//*[@id='rmp-container-Hero-2-MultiCol-1-Rmp']/div/div")
	private WebElement advertisementContainer;
	
	@FindBy(xpath = "//*[@id='rmp-container-Hero-2-MultiCol-1-Rmp']/div/div/div/div/iframe")
	private List<WebElement> advertisementIframes;
	
	@FindBy(xpath = "//*[@class='GoogleActiveViewElement']//descendant::img")
	private WebElement advertisementAOL;
	
	private void highlightTheWebElement(WebElement element) throws InterruptedException {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].style.border='3px solid red'", element);
        Thread.sleep(1000);
    }
	
	//If the container is present or not
	public boolean isContainerPresent() {
		try {
	        new WebDriverWait(driver, Duration.ofSeconds(40))
	                .until(ExpectedConditions.visibilityOf(advertisementContainer));

	        highlightTheWebElement(advertisementContainer);
	        return true;

	    } catch (TimeoutException e) {
	        System.out.println("Advertisement container not visible: " + e.getMessage());
	        return false;
	    } catch (Exception e) {
	        System.out.println("Unexpected error: " + e.getMessage());
	        return false;
	    }
	}
	
	
	//Verify Advertisement container layout
	public boolean isCotainerPresentInTheRightSide() {
		int containerFromLeft = advertisementContainer.getLocation().getX();
		int containerWidth = advertisementContainer.getSize().getWidth();
		int containerRightEdge = containerFromLeft + containerWidth;
		
		int pageWidth = driver.manage().window().getSize().getWidth();
		int middle = pageWidth/2;
		if(containerRightEdge > middle) {
			return true;
		}
		return false;
	}
	
	//Verify container has ad
//	public boolean isContainerHasAd() {
//	    try {
//	        new WebDriverWait(driver, Duration.ofSeconds(40))
//	                .until(ExpectedConditions.visibilityOf(advertisementIframe));
//
//	        highlightTheWebElement(advertisementIframe);
//	        Thread.sleep(1000);
//	        String srcString = advertisementIframe.getAttribute("src");
//	        System.out.println("The Src string value: -> " + srcString);
//	        
//	        return Optional.ofNullable(srcString)
//	        		.map(x->x.trim())
//	        		.filter(s->!s.isEmpty())
//	        		.isPresent();
//
//	    } catch (TimeoutException e) {
//	        System.out.println("Advertisement iframe not visible: " + e.getMessage());
//	        return false;
//	    } catch (Exception e) {
//	        System.out.println("Unexpected error: " + e.getMessage());
//	        return false;
//	    }
//	}
	
	public List<String> getActiveAds() {
	    List<String> adS = new ArrayList<>();

	    for (WebElement iframe : advertisementIframes) {
	        try {
	            new WebDriverWait(driver, Duration.ofSeconds(10))
	                .until(ExpectedConditions.visibilityOf(iframe));

	            if (iframe.isDisplayed() && iframe.isEnabled()) {
	                highlightTheWebElement(iframe); 
	                String srcString = iframe.getAttribute("src");
	                if (srcString != null && !srcString.trim().isEmpty()) {
	                    adS.add(srcString);
	                    System.out.println("Ad iframe src found: ->" + srcString);
	                }
	            }
	        } catch (Exception e) {
	            System.out.println("Iframe not interactable: " + e.getMessage());
	        }
	    }
	    return adS;
	}
	
	//Click the advertisement
	public void clickAdvertisement() {
		try {
			advertisementContainer.click();
			System.out.println("Link Clicked!");
		} catch (Exception e) {
	        System.out.println("Unexpected error: " + e.getMessage());
	    }
	}
	
	public List<WebElement> advertisementIframes() {
		return advertisementIframes;
	}
	
	public WebElement advertisementAOL() {
		return advertisementAOL;
	}
	
	
}














