package selenium_01;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragandDrop {
@Test
public void Draganddrop() throws InterruptedException {
WebDriver driver=new ChromeDriver();
driver.get("https://training-support.net/webelements/drag-drop");
Actions actions =new Actions(driver);
WebElement src=driver.findElement(By.xpath("//img"));
WebElement dest=driver.findElement(By.id("dropzone1"));
actions.dragAndDrop(src, dest).perform();
Thread.sleep(1000);
WebElement dest2=driver.findElement(By.id("dropzone2"));
actions.dragAndDrop(src, dest2).perform();




	
}
}
