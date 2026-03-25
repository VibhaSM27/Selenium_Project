package selenium.TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class getextassign {
    WebDriver driver;

    @BeforeMethod
    void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
    }

    @Test
    void verify() {
        String text = driver.findElement(By.className("login_logo")).getText();
        System.out.println("Actual Text: " + text);

        boolean flag;

        if (text.equals("Swag Labs")) {
            flag = true;
            System.out.println("result: " + flag);
        } else {
            flag = false;
            System.out.println("result: " + flag);
        }
    }

    @AfterMethod
    void teardown() {
        driver.quit();
    }
}