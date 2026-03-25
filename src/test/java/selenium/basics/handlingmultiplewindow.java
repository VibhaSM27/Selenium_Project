package selenium.basics;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class handlingmultiplewindow {
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	//handle
	 driver.get("file:///C:/Users/Vibha/Downloads/BesantTutorials.html");
	 driver.findElement(By.tagName("a")).click();
	 String window=driver.getWindowHandle();
	 System.out.println(window);
	 System.out.println(driver.getTitle());
	 
	 //handles
	 
	 Set<String> tabs=driver.getWindowHandles();
	 Iterator<String> tabsaddress=tabs.iterator();
	 String parentwindow=tabsaddress.next();
	 String childwindow=tabsaddress.next();
	 driver.switchTo().window(childwindow);
	 System.out.println("after switching: " +driver.getTitle());
	 driver.switchTo().window(parentwindow);
	 System.out.println("switching back to parent: " +driver.getTitle());
	 
	 driver.quit();
	 
	 
}

}
