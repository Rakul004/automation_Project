package testCase;

import org.testng.annotations.Test;

import baseTest.BaseTest;
import pageObjects.DashboardPage;

public class DashboardTest extends BaseTest {
	
	@Test(dependsOnMethods = "testCase.LoginTest.loginPage")
	public void clickDashBoard() {
		
		DashboardPage dp = new DashboardPage(driver);

		dp.clickAssignLeaveBtn();

	}

}
