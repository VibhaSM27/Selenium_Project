package selenium.basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CSS_SELECTORS {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver =new ChromeDriver();
	driver.manage().window().maximize();
	
	driver.get("https://parabank.parasoft.com/parabank/index.htm;jsessionid=2DCC9722FECC044868790F0385DB2FCE");
	Thread.sleep(2000);
	
	driver.findElement(By.cssSelector("input[type='text']")).sendKeys("Vibha");
	driver.findElement(By.cssSelector("input[type='password']")).sendKeys("password");
//	driver.findElement(By.cssSelector("input[name='password']")).sendKeys("password");
	driver.findElement(By.cssSelector("input[class='button']")).click();
	
	Thread.sleep(2000);
	
//	driver.findElement(By.linkText("Forgot login info?")).click();
//	driver.findElement(By.partialLinkText("Forgot")).click();
//	
//	driver.findElement(By.linkText("Register")).click();
//	Thread.sleep(2000);
	driver.quit();
}
}
