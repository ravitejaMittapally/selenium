package selenium_01;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.testng.annotations.Test;

public class Goo {
@Test
public void tessttt() throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.get("https://www.goibibo.com/flights/?utm_source=bing&utm_medium=cpc&utm_campaign=DF-Brand-EM&utm_adgroup=Goibibo-Flight&utm_term=!SEM!DF!B!Brand!RSA&cmp=SEM|D|DF|B|Bing-CPC-Brand|DF-Brand-EM|Goibibo-Flight|RSA&msclkid=b4f14c63d2bf14f9332a248b184f4649");
	WebElement iframe =driver.findElement(By.id("webpush-onsite"));
	driver.switchTo().frame(iframe);
	Thread.sleep(3);
	WebElement deny=driver.findElement(By.id("deny"));
	deny.click();
	
}
}
