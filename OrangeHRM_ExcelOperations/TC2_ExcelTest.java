package OrangeHRM_ExcelOperations;

import org.testng.annotations.Test;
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

public class TC2_ExcelTest {
	public FileInputStream fis=null;
	//public FileOutputStream fos=null;
	
	public XSSFWorkbook workbook=null;
	public XSSFSheet sheet=null;
	public XSSFRow row=null;
	public XSSFCell cell=null;
	
	String TestURL,Username,Password;
	WebDriver driver;
	
	@Test
	public void hello2() throws IOException
	{
		 TC2_ExcelTest exceltest=new TC2_ExcelTest();
		
		 TestURL=exceltest.getCellData("C:\\Users\\ABC\\eclipse\\OrangeHRMApp\\Excel Files\\User_Login_Input.xlsx","Sheet1",1,0);
		 Username=exceltest.getCellData("C:\\Users\\ABC\\eclipse\\OrangeHRMApp\\Excel Files\\User_Login_Input.xlsx","Sheet1",1,1);
		 Password=exceltest.getCellData("C:\\Users\\ABC\\eclipse\\OrangeHRMApp\\Excel Files\\User_Login_Input.xlsx","Sheet1",1,2);
		 
		 System.out.println("TestURL"+ " "+TestURL);
		 System.out.println("Username"+ " " + Username);
		 System.out.println("Password"+ " "+ Password);
		 

			System.setProperty("webdriver.chrome.driver", "D://Downloads//Software Downloads//ChromeDriver 101//chromedriver.exe");
			WebDriver driver=new ChromeDriver();
			driver.get(TestURL);
		   driver.findElement(By.id("txtUsername")).sendKeys(Username);
		   driver.findElement(By.xpath("//input[@id='txtPassword']")).sendKeys(Password);
		   driver.findElement(By.name("Submit")).click();
		  // driver.quit();
	}


	public String getCellData(String xlFilePath, String Sheetname,int row, int cell) throws IOException {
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
		

}

}