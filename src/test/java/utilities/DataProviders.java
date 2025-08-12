package utilities;

import java.io.File;
import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {
	@DataProvider(name="Login")
	public String[][] getData() throws IOException{
		String path = System.getProperty("user.dir") + "\\testData\\Book1.xlsx";
		
		//String path = System.getProperty("user.dir") + "/testData/Book1.xlsx";
		File f = new File(path);
		System.out.println("Excel absolute path: " + f.getAbsolutePath());
		System.out.println("Excel exists? " + f.exists());
		System.out.println("Excel size: " + f.length() + " bytes");
		
		excelUtilities eu=new excelUtilities(path);
		
		int numberOfRows=eu.getRowCount("Sheet1");
		int numberOfColumns=eu.getCellCount("Sheet1", 1);
		
		String loginData[][]=new String[numberOfRows][numberOfColumns];
		for(int i=1;i<=numberOfRows;i++) {
			for(int j=0;j<numberOfColumns;j++) {
				loginData[i-1][j]=eu.getCellData("Sheet1", i, j);
			}
		}
		return loginData;
	}
}
