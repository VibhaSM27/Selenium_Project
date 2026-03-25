package selenium.basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElements {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver =new ChromeDriver();
	driver.manage().window().maximize();
	

	//TagName
	driver.get("https://www.saucedemo.com");
	Thread.sleep(1000);
	driver.findElement(By.tagName("input")).sendKeys("standard_user");
//	driver.findElement(By.tagName("input")).sendKeys("locked_out_user");
//	driver.findElement(By.tagName("input")).sendKeys("problem_user");
//	driver.findElement(By.tagName("input")).sendKeys("performance_glitch_user");
//	driver.findElement(By.tagName("input")).sendKeys("error_user");
//	driver.findElement(By.tagName("input")).sendKeys("visual_user");
//	driver.findElement(By.tagName("input")).sendKeys("Vibha");
	Thread.sleep(2000);
	
	//Name
	 WebElement password=driver.findElement(By.name("password"));
	 password.sendKeys("secret_sauce");
//	 password.sendKeys("Vibha");
	 Thread.sleep(2000);
	 
	//ID
	WebElement loginbutton=driver.findElement(By.id("login-button"));
	loginbutton.click();
	Thread.sleep(2000);
	
	driver.quit();

}
}
