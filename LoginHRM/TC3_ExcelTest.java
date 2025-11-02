 package LoginHRM;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

public class TC3_ExcelTest {

	
	public FileInputStream fis=null;
	public FileOutputStream fos=null;
	
	public XSSFWorkbook workbook=null;
	public XSSFSheet sheet=null;
	public XSSFRow row=null;
	public XSSFCell cell=null;
	
	String TestURL,Username,Password;
	WebDriver driver;
	
	@Test
	public void hello2() throws IOException
	{
		 TC3_ExcelTest exceltest=new TC3_ExcelTest();
		
		 
		 exceltest.PutCellData("C:\\Users\\ABC\\eclipse\\OrangeHRMApp\\Excel Files\\User_Login_Input.xlsx","Sheet2",3,1,"ESS");
		 //or
		 //PutCellData("C:\\Users\\ABC\\eclipse\\OrangeHRMApp\\Excel Files\\User_Login_Input.xlsx","Sheet2",3,1,"ESS");
		 exceltest.PutCellData("C:\\Users\\ABC\\eclipse\\OrangeHRMApp\\Excel Files\\User_Login_Input.xlsx","Sheet2",3,2,"ESS123");

		 System.out.println("Excel Data Written Sucessfully...");
	
}

	public void PutCellData(String xlFilePath, String Sheetname, int rowNum,int col,String Text) throws IOException {
		
		fis=new FileInputStream(xlFilePath);
		XSSFWorkbook workbook=new XSSFWorkbook(fis);
		XSSFSheet sheet=workbook.getSheet(Sheetname);
		
		if(sheet.getRow(rowNum)==null)
		{
			row=sheet.createRow(rowNum);
		}
		else
		{
			row=sheet.getRow(rowNum);
		}
		
		
		if(row.getCell(col)==null)
		{
			cell=row.createCell(col);
		}
		else
		{
			cell=row.getCell(col);
		}
		
		cell=sheet.getRow(rowNum).getCell(col);
		cell.setCellValue(Text);
		
		fos=new FileOutputStream(xlFilePath);
		workbook.write(fos);
		
		fos.close();
		workbook.close();
		fis.close();
		
	}
}
