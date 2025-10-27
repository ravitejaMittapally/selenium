package selenium_01;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Amazonn {
@Test
public void functionn() {
	WebDriver driver=new ChromeDriver();
	driver.get("https://www.amazon.in");
	driver.manage().window().maximize();
	WebElement search=driver.findElement(By.id("twotabsearchtextbox"));
	search.sendKeys("mobile smartphones under 30000");
	WebElement sclick=driver.findElement(By.id("nav-search-submit-button"));
	sclick.click();
	WebElement validate=driver.findElement(By.xpath("//h2[@class='a-size-base a-spacing-small a-spacing-top-small a-text-normal']"));
	String vtext=validate.getText();
	String regexv="\\d+[-–]\\d+ of (over )?\\d+(,\\d+)* results for \\\"mobile smartphones under 30000\\\"";
	if(vtext.matches(regexv)) {
		System.out.println("Text matched");
		
	}
	else System.out.println("Text mismatched");
	
WebElement dropdow= driver.findElement(By.id("a-autoid-0-announce"));
dropdow.click();
WebElement e2=driver.findElement(By.cssSelector(".a-nostyle.a-list-link"));
List<WebElement> dElements=e2.findElements(By.tagName("li"));
System.out.println("The size of list elements is "+dElements.size());
WebElement toclick=e2.findElement(By.id("s-result-sort-select_4"));
toclick.click();
driver.quit();

}
}

