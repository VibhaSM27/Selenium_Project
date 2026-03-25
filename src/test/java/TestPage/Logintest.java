package TestPage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Page.Loginpage;

public class Logintest {
WebDriver driver;
Loginpage loginpg;

@BeforeMethod
void setup() {
	driver=new ChromeDriver();
	loginpg=new Loginpage(driver);
	driver.get("https://www.saucedemo.com/");
	driver.manage().window().maximize();
	
}
@Test
void validLogin() {
	loginpg.enterUserName("standard_user");
	loginpg.enterPwd("secret_sauce");
	loginpg.clicklogin();
	
	
}
@AfterMethod
void teardown() {
	if(driver!=null) {
		driver.quit();
	}
}
}