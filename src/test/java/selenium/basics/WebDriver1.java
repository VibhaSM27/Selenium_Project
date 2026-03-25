package selenium.basics;
// WEB DRIVER METHODS 

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class WebDriver1 {
public static void main(String[] args) throws InterruptedException {
	
//     ChromeDriver c = new ChromeDriver();
    // FirefoxDriver f = new FirefoxDriver();
     // EdgeDriver ie = new EdgeDriver();

    // Same class reference variable should not be used
    // Browser class object should be assigned to WebDriver interface reference variable

    WebDriver driver = new ChromeDriver();

    // WAS to close the current tab of browser
    Thread.sleep(3000);
    // driver.close();

    // WAS to quit/close the entire browser
    // driver.quit();

    // WAS to navigate to web-site
    driver.get("https://www.facebook.com");

    // WAS to maximize the window
//    driver.manage().window().maximize();

//    driver.navigate().forward();
//    Thread.sleep(3000);   
//    driver.navigate().back();
//    Thread.sleep(3000);
    
    System.out.println("the page title is" + driver.getTitle());
    System.out.println("the url is " +driver.getCurrentUrl());
    System.out.println("the page title is" +driver.getPageSource());
    
    Thread.sleep(3000);
    
    driver.quit();
}
}
	
	

