package LoginHRM;


import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Utility.XLUtility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TC1_ExcelTest_With_ForLoop {
	public FileInputStream fis=null;
	//public FileOutputStream fos=null;
	
	public XSSFWorkbook workbook=null;
	public XSSFSheet sheet=null;
	public XSSFRow row=null;
	public XSSFCell cell= null;
	
	String TestURL,Username,Password;
	//String TestURL2,Username2,Password2;
	WebDriver driver;
	
	
	
	@Test
	public void hello(String TestURL, String Username, String Password) throws IOException
	{
		TC1_ExcelTest_With_ForLoop exceltest=new TC1_ExcelTest_With_ForLoop();
		
		String path=".\\Excel Files\\User_Login_Input.xlsx";
		XLUtility xlutil=new XLUtility(path);
		int rowcnt=xlutil.getRowCount("Sheet2");
		System.out.println("No of rows are:"+rowcnt);
		rowcnt=rowcnt-1;
		
		
		for(int i=1;i<=rowcnt;i++)
		{
		 TestURL=exceltest.getCellData("C:\\Users\\ABC\\eclipse\\OrangeHRMApp\\Excel Files\\User_Login_Input.xlsx","Sheet2",i,0);
		 Username=exceltest.getCellData("C:\\Users\\ABC\\eclipse\\OrangeHRMApp\\Excel Files\\User_Login_Input.xlsx","Sheet2",i,1);
		 Password=exceltest.getCellData("C:\\Users\\ABC\\eclipse\\OrangeHRMApp\\Excel Files\\User_Login_Input.xlsx","Sheet2",i,2);  
		 
		 System.out.println("TestURL"+ " "+TestURL);
		 System.out.println("Username"+ " " + Username);
		 System.out.println("Password"+ " "+ Password);
		 

			
		 System.setProperty("webdriver.chrome.driver", "D://Downloads//Software Downloads//ChromeDriver 103//chromedriver.exe");
		 WebDriver driver=new ChromeDriver();
			driver.get(TestURL);
		   driver.findElement(By.id("txtUsername")).sendKeys(Username);
		   driver.findElement(By.xpath("//input[@id='txtPassword']")).sendKeys(Password);
		   driver.findElement(By.name("Submit")).click();
		   driver.quit();
		}
		  
	}


	public  String getCellData(String xlFilePath, String Sheetname,int row, int cell) throws IOException {
		fis=new FileInputStream(xlFilePath);
		XSSFWorkbook workbook=new XSSFWorkbook(fis);
		XSSFSheet sheet=workbook.getSheet(Sheetname);
		XSSFRow rows=sheet.getRow(row);
		XSSFCell cell1=sheet.getRow(row).getCell(cell);
		
		if(cell1.getCellType() == CellType.STRING)
		{
			String strData=cell1.getStringCellValue();
			workbook.close();
			fis.close();
			return strData;
		}
		else if(cell1.getCellType()==CellType.NUMERIC)
		{
			int i=(int) cell1.getNumericCellValue();
			String numStr=String.valueOf(i);
			workbook.close();
			fis.close();
			return numStr;
		}
		else
		{
			String otherStr=cell1.getStringCellValue();
			workbook.close();
			fis.close();
			return otherStr;
			
		}
	
	/*@Test
	public void hello2(String TestURL, String Username, String Password) throws IOException
	{
		 TC1_ExcelTest exceltest=new TC1_ExcelTest();
		 
		 TestURL2=exceltest.getOtherCellData("C:\\Users\\ABC\\eclipse\\OrangeHRMApp\\Excel Files\\User_Login_Input.xlsx","Sheet1",2,0);
		 Username2=exceltest.getOtherCellData("C:\\Users\\ABC\\eclipse\\OrangeHRMApp\\Excel Files\\User_Login_Input.xlsx","Sheet1",2,1);
		 Password2=exceltest.getOtherCellData("C:\\Users\\ABC\\eclipse\\OrangeHRMApp\\Excel Files\\User_Login_Input.xlsx","Sheet1",2,2);
		 
		 System.out.println("TestURL"+ " "+TestURL2);
		 System.out.println("Username"+ " "+ Username2);
		 System.out.println("Password"+ " "+ Password2);

			
		   driver.get(TestURL2);
		   driver.findElement(By.id("txtUsername")).sendKeys(Username2);
		   driver.findElement(By.xpath("//input[@id='txtPassword']")).sendKeys(Password2);
		   driver.findElement(By.name("Submit")).click();
		   driver.quit();
	}


	private String getOtherCellData(String xlFilePath2, String Sheetname2, int i, int j) throws IOException {
		fis=new FileInputStream(xlFilePath2);
		XSSFWorkbook workbook=new XSSFWorkbook(fis);
		XSSFSheet sheet=workbook.getSheet(Sheetname2);
		int row = 0;
		XSSFRow rows=sheet.getRow(row);
		XSSFCell cell1=sheet.getRow(row).getCell(cell);
		
		if(cell1.getCellType() == CellType.STRING)
		{
			String strData=cell1.getStringCellValue();
			workbook.close();
			fis.close();
			return strData;
		}
		else if(cell1.getCellType()==CellType.NUMERIC)
		{
			int i1=(int) cell1.getNumericCellValue();
			String numStr=String.valueOf(i1);
			workbook.close();
			fis.close();
			return numStr;
		}
		else
		{
			String otherStr=cell1.getStringCellValue();
			workbook.close();
			fis.close();
			return otherStr;
			
		}
		// TODO Auto-generated method stub
		//return null;
	}


	private String getCellData(String xlFilePath, String Sheetname,int row, int cell) throws IOException {
		fis=new FileInputStream(xlFilePath);
		XSSFWorkbook workbook=new XSSFWorkbook(fis);
		XSSFSheet sheet=workbook.getSheet(Sheetname);
		XSSFRow rows=sheet.getRow(row);
		XSSFCell cell1=sheet.getRow(row).getCell(cell);
		
		if(cell1.getCellType() == CellType.STRING)
		{
			String strData=cell1.getStringCellValue();
			workbook.close();
			fis.close();
			return strData;
		}
		else if(cell1.getCellType()==CellType.NUMERIC)
		{
			int i=(int) cell1.getNumericCellValue();
			String numStr=String.valueOf(i);
			workbook.close();
			fis.close();
			return numStr;
		}
		else
		{
			String otherStr=cell1.getStringCellValue();
			workbook.close();
			fis.close();
			return otherStr;
			
		}  */
		
	}
}


	

	


