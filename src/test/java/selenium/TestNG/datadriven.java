package selenium.TestNG;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class datadriven {

    @DataProvider(name = "credentials")
    Object[][] data() throws IOException {

        FileInputStream fs = new FileInputStream("C:/Users/Vibha/Downloads/data.xlsx");
        XSSFWorkbook book = new XSSFWorkbook(fs);
        XSSFSheet sheet = book.getSheetAt(0);

        int totalrows = sheet.getPhysicalNumberOfRows();
        int totalcolumns = sheet.getRow(0).getPhysicalNumberOfCells();

        Object[][] obj = new Object[totalrows - 1][totalcolumns];

        // storing values inside 2D array
        for (int i = 1; i < totalrows; i++) {
            XSSFRow row = sheet.getRow(i);

            for (int j = 0; j < totalcolumns; j++) {
                obj[i - 1][j] = row.getCell(j).toString();
            }
        }

        // printing values from 2D array
        System.out.println("**** iterating from 2d array ****");
        for (int i = 0; i < obj.length; i++) {
            for (int j = 0; j < obj[i].length; j++) {
                System.out.print(obj[i][j] + " ");
            }
            System.out.println();
        }

        

        return obj;
    }

    @Test(dataProvider = "credentials")
    void login(String username, String password) {

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
        driver.manage().window().maximize();

        driver.findElement(By.id("user-name")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.id("login-button")).click();

        driver.quit();
    }
}