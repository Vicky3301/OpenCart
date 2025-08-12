package utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class excelUtilities {
	public FileInputStream fis;
	public FileOutputStream fos;
	public XSSFWorkbook wb;
	public XSSFSheet sheet;
	public XSSFRow row;
	public XSSFCell cell;
	String path;
	
	public excelUtilities(String path) {
		this.path=path;
	}
	
	public int getRowCount(String SheetName) throws IOException {
		fis= new FileInputStream(path);
		wb=new XSSFWorkbook(fis);
		sheet=wb.getSheet(SheetName);
		int rowcount=sheet.getLastRowNum();
		wb.close();
		fis.close();
		return rowcount;
	}
	
	public int getCellCount(String SheetName,int rowNum) throws IOException {
		fis= new FileInputStream(path);
		wb=new XSSFWorkbook(fis);
		sheet=wb.getSheet(SheetName);
		row=sheet.getRow(rowNum);
		int cellcount=row.getLastCellNum();
		wb.close();
		fis.close();
		return cellcount;
	}
	public String getCellData(String SheetName,int rowNum,int colnum) throws IOException {
		fis= new FileInputStream(path);
		wb=new XSSFWorkbook(fis);
		sheet=wb.getSheet(SheetName);
		row=sheet.getRow(rowNum);
		if (row == null) {
	        return ""; // or handle accordingly
	    }
		cell=row.getCell(colnum);
		if (cell == null) {
	        return "";
	    }
		DataFormatter df= new DataFormatter();
		String data;
		try {
			data=df.formatCellValue(cell);
		}catch(Exception e) {
			data="";
		}
		wb.close();
		fis.close();
		return data;
	}
	
	public void setCellData(String SheetName,int rowNum,int colnum,String data) throws IOException {
		File file=new File(path);
		
		if(!file.exists()){
			wb=new XSSFWorkbook();
			fos=new FileOutputStream(path);
			wb.write(fos);
		}
		fis=new FileInputStream(path);
		wb=new XSSFWorkbook(fis);
		
		if(wb.getSheetIndex(SheetName)==-1) {
			wb.createSheet(SheetName);
		}
		sheet=wb.getSheet(SheetName);
		
		if(sheet.getRow(rowNum)==null) {
			sheet.createRow(rowNum);
		}
		row=sheet.getRow(rowNum);
		
		cell=row.createCell(colnum);
		cell.setCellValue(data);
		fos=new FileOutputStream(path);
		wb.write(fos);
		wb.close();
		fos.close();
		fis.close();
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
