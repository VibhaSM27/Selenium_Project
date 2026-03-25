package selenium.basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_textfxn {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver =new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.amazon.in/ref=cs_404_link");
	//textfunction
//	WebElement wb=driver.findElement(By.xpath("//h1[contains(text(),'Your Account')]"));
//	System.out.println(wb.getText());
	
//	text function using . class name as css selector
//	WebElement we = driver.findElement(By.xpath("//h1[contains(.,'Your Account')]"));
//	System.out.println(we.getText());
	
	//WILD CARD *
	driver.findElement(By.xpath("//*[@type='text']")).sendKeys("Mobiles");
	driver.findElement(By.xpath("//*[@id='nav-search-submit-button']")).click();
	Thread.sleep(2000);
	//driver.findElement(By.xpath("//input[starts-with(@placeholder,'Search Amazon.in')]")).sendKeys("Mobiles");
	Thread.sleep(2000);
	driver.close();
}
}
