package LoginHRM;

import org.testng.annotations.DataProvider;


import org.testng.annotations.Test;
import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.idealized.Javascript;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;


public class Edit_Record {
	public FileInputStream fis=null;
	//public FileOutputStream fos=null;
	
	public XSSFWorkbook workbook=null;
	public XSSFSheet sheet=null;
	public Object row=null;
	public Object cell= null;
	
	String TestURL,Username,Password;
	//String TestURL2,Username2,Password2;
	public WebDriver driver;
	public Edit_Record()
	{
		this.driver=driver;
	}


	/*@DataProvider(name="Test_data")
	public static Object[][]  Authentication() 
	{
		 
		return new  Object[][]
				{
			{"AASHA","Shinde","C:\\Users\\ABC\\Pictures\\Saved Pictures\\Girl.jpg"},
		
				};
	}
	
/*	@DataProvider(name="Test_data_Photo_Upload")
	public static Object[][]  Authentication()  throws Exception
	{
		
		TC1_ExcelTest exceltest=new TC1_ExcelTest();
		
		 Object[][] tesObjArray=exceltest.getTablearray("C:\\Users\\ABC\\eclipse\\OrangeHRMApp\\Excel Files\\User_Login_Input.xlsx","Sheet3");
		 System.out.println(tesObjArray.length);
		 return tesObjArray;
	}
	

	/*public Object[][] getTablearray(String xlFilePath, String Sheetname) throws IOException {
		String[][] data=null;
		try
		{
		fis=new FileInputStream(xlFilePath);
		XSSFWorkbook workbook=new XSSFWorkbook(fis);
		XSSFSheet sheet=workbook.getSheet(Sheetname);
		XSSFRow rows=sheet.getRow((int) row);
	     XSSFCell cell1=sheet.getRow((int) row).getCell((int) cell);
		data=new String[rows-1][cell1];
		
		return null;
		
	}
		// TODO Auto-generated method stub
		
	//	return getTablearray;
	*/
	
	@Test
	public void hello() throws IOException
	{
		 
		/* TC2_ExcelTest exceltest=new TC2_ExcelTest();
		 Firstname=exceltest.getCellData("C:\\Users\\ABC\\eclipse\\OrangeHRMApp\\Excel Files\\User_Login_Input.xlsx","Sheet3",0,0);
		 LastName=exceltest.getCellData("C:\\Users\\ABC\\eclipse\\OrangeHRMApp\\Excel Files\\User_Login_Input.xlsx","Sheet3",0,1);
		// EmpId=exceltest.getCellData("C:\\Users\\ABC\\eclipse\\OrangeHRMApp\\Excel Files\\User_Login_Input.xlsx","Sheet3",0,2);
		 PhotoPath=exceltest.getCellData("C:\\Users\\ABC\\eclipse\\OrangeHRMApp\\Excel Files\\User_Login_Input.xlsx","Sheet3",0,3); */
		 
		System.setProperty("webdriver.chrome.driver", "D://Downloads//Software Downloads//ChromeDriver 103//chromedriver.exe");
			WebDriver driver=new ChromeDriver();
			driver.get("https://opensource-demo.orangehrmlive.com/");
		   driver.findElement(By.id("txtUsername")).sendKeys("Admin");
		   driver.findElement(By.xpath("//input[@id='txtPassword']")).sendKeys("admin123");
		   driver.findElement(By.name("Submit")).click();
		   
		   //PIM ---> Employees List
		   driver.findElement(By.xpath("//*[@id=\"menu_pim_viewPimModule\"]/b")).click();
		   driver.findElement(By.xpath("//*[@id=\"menu_pim_viewEmployeeList\"]")).click();
		   
		  
		   String EmpColumns="//*[@id=\"resultTable\"]/thead/tr/th";
		   List<WebElement> columns= driver.findElements(By.xpath(EmpColumns));
		   //System.out.println(columns);
		   
		   //No of Rows
		     String EmpRows="//*[@id=\"resultTable\"]/tbody/tr[2]/td[2]/a";
		   List<WebElement> rows= driver.findElements(By.xpath(EmpRows));
		  // System.out.println(rows);
		   
		//   TC3_ExcelTest exceltest2=new TC3_ExcelTest();
		   for(int i=1;i<=rows.size();i++)
		   {
			   
			  
				   String rowStr="//*[@id=\"resultTable\"]/tbody/tr[2]/td[2]";
					 WebElement Ele=driver.findElement(By.xpath(rowStr));
					 String rowText=Ele.getText();
					 
				   
		   
					 if(rowText.equalsIgnoreCase("0273"))
						 Ele.click();
			   
				  
			       Actions act=new Actions(driver);
				   WebElement Editbtn=  driver.findElement(By.xpath("//*[@id=\"btnSave\"]"));
				   act.moveToElement(Editbtn);
				   act.click().perform(); 
				    
					   
					  
				   Actions act1=new Actions(driver);
				   WebElement dob=driver.findElement(By.xpath("//*[@id=\"personal_DOB\"]"));
					
					 // dob.click();
					 
					  act1.doubleClick(dob);
					  act1.sendKeys("2015-05-16").perform();
					  act1.sendKeys(Keys.ENTER).perform();
					  
					  //driver.findElements(Keys.ENTER);
					  
					 // Actions act=new Actions(driver);
					    WebElement Savebtn=  driver.findElement(By.xpath("//*[@id=\"btnSave\"]"));
					    //Savebtn.getAttribute(value);
						   
						   act1.moveToElement(Savebtn);
						   act1.click().perform();     
						   
						   
						  
			
			   }
		   }
	}



		   
			 // JavascriptExecutor js=( JavascriptExecutor) driver;
			//  js.executeScript("arguments[0].click();",Editbtn);
			  //driver.close();
			
		   
	
		  
		/*   Actions act=new Actions(driver);
		   
		   act.moveToElement(Editbtn);
		   act.click().perform();
		   
		   //System.out.println("Image Uploaded Sucessfully...");
		   
		  
		  */
		   


	

