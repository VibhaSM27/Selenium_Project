package selenium.basics;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown_select {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();	
		
		driver.get("file:///C:/Users/Vibha/Downloads/DropDown.html");
		WebElement dropdown=driver.findElement(By.id("SeleniumClass"));
		Select s =new Select(dropdown);
		Thread.sleep(3000);
//		s.selectByIndex(3);
//		s.selectByVisibleText("Darshan");
//		s.selectByValue("Usha");
		Thread.sleep(4000);
		s.deselectAll();
	
//		List<WebElement> options=s.getOptions();
//		for(WebElement alloptions: options) {
//			System.out.println(alloptions.getText());
//			
//		}
	
		driver.quit();
		
	}
	
}

