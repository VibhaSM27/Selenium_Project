package selenium.TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Dependsonmethod {
	WebDriver driver;
	String testresult;
	//assert
	String  validate() {
		try {
			driver.findElement(By.xpath("//div[.='Sauce Labs Backpack']"));
			testresult="Success";
		}catch(Exception e) {
			testresult="Failed";
		}
		return testresult;
	}

	
	@BeforeMethod()
	void launch() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.saucedemo.com/");
	}
	@Test
	void valid_login() {
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
	    driver.findElement(By.id("password")).sendKeys("secret_sauce");
	    driver.findElement(By.id("login-button")).click();
	    String result="Success";
	    Assert.assertEquals(validate(), result);
	}
	    
	    @Test(dependsOnMethods = "error_user")
	 
		void locked_out_user() {
			driver.findElement(By.id("user-name")).sendKeys("locked_out_user");
		    driver.findElement(By.id("password")).sendKeys("secret_sauce");
		    driver.findElement(By.id("login-button")).click();
		    String result="Failed";
		    Assert.assertEquals(validate(), result);
	    }
	    @Test(dependsOnMethods = "valid_login")

		void error_user() {
			driver.findElement(By.id("user-name")).sendKeys("error_user");
		    driver.findElement(By.id("password")).sendKeys("secret_sauce");
		    driver.findElement(By.id("login-button")).click();
		    String result="Success";
		    Assert.assertEquals(validate(), result);
		}
	    
	 
	
	@AfterMethod()
	void teardown() {
		driver.quit();
	}
}
