package KeyWordDriven;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;

public class KeywordAssignment {

    WebDriver driver;

    void getdata() throws IOException {

        FileInputStream fs = new FileInputStream("C:/Users/Vibha/Downloads/KeywordDrivenTest .xlsx");
        XSSFWorkbook book = new XSSFWorkbook(fs);
        XSSFSheet sheet = book.getSheetAt(0);

        int totalrows = sheet.getPhysicalNumberOfRows();

        for (int i = 1; i < totalrows; i++) {

            String keyword = sheet.getRow(i).getCell(0).getStringCellValue();

            String param1 = "";
            String param2 = "";

            if (sheet.getRow(i).getCell(1) != null) {
                param1 = sheet.getRow(i).getCell(1).getStringCellValue();
            }

            if (sheet.getRow(i).getCell(2) != null) {
                param2 = sheet.getRow(i).getCell(2).getStringCellValue();
            }

            actions(keyword, param1, param2);
        }

        book.close();
    }

    void actions(String keyword, String param1, String param2) {

        switch (keyword) {

        case "OpenBrowser":

            if (param1.equalsIgnoreCase("chrome")) {
                driver = new ChromeDriver();
            } else {
                driver = new EdgeDriver();
            }

            driver.manage().window().maximize();
            ChromeOptions options= new ChromeOptions();
			options.addArguments("--guest");
			driver=new ChromeDriver(options);
            break;

        case "NavigateToUrl":

            driver.get(param1);
            break;

        case "EnterUName":

            driver.findElement(By.xpath(param1)).sendKeys(param2);
            break;

        case "EnterPwd":

            driver.findElement(By.xpath(param1)).sendKeys(param2);
            break;

        case "Login":

            driver.findElement(By.xpath(param1)).click();
            break;
        case "Add to Cart":
        		driver.findElement(By.xpath(param1)).click();
        		break;
        case "checkout icon":
        	driver.findElement(By.xpath(param1)).click();
        	
        
        case "Checkout":
        	driver.findElement(By.xpath(param1)).click();
        	break;
        
        default:

            System.out.println("Invalid keyword");
        }
    }

    public static void main(String[] args) throws IOException {

        KeywordAssignment ref = new KeywordAssignment();
        ref.getdata();
    }
}