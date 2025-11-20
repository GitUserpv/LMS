package Base;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import Utils.configReader;

public class testBase {

	@BeforeClass
	@Parameters({ "browser" })
	public void setup(String browser) {
		driverFactory.initDriver(browser);
		driverFactory.getDriver().manage().window().maximize();
		driverFactory.getDriver().get(configReader.get("url"));
	}

	@AfterClass
	public void tearDown() {
		driverFactory.quitDriver();
	}

}
