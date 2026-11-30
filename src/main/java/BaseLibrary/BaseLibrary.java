package BaseLibrary;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseLibrary {
	
	public static WebDriver driver=null;
	
	public void launchUrl() {
		driver = new ChromeDriver();
		driver.get("file:///C:/Users/HP/Desktop/QA/Project/login-application/index.html");
		driver.manage().window().maximize();
	}

}
