package utility;

import java.lang.reflect.Method;
import org.testng.annotations.DataProvider;
import base.BaseTest;

public class DataUtils extends BaseTest{
	@DataProvider(name="login")
	public Object[][] getData(){
				
		//String sheetName=m.getName();
		String sheetName="Credentials";
		int noOfRows=excel.getRowCount(sheetName);
		int noOfCols=excel.getColumnCount(sheetName);
		
		Object[][] data = new Object[noOfRows-1][noOfCols];
		
		for(int row=2;row<=noOfRows;row++) {
			for(int col=0;col<noOfCols;col++) {
				data[row-2][col] = excel.getCellData(sheetName,col,row);
				
			}
		}
		return data; 
	}
	
	
}
