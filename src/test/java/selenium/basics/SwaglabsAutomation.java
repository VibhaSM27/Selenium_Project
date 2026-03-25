package selenium.basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class SwaglabsAutomation {
public static void main(String[] args) throws InterruptedException {
	 WebDriver driver = new ChromeDriver();
	 ChromeOptions options=new ChromeOptions();
	 options.addArguments("--guest");
	 driver.manage().window().maximize();
	 driver.get("https://www.saucedemo.com/");
	 
	 String[] names=null;
	 String[] pwd=null;
	 names=driver.findElement(By.id("login_credentials")).getText().split("\n");
	 System.out.println(names.length);
	 
	 String password=driver.findElement(By.xpath("//div[@class='login_password']")).getText();
	 pwd=password.split("\n");
	 driver.findElement(By.id("user-name")).sendKeys(names[1]);
	 driver.findElement(By.id("password")).sendKeys(pwd[1]);
	 Thread.sleep(3000);
	 
	 driver.findElement(By.id("login-button")).click();
	 
	 String homescrn=driver.findElement(By.xpath("//div[.='Sauce Labs Backpack']")).getText();
	 if(homescrn.equals("Sauce Labs Backpack")) {
		 System.out.println("Test Pass");
		 
	 }
	 else {
		 System.out.println("test failed");
	 }
	 
	driver.quit();
}
}
