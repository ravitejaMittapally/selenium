package selenium_01;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;

public class Baseclass {
	WebDriver driver;
	@BeforeClass
	public void function() {
driver =new ChromeDriver();
driver.get("https://training-support.net/webelements/login-form");
}
	@AfterClass
	public void closing() {
		driver.close();
	}
}

