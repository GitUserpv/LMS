package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class universalPage {
	
	public universalPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	
}
