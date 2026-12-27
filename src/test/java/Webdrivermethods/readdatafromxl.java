package Webdrivermethods;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class readdatafromxl {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		FileInputStream file =new FileInputStream(System.getProperty("user.dir")+"\\testdata\\data.xlsx");
		
		XSSFWorkbook workbook=new XSSFWorkbook(file);
		
		XSSFSheet sheet=workbook.getSheet("Sheet1");
		
		int totalrows=sheet.getLastRowNum();
		//extract row from the sheet
		int totalcells=sheet.getRow(0).getLastCellNum();
		
		System.out.println("total rows are:" +totalrows);
		System.out.println("total cells are:" +totalcells);
		
		for(int r=0;r<=totalrows;r++)
		{
			XSSFRow currentRow=sheet.getRow(r);
			
			for(int c=0;c<totalcells;c++)
			{
				XSSFCell cell=currentRow.getCell(c);
				System.out.println(cell.toString()+"\t");
			}
		
		System.out.println();
		}
		
		workbook.close();
		file.close();
		
	}
	}

