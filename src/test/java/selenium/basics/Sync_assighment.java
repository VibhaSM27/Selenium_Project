package selenium.basics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Sync_assighment {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		
//		IMPLICIT WAY
//		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6));
//		driver.get("file:///C:/Users/Vibha/Downloads/waits.html");
		
//		WebElement ew =driver.findElement(By.xpath("//button[.='Add Element']"));
//		System.out.println(ew.isDisplayed());
//		System.out.println(ew.isEnabled());
//		System.out.println(ew.isSelected());
		
//		WebElement ew1= driver.findElement(By.xpath("//button[.='Add Multiple Elements']"));
//		System.out.println(ew1.isDisplayed());
//		System.out.println(ew1.isEnabled());
//		System.out.println(ew1.isSelected());
		
		
		//Explicit way
		
		driver.get("https://demoqa.com/alerts");
		driver.manage().window().maximize();
//		driver.findElement(By.id("timerAlertButton")).click();
		WebDriverWait ew = new WebDriverWait(driver, Duration.ofSeconds(6));
		ew.until(ExpectedConditions.visibilityOfElementLocated(By.id("timerAlertButton"))).click();
		ew.until(ExpectedConditions.elementToBeClickable(By.id("timerAlertButton")));
		ew.until(ExpectedConditions.alertIsPresent());
		driver.switchTo().alert().accept();
		
		
		
	}

}