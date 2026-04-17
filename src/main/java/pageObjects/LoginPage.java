package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import basePage.BasePage;

public class LoginPage extends BasePage{
	
	//Constructor
	public LoginPage(WebDriver driver) {
		super(driver);
		
	}
	//Locators
	@FindBy(name="username")
	WebElement userNameBox;
	
	@FindBy(name="password")
	WebElement passwordBox;
	
	@FindBy(xpath ="//button[@type='submit']")
	WebElement loginBtn;
	
	//Action Methods
	
	public void enterUserName(String userName) {
		userNameBox.sendKeys(userName);
	}
	
	public void enterPassword(String pass) {
		passwordBox.sendKeys(pass);
	}
	
	public void clickLogin() {
		loginBtn.click();
	}
	
}
