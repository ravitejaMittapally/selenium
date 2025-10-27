package selenium_01;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ShadowDomEx {
@Test
public void shadowDom() {
	WebDriver driver =new ChromeDriver();
	driver.get("https://shop.polymer-project.org/");
	WebElement element=driver.findElement(By.cssSelector("shop-app"));
	SearchContext context=element.getShadowRoot();
	WebElement e1=context.findElement(By.cssSelector("iron-pages > shop-home"));
	System.out.println(e1.getTagName());
	
	SearchContext context2=e1.getShadowRoot();
	WebElement e2=context2.findElement(By.cssSelector("div:nth-of-type(1)>shop-button>a"));
	e2.click();
	
	
	
}
}
