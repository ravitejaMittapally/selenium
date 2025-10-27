package selenium_01;


import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpathh {
	@Test
public void  submitButton() {
		WebDriver driver=new ChromeDriver();
		driver.get("https://training-support.net/webelements/login-form");
		WebElement input=driver.findElement(By.xpath("//button[@text='Submit']"));
	}
}
