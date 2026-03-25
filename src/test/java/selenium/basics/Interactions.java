package selenium.basics;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Interactions {
public static void main(String[] args) throws InterruptedException, AWTException {

	WebDriver driver =new ChromeDriver();
	driver.manage().window().maximize();
//	driver.get("https://demoqa.com/tool-tips");
	
	//TOOL TIP
//	WebElement button=driver.findElement(By.id("toolTipButton"));
//	Actions act=new Actions(driver);
//	Thread.sleep(2000);
//	act.moveToElement(button);
//	act.perform();
//	Thread.sleep(2000);
//	driver.quit();
	
	//DRAG AND DROP
//	driver.get("https://demoqa.com/droppable");
//	WebElement src=driver.findElement(By.id("draggable"));
//	WebElement dest=driver.findElement(By.id("droppable"));
//	Actions act=new Actions(driver);
//	Thread.sleep(2000);
//	act.dragAndDrop(src, dest);
//	act.perform();
	
//	driver.get("https://demoqa.com/buttons");
//	WebElement doubleclickbtn=driver.findElement(By.id("doubleClickBtn"));
//	WebElement rightclickbtn=driver.findElement(By.id("rightClickBtn"));
//	Actions act=new Actions(driver);
//	Thread.sleep(2000);
//	act.doubleClick(doubleclickbtn);
//	act.contextClick(rightclickbtn);
//	act.perform();
	
	//robot class for scroll
	
//	Thread.sleep(4000);
//	
//	 Robot r=new Robot();
//	 r.keyPress(KeyEvent.VK_DOWN);
//	 r.keyRelease(KeyEvent.VK_DOWN);
	 
	 driver.get("https://www.saucedemo.com/");
	 driver.findElement(By.tagName("input")).sendKeys("sta=ndard_user");
	 driver.findElement(By.name("password")).sendKeys("secret_sauce");
	 Thread.sleep(2000);
	 Robot r=new Robot();
	 r.keyPress(KeyEvent.VK_ENTER);
	 r.keyRelease(KeyEvent.VK_ENTER);
	 
//	driver.quit();
	
	
	
	
	
}
}
