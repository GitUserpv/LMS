package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utils.waitUtils;

public class loginPage {

	private waitUtils wait;

	public loginPage(WebDriver driver) {
	        this.wait = new waitUtils(driver, 30);
	        PageFactory.initElements(driver, this);
	    }

	@FindBy(id = "username")
	WebElement username;

	@FindBy(id = "password")
	WebElement password;

	@FindBy(xpath = "//button[text()='LOG IN']")
	WebElement loginBtn;

	// new WebDriverWait(driver,
	// Duration.ofSeconds(10)).until(ExpectedConditions.visibilityOf(username));

	public void login(String user, String pass) {

		wait.waitForVisibility(username).sendKeys(user);
		wait.waitForVisibility(password).sendKeys(pass);
		wait.waitForClickable(loginBtn).click();
	}
}
