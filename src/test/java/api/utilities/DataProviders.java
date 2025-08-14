package api.utilities;

import java.io.IOException;
import org.testng.annotations.DataProvider;



public class DataProviders {

	
	@DataProvider(name="Data")
	public String[][] getdata() throws IOException
	{
		String path=".//testData//Book1.xlsx";
		
		ExcelUtility excel=new ExcelUtility(path);
		

		
		int rowcount=excel.getRowCount("Sheet1");
		int colscount=excel.getCellCount("Sheet1",1);
		System.out.println("Row count: " + rowcount);
		System.out.println("Column count: " + colscount);
		
		String logindata[][]=new String[rowcount][colscount];
		
		for(int r=1;r<=rowcount;r++) {
			for(int c=0;c<colscount;c++) {
				logindata[r-1][c]=excel.getCellData("Sheet1", r, c);
				
			}
		}
		return logindata;
		
		
		
		
		
	}
}
