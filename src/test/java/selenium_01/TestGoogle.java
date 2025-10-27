package selenium_01;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.edge.EdgeDriver;

public class TestGoogle {
	@Test
	public void openGoogle() {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.google.com");
		WebElement input=driver.findElement(By.name("q"));
		input.sendKeys("Rohit Sharma");
		input.submit();
		
	}

}
