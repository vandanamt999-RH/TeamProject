package com.genericutility;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {

	public String getDataFromExcel(String SheetName, int rownum, int celnum) throws Throwable {
		FileInputStream fis= new FileInputStream("/src/test/resources/TestData/TestScriptData.xlsx");
		Workbook wb= WorkbookFactory.create(fis);
		String data= wb.getSheet(SheetName).getRow(rownum).getCell(celnum).getStringCellValue();
		return data;
	}
}
