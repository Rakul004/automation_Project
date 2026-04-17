package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import basePage.BasePage;

public class DashboardPage extends BasePage {

	// Constructor
	public DashboardPage(WebDriver driver) {
		super(driver);

	}

	@FindBy(xpath = "//button[contains(@title,'Assign Leave')]")
	WebElement assignLeaveBtn;

	public void clickAssignLeaveBtn() {

		wait.until(ExpectedConditions.elementToBeClickable(assignLeaveBtn));
		assignLeaveBtn.click();
	}

}
