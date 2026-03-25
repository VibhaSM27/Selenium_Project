package selenium.basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locating_xpath {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver =new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.saucedemo.com");
	Thread.sleep(2000);
	
	// Locating elements With  multiple attributes and index
//	driver.findElement(By.xpath("//input[@id='user-name']")).sendKeys("standard_user");
//	driver.findElement(By.xpath("//input[@id='user-name'][1]")).sendKeys("standard_user");//using index
//	driver.findElement(By.xpath("//input[@class='input_error form_input' and @id='password']")).sendKeys("secret_sauce");
//	driver.findElement(By.xpath("//input[@data-test='login-button']")).click();
//	Thread.sleep(2000);
	
	//Using contains function
//	driver.findElement(By.xpath("(//input[contains(@class,'input_error')])[1]")).sendKeys("standard_user");
//	driver.findElement(By.xpath("(//input[contains(@class,'input_error')])[2]")).sendKeys("secret_sauce");
//	driver.findElement(By.xpath("//input[@data-test='login-button']")).click();
	
	try {
	    driver.findElement(By.xpath("(//input[contains(@class,'input_error')])[1]")).sendKeys("standard_user");

	    driver.findElement(By.xpath("(//input[contains(@class,'input_error')])[2]")).sendKeys("secret_sauce");

	    driver.findElement(By.xpath("//input[@data-test='login-button']")).click();

	    System.out.println("Logged in successfully");

	} catch (Exception e) {
	    System.out.println("Error occurred while performing login actions");
	    e.printStackTrace(); 
	}

	driver.quit();
	
}
}
