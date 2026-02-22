package com.automationPractice.utility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {

	FileInputStream fis;
	
	public String getDatafromExcel(String sheet,int row,int cel) throws EncryptedDocumentException, IOException
	{
		fis= new FileInputStream(IpathConstant.excelfile);
		Workbook wb=WorkbookFactory.create(fis);
		
		Sheet sh=wb.getSheet(sheet);
		
		return sh.getRow(row).getCell(cel).getStringCellValue();
	}	
	
	public int getLastRowNum(String sheet) throws EncryptedDocumentException, IOException
	{
		fis=new FileInputStream(IpathConstant.excelfile);
		Workbook wb=WorkbookFactory.create(fis);
		
		Sheet sh=wb.getSheet(sheet);
		return sh.getLastRowNum();
	}
	
	public int getLastCelNum(String sheet) throws EncryptedDocumentException, IOException
	{
		fis=new FileInputStream(IpathConstant.excelfile);
		Workbook wb=WorkbookFactory.create(fis);
		
		Sheet sh=wb.getSheet(sheet);
		return sh.getRow(0).getLastCellNum();
	}
	
	public ArrayList<String> readMultipleDataEx(String sheet) throws EncryptedDocumentException, IOException
	{
		fis=new FileInputStream(IpathConstant.excelfile);
		Workbook wb=WorkbookFactory.create(fis);
		
		Sheet sh=wb.getSheet(sheet);
		int rowcount=sh.getLastRowNum();
		int celcount=sh.getRow(0).getLastCellNum();
		
		ArrayList<String> li= new ArrayList<String>();
		for(int i=0;i<=rowcount;i++)
		{
			for(int j=0;j<=celcount;i++)
			{
				String val=sh.getRow(i).getCell(j).getStringCellValue();
				li.add(val);
			}
		}
		return li;
	}
	
	public void writeDatatoEx(String sheet,int row,int cel,String value) throws EncryptedDocumentException, IOException
	{
		fis=new FileInputStream(IpathConstant.excelfile);
		Workbook wb=WorkbookFactory.create(fis);
		
		Sheet sh=wb.getSheet(sheet);
		sh.getRow(row).getCell(cel).setCellValue(value);
		
		FileOutputStream fos= new FileOutputStream(IpathConstant.excelfile);
		wb.write(fos);
	}
	
	public Object[][] readDataFromExObj(String sheet) throws EncryptedDocumentException, IOException
	{
		fis=new FileInputStream(IpathConstant.excelfile);
		Workbook wb=WorkbookFactory.create(fis);
		
		Sheet sh=wb.getSheet(sheet);
		int rowcount=sh.getLastRowNum();
		int celcount=sh.getRow(0).getLastCellNum();
		
		Object[][] obj= new Object[rowcount][celcount];
				
		for(int i=0;i<=rowcount;i++)
		{
			for(int j=0;j<=celcount;i++)
			{
				obj[i][j]=sh.getRow(i).getCell(j).getStringCellValue();
			}
		}
		return obj;
	}
}
