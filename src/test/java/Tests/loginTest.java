package Tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import Base.driverFactory;
import Base.testBase;
import Pages.loginPage;
import Utils.configReader;

public class loginTest extends testBase{

	@Test
	public void testLogin() {
		loginPage lp = new loginPage(driverFactory.getDriver());
		lp.login(configReader.get("username"), configReader.get("password"));

		//Assert.assertEquals(driverFactory.getDriver().getTitle(), "Dashboard");
	}

}
