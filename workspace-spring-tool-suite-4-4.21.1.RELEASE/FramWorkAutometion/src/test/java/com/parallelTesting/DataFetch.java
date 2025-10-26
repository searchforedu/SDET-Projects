package com.parallelTesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class DataFetch {

	//here we have to write the code to fetch the data from excel and store it in a 2D array & then return the 2D array
	
	Object[][] getdatafromExcelsheet() throws EncryptedDocumentException, IOException {
		FileInputStream file = new FileInputStream("D:\\Autometion\\FacebookData1.xlsx");
		Workbook workbook = WorkbookFactory.create(file);
		//we are finding row size and column
		int rownum = workbook.getSheet("Sheet1").getLastRowNum();
		int cellnum = workbook.getSheet("Sheet1").getRow(0).getLastCellNum();
		
		Object[][] data = new Object[rownum][cellnum];
		for(int i = 0; i<rownum; i++)
		{
			for(int j = 0; j<cellnum; j++)
			{
				data[i][j] = workbook.getSheet("Sheet1").getRow(i+1).getCell(j);
			}
		}
		return data;
	}
}
