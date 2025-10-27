//package selenium_01;
//
//import java.time.Duration;
//import java.util.Set;
//
//import org.junit.jupiter.api.Test;
//import org.openqa.selenium.By;
//import org.openqa.selenium.Keys;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//public class flipkartSwitch {
//@Test
//public void function() {
//	WebDriver driver=new ChromeDriver();
//	driver.get("https://www.flipkart.com");
//	driver.manage().window().maximize();
//	WebElement input=driver.findElement(By.xpath("//input[@class='Pke_EE']"));
//	input.sendKeys("Shirts");
//	input.sendKeys(Keys.ENTER);
//	WebDriverWait wait =new WebDriverWait(driver,Duration.ofSeconds(5));
//	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//img[@class='_53J4C-']/parent::div[@class='gqcSqV YGE0gZ']/parent::div[@class='wvIX4U']")));
//	String parent=driver.getWindowHandle();
//	Set<String> multipleHandles=driver.getWindowHandles();
//	for(String handle:multipleHandles) {
//		if(!handle.equals(parent)) {
//			driver.switchTo().window(handle);
//		}
//	}
//}
//}
