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

public class Groups {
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

	@Parameters("Browser")
	@BeforeMethod(alwaysRun = true)
	void launch(String browser) {
		if(browser.equalsIgnoreCase("Chrome")) {
			ChromeOptions options= new ChromeOptions();
			options.addArguments("--guest");
			driver=new ChromeDriver(options);
			
		}else if (browser.equals("Edge")) {
			driver=new EdgeDriver();
			
		}else {
			driver=new FirefoxDriver();
		}
		driver.manage().window().maximize();
		driver.get("https://www.saucedemo.com/");
	}
	@Test(groups="Positive")
	void valid_login() {
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
	    driver.findElement(By.id("password")).sendKeys("secret_sauce");
	    driver.findElement(By.id("login-button")).click();
	    String result="Success";
	    Assert.assertEquals(validate(), result);
	}
	    
	    @Test(groups="Negative")
	 
		void locked_out_user() {
			driver.findElement(By.id("user-name")).sendKeys("locked_out_user");
		    driver.findElement(By.id("password")).sendKeys("secret_sauce");
		    driver.findElement(By.id("login-button")).click();
		    String result="Failed";
		    Assert.assertEquals(validate(), result);
	    }
	    @Test(groups="Positive")

		void error_user() {
			driver.findElement(By.id("user-name")).sendKeys("error_user");
		    driver.findElement(By.id("password")).sendKeys("secret_sauce");
		    driver.findElement(By.id("login-button")).click();
		    String result="Success";
		    Assert.assertEquals(validate(), result);
		}
	    
	 
	
	@AfterMethod(alwaysRun = true)
	void teardown() {
		driver.quit();
	}
}
