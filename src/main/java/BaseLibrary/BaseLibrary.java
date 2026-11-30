package BaseLibrary;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseLibrary {
	
	public static WebDriver driver=null;
	
	public void launchUrl() {
		driver = new ChromeDriver();
		driver.get("https://bhombahadur-hub.github.io/login-application/");
		driver.manage().window().maximize();
	}

}
