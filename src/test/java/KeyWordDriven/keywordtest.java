package KeyWordDriven;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class keywordtest {

    WebDriver driver;

    void getData() throws IOException {

        FileInputStream fs = new FileInputStream("C:/Users/Vibha/Downloads/KeywordDrivenTest (2).xlsx");
        XSSFWorkbook book = new XSSFWorkbook(fs);
        XSSFSheet sheet = book.getSheetAt(0);

        int totalRows = sheet.getPhysicalNumberOfRows();

        for (int i = 1; i < totalRows; i++) {

            String keyword = sheet.getRow(i).getCell(0).getStringCellValue();
            String param1 = sheet.getRow(i).getCell(1).getStringCellValue();
            String param2 = sheet.getRow(i).getCell(2).getStringCellValue();

            actions(keyword, param1, param2);
        }
    }

    void actions(String keyword, String param1, String param2) {

        switch (keyword) {

        case "OpenBrowser":

            if (param1.equalsIgnoreCase("chrome")) {
                driver = new ChromeDriver();
                driver.manage().window().maximize();
            } 
            else {
                driver = new FirefoxDriver();
                driver.manage().window().maximize();
            }

            break;

       
        case "NavigateToUrl":
            driver.get(param1);
            break;

        case "EnterUName":
            driver.findElement(By.xpath(param1)).sendKeys(param2);  // username
            break;

        case "EnterPwd":
            driver.findElement(By.xpath(param1)).sendKeys(param2);  // password
            break;

        default:
            System.out.println("Invalid keyword");
            break;
        }

        }

        public static void main(String[] args) throws IOException {

        	keywordtest ref = new keywordtest();
            ref.getData();
        }
        }
