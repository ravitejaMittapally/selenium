package selenium_01;


import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
 
public class ShadowRootJs {
	@Test
	public void shadow() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://shop.polymer-project.org/");
		int temp=0;
		if(temp==0) {
		//using get shadow root
		WebElement parentElement = driver.findElement(By.tagName("shop-app"));
		SearchContext context = parentElement.getShadowRoot();
		WebElement ironElement=  context.findElement(By.cssSelector("iron-pages > shop-home"));
		SearchContext nestedContext = ironElement.getShadowRoot();
		WebElement targetElement = nestedContext.findElement(By.cssSelector("div:nth-of-type(1) > shop-button > a"));
		targetElement.click();
		
		}
		else {
		//using Js
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement targetElement = (WebElement) js.executeScript("return document.querySelector('shop-app')"
				+ ".shadowRoot.querySelector('iron-pages').querySelector('shop-home')"
				+ ".shadowRoot.querySelector('div:nth-of-type(1) > shop-button > a')");
		targetElement.click();
		}
 
	}
}
 
