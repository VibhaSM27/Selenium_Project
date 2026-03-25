package selenium.TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class annotationassign {
	WebDriver driver;

    @BeforeMethod
    void naviagte() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
        System.out.println("Browser Launched");
    }
   
    @Test
    void loginStandardUser() {
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
        System.out.println("Logged in with standard_user");
    }
    @Test
    void locked_out_user() {
        driver.findElement(By.id("user-name")).sendKeys("locked_out_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
        System.out.println("Logged in with locked_out_user");
    }
    
    @Test
    void problem_user() {
        driver.findElement(By.id("user-name")).sendKeys("problem_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
        System.out.println("Logged in with problem_user");
    }
    
    @Test
  void performance_glitch_user(){
      driver.findElement(By.id("user-name")).sendKeys("performance_glitch_user");
      driver.findElement(By.id("password")).sendKeys("secret_sauce");
      driver.findElement(By.id("login-button")).click();
      System.out.println("Logged in with performance_glitch_user");
  }
    
    @Test
  void error_user(){
      driver.findElement(By.id("user-name")).sendKeys("error_user");
      driver.findElement(By.id("password")).sendKeys("secret_sauce");
      driver.findElement(By.id("login-button")).click();
      System.out.println("Logged in with error_user");
  
}
    
    @Test
    void visual_user(){
        driver.findElement(By.id("user-name")).sendKeys("visual_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
        System.out.println("Logged in with visual_user");
    
  }
    @AfterMethod
    void quit() {
        driver.quit();
        System.out.println("Browser Closed");
    }
    
}
