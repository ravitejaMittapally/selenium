package selenium_01;



import java.time.Duration;
 
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
 
public class DynamicExample {
	@Test
	public void DynamicTest() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://training-support.net/webelements/dynamic-content");
		WebElement button = driver.findElement(By.xpath("//button[@id = 'genButton']"));
		button.click();
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.textToBePresentInElementLocated(By.xpath("//h2[@id= 'word']"), "supply"));
		
		WebElement message = driver.findElement(By.xpath("//h2[@id= 'word']"));
		System.out.println(message.getText());
	}
}
