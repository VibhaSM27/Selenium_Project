package selenium.basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebLocator {
public static void main(String[] args) throws InterruptedException {
	
	WebDriver driver =new ChromeDriver();
	driver.manage().window().maximize();
//	driver.get("https://www.facebook.com/");
//	Thread.sleep(2000);
//	driver.findElement(By.linkText("Forgotten password?")).click();
//	driver.findElement(By.partialLinkText("Forgot")).click();
	
	
	//CSS SELECTORS
	driver.get("https://www.saucedemo.com/");
	Thread.sleep(2000);
//	driver.findElement(By.cssSelector("input[type='text']")).sendKeys("Vibha");
	driver.findElement(By.cssSelector(".input_error")).sendKeys("standard_user");
	driver.findElement(By.cssSelector("#password")).sendKeys("secret_sauce");
//	
	driver.findElement(By.id("login-button")).click();
	
	
	
	

}
}
