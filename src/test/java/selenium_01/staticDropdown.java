
package selenium_01;

import java.time.Duration;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;


public class staticDropdown {
	@Test
	public void selectExample() {
		WebDriver driver=new ChromeDriver();
		driver.get("https://training-support.net/webelements/selects");
		WebElement multipleSelect=driver.findElement(By.xpath("//option[text()='Rust']/parent::select"));
		WebElement title=driver.findElement(By.xpath("//h1[text()='Selects']"));
		driver.manage().window().maximize();
		System.out.println(title.getText());
		Select select=new Select(multipleSelect);
		System.out.println(driver.getTitle());
		select.deselectByIndex(0);
		select.selectByVisibleText("JavaScript");
		select.selectByVisibleText("Node");
		select.selectByIndex(3);
		select.selectByIndex(4);
		select.selectByIndex(5);
		select.deselectByIndex(4);
		driver.manage().timeouts().implicitlyWait(Duration.ofMillis(4000));
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofMillis(1000));
		wait.until(ExpectedConditions.visibilityOf(title));
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.quit();
		
		}

}
