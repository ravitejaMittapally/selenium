package selenium_01;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CopyAndPaste {
@Test
public void CopyAnd() {
	WebDriver driver=new ChromeDriver();
	driver.get("https://training-support.net/webelements/dynamic-attributes");
	WebElement input=driver.findElement(By.xpath("//input[@placeholder='Full name']"));
	input.sendKeys("Raviteja");
	input.sendKeys(Keys.CONTROL,"a");
	input.sendKeys(Keys.CONTROL,"c");
	WebElement addDetails=driver.findElement(By.xpath("//textarea[@class='focus:ring-0 svelte-7bqce9']"));
	addDetails.sendKeys(Keys.CONTROL,"v");
}
}
