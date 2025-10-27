//package selenium_01;
//import org.openqa.selenium.By;
//import org.testng.Assert;
//import org.testng.annotations.Test;
//
//
// 
//public class Login2 extends Baseclass {
//  @Test
//  public void loginPage() {
// 
//		driver.findElement(By.xpath("//input[@id='username']")).sendKeys("Admin");
//		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("admin123");
//		driver.findElement(By.xpath("//button[text()='Submit']")).click();
//		String targetResult=driver.findElement(By.tagName("h2")).getText();
//		Assert.assertNotEquals(targetResult, "Welcome Back, Admin!");
// 
//  }
//  
//}
