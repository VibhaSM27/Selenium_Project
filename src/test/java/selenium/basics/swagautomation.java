package selenium.basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class swagautomation {
	public static void main(String[] args) throws InterruptedException {
		
		ChromeOptions options=new ChromeOptions();
		options.addArguments("--guest");
		
		WebDriver browser = new ChromeDriver();
		browser.manage().window().maximize();
		browser.get("https://www.saucedemo.com/");
		
		String[] userList = null;
		String[] passwordList = null;
		
		// user1
		userList = browser.findElement(By.id("login_credentials")).getText().split("\n");
		System.out.println(userList.length);
		
		String password1 = browser.findElement(By.xpath("//div[@class='login_password']")).getText();
		passwordList = password1.split("\n");
		
		Thread.sleep(2000);
		browser.findElement(By.id("user-name")).sendKeys(userList[1]);
		browser.findElement(By.id("password")).sendKeys(passwordList[1]);
		
		Thread.sleep(3000);
		browser.findElement(By.id("login-button")).click();
		
		String Text1 = browser.findElement(By.xpath("//div[.='Sauce Labs Backpack']")).getText();
		
		if (Text1.equals("Sauce Labs Backpack")) {
			System.out.println("Test pass");
		} else {
			System.out.println("Test failed");
		}
		
		Thread.sleep(5000);
		browser.navigate().back();
		System.out.println("user-1\n");

		
		// USER 2
		userList = browser.findElement(By.id("login_credentials")).getText().split("\n");
		System.out.println(userList.length);
		
		String password2 = browser.findElement(By.xpath("//div[@class='login_password']")).getText();
		passwordList = password2.split("\n");
		
		Thread.sleep(2000);
		browser.findElement(By.id("user-name")).sendKeys(userList[2]);
		browser.findElement(By.id("password")).sendKeys(passwordList[1]);
		
		Thread.sleep(3000);
		browser.findElement(By.id("login-button")).click();
		
		String Text2 = browser.findElement(By.xpath("//h3[.='Epic sadface: Sorry, this user has been locked out.']")).getText();
		
		if (Text2.equals("Epic sadface: Sorry, this user has been locked out.")) {
			System.out.println("Test pass");
		} else {
			System.out.println("Test failed");
		}
		
		Thread.sleep(5000);
		browser.navigate().back();
		Thread.sleep(2000);
		browser.navigate().forward();
		System.out.println("user-2\n");

		
		//USER 3 
		userList = browser.findElement(By.id("login_credentials")).getText().split("\n");
		System.out.println(userList.length);
		
		String password3 = browser.findElement(By.xpath("//div[@class='login_password']")).getText();
		passwordList = password3.split("\n");
		
		Thread.sleep(2000);
		browser.findElement(By.id("user-name")).sendKeys(userList[3]);
		browser.findElement(By.id("password")).sendKeys(passwordList[1]);
		
		Thread.sleep(3000);
		browser.findElement(By.id("login-button")).click();
		
		String Text3 = browser.findElement(By.xpath("//div[.='Sauce Labs Backpack']")).getText();
		
		if (Text3.equals("Sauce Labs Backpack")) {
			System.out.println("Test pass");
		} else {
			System.out.println("Test failed");
		}
		
		Thread.sleep(5000);
		browser.navigate().back();
		System.out.println("user-3\n");

		
		// USER 4
		userList = browser.findElement(By.id("login_credentials")).getText().split("\n");
		System.out.println(userList.length);
		
		String password4 = browser.findElement(By.xpath("//div[@class='login_password']")).getText();
		passwordList = password4.split("\n");
		
		Thread.sleep(2000);
		browser.findElement(By.id("user-name")).sendKeys(userList[4]);
		browser.findElement(By.id("password")).sendKeys(passwordList[1]);
		
		Thread.sleep(3000);
		browser.findElement(By.id("login-button")).click();
		
		String Text4 = browser.findElement(By.xpath("//div[.='Sauce Labs Backpack']")).getText();
		
		if (Text4.equals("Sauce Labs Backpack")) {
			System.out.println("Test pass");
		} else {
			System.out.println("Test failed");
		}
		
		Thread.sleep(5000);
		browser.navigate().back();
		System.out.println("user-4\n");

		
		//USER 5 
		userList = browser.findElement(By.id("login_credentials")).getText().split("\n");
		System.out.println(userList.length);
		
		String password5 = browser.findElement(By.xpath("//div[@class='login_password']")).getText();
		passwordList = password5.split("\n");
		
		Thread.sleep(2000);
		browser.findElement(By.id("user-name")).sendKeys(userList[5]);
		browser.findElement(By.id("password")).sendKeys(passwordList[1]);
		
		Thread.sleep(3000);
		browser.findElement(By.id("login-button")).click();
		
		String Text5 = browser.findElement(By.xpath("//div[.='Sauce Labs Backpack']")).getText();
		
		if (Text5.equals("Sauce Labs Backpack")) {
			System.out.println("Test pass");
		} else {
			System.out.println("Test failed");
		}
		
		Thread.sleep(5000);
		browser.navigate().back();
		System.out.println("user-5\n");

		
		//USER 6
		userList = browser.findElement(By.id("login_credentials")).getText().split("\n");
		System.out.println(userList.length);
		
		String password6 = browser.findElement(By.xpath("//div[@class='login_password']")).getText();
		passwordList = password6.split("\n");
		
		Thread.sleep(2000);
		browser.findElement(By.id("user-name")).sendKeys(userList[6]);
		browser.findElement(By.id("password")).sendKeys(passwordList[1]);
		
		Thread.sleep(3000);
		browser.findElement(By.id("login-button")).click();
		
		String Text6 = browser.findElement(By.xpath("//div[.='Sauce Labs Backpack']")).getText();
		
		if (Text6.equals("Sauce Labs Backpack")) {
			System.out.println("Test pass");
		} else {
			System.out.println("Test failed");
		}
		
		Thread.sleep(5000);
		browser.navigate().back();
		System.out.println("user-6\n");
	}
}