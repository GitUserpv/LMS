package Utils;

	import org.openqa.selenium.*;
	import org.openqa.selenium.support.ui.ExpectedConditions;
	import org.openqa.selenium.support.ui.WebDriverWait;
	import java.time.Duration;

	public class waitUtils {

	    private WebDriver driver;
	    private WebDriverWait wait;

	    // Default timeout
	    private static final int DEFAULT_TIMEOUT = 20;

	    // Constructor with default timeout
	    public waitUtils(WebDriver driver) {
	        this.driver = driver;
	        this.wait = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT));
	    }

	    // Constructor with custom timeout
	    public waitUtils(WebDriver driver, int timeoutInSeconds) {
	        this.driver = driver;
	        this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
	    }

	    // Wait for element to be visible
	    public WebElement waitForVisibility(WebElement element) {
	        return wait.until(ExpectedConditions.visibilityOf(element));
	    }

	    public WebElement waitForVisibility(By locator) {
	        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	    }

	    // Wait for element to be clickable
	    public WebElement waitForClickable(WebElement element) {
	        return wait.until(ExpectedConditions.elementToBeClickable(element));
	    }

	    public WebElement waitForClickable(By locator) {
	        return wait.until(ExpectedConditions.elementToBeClickable(locator));
	    }

	    // Wait for presence in DOM
	    public WebElement waitForPresence(By locator) {
	        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
	    }

	    // Wait for alert to be present
	    public Alert waitForAlert() {
	        return wait.until(ExpectedConditions.alertIsPresent());
	    }

	    // Wait for specific text in element
	    public boolean waitForText(WebElement element, String text) {
	        return wait.until(ExpectedConditions.textToBePresentInElement(element, text));
	    }
	

}
