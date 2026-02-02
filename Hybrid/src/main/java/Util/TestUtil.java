package Util;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class TestUtil  {
	
	public static int pageLoad =10;
	public static int implicitywait=5;
	
	public static String excelpath="E:\\Eclispe workspaceOCT2025\\Hybrid\\src\\main\\java\\TestData\\Amazon.xlsx";
	
	static XSSFWorkbook wb;
	static Sheet sh;
	
	public TestUtil(String SheetName) throws Throwable
	{
		FileInputStream fis=null;
		try {
			fis=new FileInputStream(excelpath);
			
		}
		catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		
		wb=new XSSFWorkbook(fis);
		sh=wb.getSheet(SheetName);
		
	}
	
	public int getRowCount()
	{
		return sh.getPhysicalNumberOfRows();
	}
	
	public int getColumnCount()
	{
		return sh.getRow(0).getLastCellNum();
	}
	
	public String getData(int r,int c)
	{	
		if(sh.getRow(r)==null || sh.getRow(r).getCell(c)==null)
		{
			return "";
			
		}
		return sh.getRow(r).getCell(c).toString();
	}
	
	public Object[][] getTestData()
	{
		int rows=getRowCount();
		int cols=getColumnCount();
		
		Object obj[][]=new Object[rows-1][cols];
		
		for(int i=1;i<rows;i++)
		{
			for(int j=0;j<cols;j++)
			{
				obj[i-1][j]=getData(i, j);
			}
		}
		
		return obj;
	}
	
	
	

}
