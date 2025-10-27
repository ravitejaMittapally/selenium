package selenium_01;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.testng.annotations.Test;

public class FluentWtEx {
@Test
public void fluent() {
	WebDriver driver=new ChromeDriver();
	driver.get("https://www.amazon.in");
	FluentWait<WebDriver> wait=new FluentWait<>(driver)
	  .withTimeout(Duration.ofSeconds(10))
	.pollingEvery(Duration.ofSeconds(1))
	.ignoring(NoSuchElementException.class);
WebElement element=driver.findElement(By.xpath("//a[@id='icp-touch-link-country']"));
	JavascriptExecutor js= (JavascriptExecutor) driver;
	js.executeScript("arguments[0].click()",element);
	
	
	
}
}