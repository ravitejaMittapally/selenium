package selenium_01;

import java.time.Duration;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplictWaitExample {
@Test
public void function() {
	WebDriver Driver =new ChromeDriver();
	WebDriverWait wait =new WebDriverWait(Driver,Duration.ofSeconds(5));
	Driver.get("https://v1.training-support.net/selenium/ajax");
	WebElement buttonn= Driver.findElement(By.xpath("//button[@class='ui violet button']"));
	       buttonn.click();     
wait.until(ExpectedConditions.textToBePresentInElementLocated(By.tagName("h3"),"I'm late"));
WebElement ans=Driver.findElement(By.tagName("h3"));
	System.out.println("The text is "+ans.getText());
	
	
}
}
