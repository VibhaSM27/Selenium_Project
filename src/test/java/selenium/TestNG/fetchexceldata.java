package selenium.TestNG;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class fetchexceldata {
public static void main(String[] args) throws IOException {
	FileInputStream fs = new FileInputStream("C:/Users/Vibha/Downloads/data.xlsx");
	XSSFWorkbook book = new XSSFWorkbook(fs);
	XSSFSheet sheet = book.getSheetAt(0);
	 int totalrows =sheet.getPhysicalNumberOfRows();
	 System.out.println("totalrows :" +totalrows);
	 int totalcolumns=sheet.getRow(0).getPhysicalNumberOfCells();
	 System.out.println("totalcolumns :"+totalcolumns);
	 Object[][] obj=new Object[totalrows-1][totalcolumns];
	 
	 for (int i = 0; i < totalrows; i++) {
		 XSSFRow row = sheet.getRow(i);
		 for (int j = 0; j <totalcolumns ; j++) {
			 String data=row.getCell(j).toString();
			 System.out.print(data + " ");
			 
			
		}
	System.out.println();	
	}
	 
	 
}
}
