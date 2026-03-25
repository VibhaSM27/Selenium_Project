package selenium.basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment {
	
		public static void main(String[] args) throws InterruptedException {
			
			WebDriver driver =  new ChromeDriver();
			driver.manage().window().maximize();
			
			driver.get("https://parabank.parasoft.com/parabank/index.htm;jsessionid=2DCC9722FECC044868790F0385DB2FCE");
			
	    		driver.findElement(By.linkText("Register")).click();
 
			driver.findElement(By.cssSelector("#customer\\.firstName")).sendKeys("Vibha");
			driver.findElement(By.cssSelector("#customer\\.lastName")).sendKeys("SM");
			driver.findElement(By.cssSelector("#customer\\.address\\.street")).sendKeys("rajajinagar");
			driver.findElement(By.cssSelector("#customer\\.address\\.city")).sendKeys("Bangalore");
			driver.findElement(By.cssSelector("#customer\\.address\\.state")).sendKeys("Karanataka");
			driver.findElement(By.cssSelector("#customer\\.address\\.zipCode")).sendKeys("560010");
			driver.findElement(By.cssSelector("#customer\\.phoneNumber")).sendKeys("12345678");
			driver.findElement(By.cssSelector("#customer\\.ssn")).sendKeys("+91");
			driver.findElement(By.cssSelector("#customer\\.username")).sendKeys("Vibha");
			driver.findElement(By.cssSelector("#customer\\.password")).sendKeys("vibhasm");
			driver.findElement(By.cssSelector("#repeatedPassword")).sendKeys("vibha@2003");
			
			
			
			driver.findElement(By.cssSelector("input[value='Register']")).click();
			driver.quit();
}
}
