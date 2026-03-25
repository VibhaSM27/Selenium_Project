package TestPage;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Page.Loginpage;

public class Hybridmodel {
WebDriver driver;
Loginpage loginpg;

String testresult;
String  validate() {
	String testresult;
	try {
		driver.findElement(By.xpath("//div[.='Sauce Labs Backpack']"));
		testresult="Success";
	}catch(Exception e) {
		testresult="Failed";
	}
	return testresult;
}
@DataProvider(name="credentials")
public Object[][] data() throws FileNotFoundException, IOException {
	
	try(FileInputStream fs = new FileInputStream("C:/Users/Vibha/Downloads/data.xlsx");
			XSSFWorkbook book = new XSSFWorkbook(fs)){
		 XSSFSheet sheet = book.getSheetAt(0);
		 
		 int totalrows = sheet.getPhysicalNumberOfRows();
		 int totalcolumns = sheet.getRow(0).getPhysicalNumberOfCells();
		 
		 Object[][] obj = new Object[totalrows - 1][totalcolumns];
	
		    for (int i = 1; i < totalrows; i++) {
		        XSSFRow row = sheet.getRow(i);

		        for (int j = 0; j < totalcolumns; j++) {
		            obj[i - 1][j] = row.getCell(j).toString();
		        }
		    }
	
	return obj;
	
}
}

@BeforeMethod
void setup() {
	driver=new ChromeDriver();
	loginpg=new Loginpage(driver);
	driver.get("https://www.saucedemo.com/");
	driver.manage().window().maximize();
	
}
@Test(dataProvider ="credentials")

void validlogin(String username, String password) {
	loginpg.enterUserName(username);
	loginpg.enterPwd(password);
	loginpg.clicklogin();
	String result="Success";
    Assert.assertEquals(validate(), result);
	
}


@AfterMethod
void teardown() {
	if(driver!=null) {
		driver.quit();
	}
}
}

