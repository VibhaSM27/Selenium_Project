package selenium.basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Frames {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/Vibha/Downloads/Frames.html");
//		WebElement parentframe=driver.findElement(By.id("frame1"));
//		driver.switchTo().frame("frame1");
//		driver.switchTo().frame(0);
//		driver.switchTo().frame(parentframe);
//		driver.switchTo().frame(0);
//		Thread.sleep(2000);
//		driver.findElement(By.xpath("//button[.='Click Me(Frame 1)']")).click();
//		//click on the button inside the child frame
//		driver.findElement(By.xpath("//button[.=Click Me(Nested Frame 1)']")).click();
//		Thread.sleep(2000);
//		//accept the pop up of child frame
//		driver.switchTo().alert().accept();
//		//switch to parent frame again from child frame
//		driver.switchTo().parentFrame();
//		driver.switchTo().defaultContent();
//		//click on the button inside the parent frame
//		driver.findElement(By.xpath("//button[.='Click Me(Frame 1)']")).click();

		

//		
		
		
		driver.switchTo().frame("frame1");
		driver.switchTo().frame(0);

		driver.findElement(By.xpath("//button[.='Click Me (Nested Frame 1)']")).click();
		driver.switchTo().alert().accept();

		driver.switchTo().parentFrame();

		driver.findElement(By.xpath("//button[.='Click Me (Frame 1)']")).click();

		// 🔹 NOW go back to Main Page
		driver.switchTo().defaultContent();

		// Now you can access main page elements
//		driver.findElement(By.xpath("//h1[.='Main Page']"));
		
//		driver.switchTo().frame("frame1");  // switch to parent frame
//
//		driver.switchTo().frame(0);         // switch to nested frame
//
//		driver.findElement(By.xpath("//button[.='Click Me (Nested Frame 1)']")).click();
//		driver.switchTo().alert().accept();
//
//		driver.switchTo().parentFrame();    // back to frame1
//		
//
//		driver.findElement(By.xpath("//button[.='Click Me (Frame 1)']")).click();
		
	}

}


