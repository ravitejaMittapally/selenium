package selenium_01;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MoveExample {

	
	@Test
	public void dragAndDrop() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://training-support.net/webelements/drag-drop");
		WebElement ball = driver.findElement(By.id("ball"));
		WebElement targetOne = driver.findElement(By.id("dropzone1"));
		int widthOfTargetOne = targetOne.getLocation().getX();
		int heightOfTargetOne = targetOne.getLocation().getY();
		int ballWidth = ball.getLocation().getX();
		
		int ballHeight = ball.getLocation().getY();
		
		int widthOffSetX = widthOfTargetOne - ballWidth;
		int heightOffSetY = heightOfTargetOne - ballHeight;
		
		Actions actions = new Actions(driver);
	
		WebElement target2=driver.findElement(By.id("dropzone2"));
		
		
		int h2=target2.getLocation().getY();
		int w2=target2.getLocation().getX();
		int wl=w2-widthOfTargetOne;
		int hl=h2-heightOfTargetOne;
		actions.clickAndHold(ball).moveByOffset(widthOffSetX, heightOffSetY).moveByOffset(wl, hl).release().perform();
		
		}
}
