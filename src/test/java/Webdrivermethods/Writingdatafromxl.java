package Webdrivermethods;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Writingdatafromxl {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		FileOutputStream file = new FileOutputStream(System.getProperty("user.dir")+"\\testdata\\myfile.xlsx");
	XSSFWorkbook workbook =new XSSFWorkbook();
	
	XSSFSheet sheet= workbook.createSheet("Data");
	
	XSSFRow row1 = sheet.createRow(0);
	row1.createCell(0).setCellValue("sdet");
	row1.createCell(1).setCellValue("1.5");
	row1.createCell(2).setCellValue("2months");
	
	XSSFRow row2 = sheet.createRow(1);
	row2.createCell(0).setCellValue("dev");
	row2.createCell(1).setCellValue("2");
	row2.createCell(2).setCellValue("6months");
	
	XSSFRow row3 = sheet.createRow(2);
	row3.createCell(0).setCellValue("QA");
	row3.createCell(1).setCellValue("1.3");
	row3.createCell(2).setCellValue("1months");
	
	workbook.write(file);
	workbook.close();
	file.close();
	System.out.println("file created");
	
	
	
	}

}
