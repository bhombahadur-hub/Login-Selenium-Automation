package Test;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import BaseLibrary.BaseLibrary;
import Pages.LoginPage;

public class LoginTest extends BaseLibrary{
	
	LoginPage ob;
	
	@BeforeMethod
	public void launchURL() {
		launchUrl();
		ob = new LoginPage();
	}
	
	@AfterMethod
	public void closeBrowser() {
		driver.quit();
	}
	
	@Test(priority=1)
	public void validUsernamePassword() {
		ob.enterUsername("username_bomby");
		ob.enterPassword("password_bomby");
		ob.clickonSubmit();
		String message = ob.getWelcomeMessage();
		Assert.assertEquals(message, "Welcome, standard_user!");
		System.out.println("Test complete");
	}
	@Test(priority=2)
	public void invalidUsername() {
		ob.enterUsername("invalid_username");
		ob.enterPassword("password_bomby");
		ob.clickonSubmit();
		String message = ob.getErrorMessage();
		Assert.assertEquals(message, "Invalid Credentials. Try again.");
		System.out.println("Test complete");
	}
	@Test(priority=3)
	public void invalidPassword() {
		ob.enterUsername("username_bomby");
		ob.enterPassword("invalid_password");
		ob.clickonSubmit();
		String message = ob.getErrorMessage();
		Assert.assertEquals(message, "Invalid Credentials. Try again.");
		System.out.println("Test complete");
	}
	
	
}
