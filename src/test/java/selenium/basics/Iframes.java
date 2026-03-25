package selenium.basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Iframes {
		public static void main(String[] args) throws InterruptedException {
			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("file:///C:/Users/Vibha/Downloads/Frames.html");	
			driver.switchTo().frame(0);		
//			driver.findElement(By.xpath("//button[.='Click Me (Frame 1)']")).click();
			driver.switchTo().frame(0);		
			driver.findElement(By .xpath("//button[.='Click Me (Nested Frame 1)']")).click();
			// accept the pop up from the child frame
			Thread.sleep(3000);
			driver.switchTo().alert().accept();
			// going from child to parent frame
			driver.switchTo().parentFrame();
	     	driver.switchTo().defaultContent();
	    
	     	driver.findElement(By.xpath("//button[.='Click Me (Frame 1)']")).click();
			Thread.sleep(3000);
			driver.switchTo().alert().accept();
//	        // parent to main page
//			driver.switchTo().defaultContent();
			
			driver.quit();
		
		}

	}