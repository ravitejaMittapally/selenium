package selenium_01;

import java.net.MalformedURLException;
import java.net.URL;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class NavigatorEx {
@Test
public void function() throws MalformedURLException {
	WebDriver Driver=new EdgeDriver();
	URL myurl=new URL("https://www.flipkart.com/?affid=affveve&affExtParam1=60827&affExtParam2=46b9e8ef11620e641da3d15570aa4b35");
	Driver.navigate().to(myurl);
	Driver.navigate().to("https://www.amazon.in/ref=nav_logo");
	Driver.navigate().forward();
	System.out.println(Driver.getCurrentUrl());
	Driver.navigate().back();
	System.out.println(Driver.getCurrentUrl());
	}
}
