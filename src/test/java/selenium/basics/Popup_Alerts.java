package selenium.basics;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Popup_Alerts {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver =new ChromeDriver();
	driver.get("https://demo.automationtesting.in/Alerts.html");
	driver.manage().window().maximize();	
	
	//Simple Alert
//	driver.findElement(By.xpath("(//a[@data-toggle='tab'])[1]")).click();
//	driver.findElement(By.xpath("//button[@onclick='alertbox()']")).click();
//	Thread.sleep(2000);
//	driver.switchTo().alert().accept();
//	Thread.sleep(2000);
//	driver.quit();
	
	//Confirmation pop up
//	driver.findElement(By.xpath("(//a[@data-toggle='tab'])[2]")).click();
//	driver.findElement(By.xpath("//button[@onclick='confirmbox()']")).click();
//	Thread.sleep(2000);
//	driver.switchTo().alert().accept();
//	Thread.sleep(2000);
//	driver.quit();
	
	//pop up with textbox
//	driver.findElement(By.xpath("(//a[@data-toggle='tab'])[3]")).click();
//	driver.findElement(By.xpath("//button[@onclick='promptbox()']")).click();
//	Thread.sleep(2000);
//	driver.switchTo().alert().sendKeys("Vibha");
//	driver.switchTo().alert().accept();
	
	//SCROLLING
	JavascriptExecutor js=(JavascriptExecutor) driver;
	js.executeScript("scrollBy(0,300)");
	Thread.sleep(3000);
	js.executeScript("scrollBy(0,-300)");
	js.executeScript("scrollBy(400,0)");
	Thread.sleep(3000);
	js.executeScript("scrollBy(-400,0)");
	Thread.sleep(3000);
	
	
}
}
