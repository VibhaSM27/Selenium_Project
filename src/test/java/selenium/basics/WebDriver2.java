package selenium.basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriver2 {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver =new ChromeDriver();
	driver.manage().window().maximize();
	
	//TAGNAME
	
//	driver.get("https://www.saucedemo.com");
//	driver.findElement(By.tagName("input")).sendKeys("Vibha");
//	Thread.sleep(2000);
	
//	 ID
//	WebElement loginbtn=driver.findElement(By.id("login-button"));
//	loginbtn.click();
	
	//NAME 
	driver.get("https://www.facebook.com");
	WebElement userName= driver.findElement(By.name("email"));
	userName.click();
	userName.sendKeys("Vibha");
	
//	CLASSNAME
	Thread.sleep(2000);
	WebElement password=driver.findElement(By.className("_9npi"));
	password.click();
	password.sendKeys("password");

}
}
