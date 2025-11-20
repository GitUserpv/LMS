package Utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.apache.commons.io.FileUtils;

public class captureScreenshot {

	// Capture screenshot and return the path
	public static String captureScreenshot(WebDriver driver, String screenshotName) {
		// Format timestamp for uniqueness
		String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
		String filePath = System.getProperty("user.dir") + "/screenshots/" + screenshotName + "_" + timestamp + ".png";

		try {
			TakesScreenshot ts = (TakesScreenshot) driver;
			File srcFile = ts.getScreenshotAs(OutputType.FILE);
			File destFile = new File(filePath);
			FileUtils.copyFile(srcFile, destFile);
			System.out.println("Screenshot saved: " + filePath);
		} catch (IOException e) {
			System.err.println("Failed to capture screenshot: " + e.getMessage());
		}
		return filePath;
	}
}
