package selenium.basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XPath {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver =new ChromeDriver();
	driver.manage().window().maximize();
//	driver.get("https://www.saucedemo.com");
	driver.get("https://www.youtube.com/");
	Thread.sleep(2000);
	
	//RELATIVE PATH
//	driver.findElement(By.xpath("//input[@id='user-name']")).sendKeys("standard_user");
//	driver.findElement(By.xpath("//input[@data-test='password']")).sendKeys("secret_sauce");
//	driver.findElement(By.xpath("//input[@name='login-button']")).click();
	
	
	//Play YT
//	driver.findElement(By.xpath("//input[@aria-controls='i0']")).sendKeys("selenium");
//	driver.findElement(By.xpath("//button[@aria-label='Search\']")).click();
//	"blob:https://www.youtube.com/7e184e2b-e569-4429-aa16-3060ac7b0dfa"
//	driver.findElement(By.xpath("//video[@src='blob:https://www.youtube.com/7e184e2b-e569-4429-aa16-3060ac7b0dfa']")).submit();
//	WebElement wb =driver.findElement(By.xpath("//button[@aria-label='Search']"));
//	
//	wb.sendKeys("blob:https://www.youtube.com/7e184e2b-e569-4429-aa16-3060ac7b0dfa");
	
//	driver.findElement(By.name("search_query")).sendKeys("http://youtube.com/watch?v=4PjhYXEw65w");
//	driver.findElement(By.xpath("//button[@aria-label='Search']")).click();
//	Thread.sleep(3000);
	
	driver.quit();
}
}
