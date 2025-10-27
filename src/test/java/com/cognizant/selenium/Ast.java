package com.cognizant.selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Ast {
	WebDriver driver;
	
	@BeforeClass
	public void LoginMethod() {
		
	driver=new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	
}
	@Test
	public void signIn() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement e1=driver.findElement(By.name("username"));
		
		e1.sendKeys("user1");
		WebElement e2=driver.findElement(By.name("password"));
		e2.sendKeys("password1");;
		Assert.assertEquals(driver.getTitle(),"OrangeHRM");
	}
	
	@Test(dependsOnMethods= {"signIn"})
	public void clickFun()
	{
		WebElement e3=driver.findElement(By.xpath("//button"));
		e3.click();
	}
	
	@AfterClass
	public void afterclassEx() {
		driver.close();
	}

}
