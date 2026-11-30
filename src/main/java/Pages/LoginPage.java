package Pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import BaseLibrary.BaseLibrary;

public class LoginPage extends BaseLibrary{
	
	public LoginPage() {
		PageFactory.initElements(driver, this);		
	}
	
	@FindBy(xpath = "//input[@id=\"username\"]")
	private WebElement inputUsername;
	@FindBy(xpath = "//input[@id=\"password\"]")
	private WebElement inputPassword;
	@FindBy(xpath = "//button[@type=\"submit\"]")
	private WebElement submitButton;
	
	@FindBy(xpath = "//h1")
	private WebElement welcomeMessage;
	@FindBy(xpath = "//p[@id=\"login-message\"]")
	private WebElement errorMessage;
	
	
	public void enterUsername(String username) {
		inputUsername.sendKeys(username);
	}
	public void enterPassword(String password) {
		inputPassword.sendKeys(password);
	}
	
	public void clickonSubmit() {
		submitButton.click();
	}
	public String getWelcomeMessage() {
		return welcomeMessage.getText();
	}
	public String getErrorMessage() {
		return errorMessage.getText();
	}
	
	
}
