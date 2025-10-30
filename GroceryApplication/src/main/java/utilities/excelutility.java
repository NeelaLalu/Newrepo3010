package utilities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import constants.Constant;

public class excelutility
{

	static FileInputStream f;
	static XSSFWorkbook wb;
	static XSSFSheet sh;//to read details from sheet
	
	public static String getStringData(int a,int b, String sheet) throws IOException 
	{
		f=new FileInputStream(Constant.testData);//input class to get details from a file
		wb= new XSSFWorkbook(f);//to read details from workbook,it is a class
		sh=wb.getSheet(sheet);//it is a method to get details from sheet
		XSSFRow r =sh.getRow(a);//a and b are cell //xssfrow is a class to represent row,getRow used to access value from row
		XSSFCell c = r.getCell(b);//XSSFCELL is used to get details from cell,getCell is a method
		return c.getStringCellValue();//method used to get string values
	}
}
