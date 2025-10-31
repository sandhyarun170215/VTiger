package practice;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import genericUtility.ExcelUtility;

public class WritingDataToExcelFile {

	public static void main(String[] args) throws IOException {
		//FileInputStream fis = new FileInputStream("C:\\Users\\GFGC\\Desktop\\SELENIUM PART3\\TestData.xlsx");
		//Workbook wb = WorkbookFactory.create(fis);
		////wb.createSheet("Reptiles").createRow(2).createCell(3).setCellValue("snake");
		////wb.getSheet("Fish").getRow(2).getCell(4).setCellValue("octopus");
		//wb.getSheet("Fish").getRow(0).createCell(5).setCellValue("octopus");
		//FileOutputStream fos = new FileOutputStream("C:\\Users\\GFGC\\Desktop\\SELENIUM PART3\\TestData.xlsx");
		//wb.write(fos);
		
		ExcelUtility eUtil = new ExcelUtility();
		eUtil.writeDataToExcel("Animal", 3, 2, "Horse");
		eUtil.writeDataToExcel("Animal", 6, 6, "Sheep");
		eUtil.writeDataToExcel("City", 3, 4, "Benglour");
		

	}

}
