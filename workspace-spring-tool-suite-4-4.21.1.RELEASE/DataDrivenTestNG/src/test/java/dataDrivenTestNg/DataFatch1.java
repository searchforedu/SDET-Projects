package dataDrivenTestNg;


	import java.io.FileInputStream;
	import java.io.IOException;
	import org.apache.poi.EncryptedDocumentException;
	import org.apache.poi.ss.usermodel.Workbook;
	import org.apache.poi.ss.usermodel.WorkbookFactory;
	public class DataFatch1 {
		
		//Here we have to write the code to fetch the data from excel and store it in a 2D array &
		//then return the 2D array
		
		public Object[] [] getdatafromExcelsheet() throws EncryptedDocumentException, IOException
		{
			FileInputStream fis1= new FileInputStream("D:\\Autometion\\FacebookData1.xlsx");
			  Workbook work = WorkbookFactory.create(fis1);
			 
			  //here we are finding length of row and column
			 
			  int rownum = work.getSheet("Sheet1").getLastRowNum();
			  int cellnum = work.getSheet("Sheet1").getRow(0).getLastCellNum();
			  // getLastRowNum() will return last row in excel & getLastCellNum() will return last column in excel
			  //getRow(0).getLastCellNum() - coz through single row, we can fetch column values
			 
			  Object[][] data=new Object[rownum][cellnum];
			 
			  //we have to create 2 for loops for iteration of both row & column
			 
			  for(int i=0; i<rownum; i++)
			  {
				  for(int j=0; j<cellnum; j++)
				  {
					  data[i][j]=work.getSheet("Sheet1").getRow(i+1).getCell(j).getStringCellValue();
				  }
			  }
			 
			  return data;
			 
		}
	
}
