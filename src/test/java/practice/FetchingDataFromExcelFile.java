package practice;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import genericUtility.ExcelUtility;

public class FetchingDataFromExcelFile {

	public static void main(String[] args) throws IOException{
		
		//FileInputStream fis = new FileInputStream("C:\\Users\\GFGC\\Desktop\\SELENIUM PART3\\TestData.xlsx");
		//Workbook wb = WorkbookFactory.create(fis);
		//Sheet sh = wb.getSheet("Animal");
		//Row r= sh.getRow(4);
		//Cell c = r.getCell(1);
		//String value = c.getStringCellValue();
		//System.out.println(value);
		
		ExcelUtility eUtil = new ExcelUtility();
		String value = eUtil.getSingleDataFromExcelFile("Animal", 4, 1);
		System.out.println(value);
		String value1 = eUtil.getSingleDataFromExcelFile("Bird", 4, 3);
		System.out.println(value1); 
		
	}

}
