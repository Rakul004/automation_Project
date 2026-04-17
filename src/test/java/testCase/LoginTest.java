package testCase;

import org.testng.annotations.Test;

import baseTest.BaseTest;
import pageObjects.LoginPage;

public class LoginTest extends BaseTest {

	@Test
	public void loginPage() {

		LoginPage lp = new LoginPage(driver);

		lp.enterUserName(properties.getProperty("username"));
		lp.enterPassword(properties.getProperty("password"));
		lp.clickLogin();

	}

}
