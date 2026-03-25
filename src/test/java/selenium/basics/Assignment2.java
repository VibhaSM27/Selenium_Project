package selenium.basics;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Assignment2 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
//		driver.get("https://www.amazon.in/");
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();	
		
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("scrollBy(0,300)");
		Thread.sleep(3000);
		js.executeScript("scrollBy(0,-300)");
		Thread.sleep(3000);
		js.executeScript("scrollBy(400,0)");
		Thread.sleep(3000);
		js.executeScript("scrollBy(-400,0)");
		Thread.sleep(5000);
		
		//DROPDOWN
		
		driver.get("file:///C:/Users/Vibha/Downloads/DropDown.html");
		WebElement dropdown=driver.findElement(By.id("SeleniumClass"));
		Select s =new Select(dropdown);
		
		List<WebElement> options = s.getOptions();
		String value = options.get(1).getText();
		s.selectByVisibleText(value);
		System.out.println( value);
		Thread.sleep(3000);
		
		driver.quit();
	}
	
}
