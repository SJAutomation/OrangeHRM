package OrangeHRM_ExcelOperations;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import LoginHRM.TC3_ExcelTest;

public class TC4_exportEmplyees {
	String TestURL,Username,Password;
	WebDriver driver;
	
	int iRow;
	
	
	@Test
	public void ExportEmployees() throws IOException
	{
		 // TC4_exportEmplyees exceltest=new TC4_exportEmplyees();

			System.setProperty("webdriver.chrome.driver", ".//Drivers//chromedriver.exe");
			WebDriver driver=new ChromeDriver();
			
			driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
			  driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
			  driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");
			  driver.findElement(By.xpath("//button[@type='submit']")).click();
			  
		   
		   //PIM ---> Employees List
		   driver.findElement(By.xpath("//a[@class='oxd-main-menu-item active']")).click();
		   driver.findElement(By.xpath("//a[text()='Employee List']")).click();
		   
		   //Search Button
		 //  driver.findElement(By.id("searchBtn")).click();
		   
		   //No of Columns
		    String EmpColumns="//div[@role='columnheader']";
		   List<WebElement> columns= driver.findElements(By.xpath(EmpColumns));
		   //System.out.println(columns);
		   
		   //No of Rows
		     String EmpRows="//div[@role='row']";
		   List<WebElement> rows= driver.findElements(By.xpath(EmpRows));
		  // System.out.println(rows);
		   
		   TC3_ExcelTest exceltest2=new TC3_ExcelTest();
		   
		   for(int i=1;i<=rows.size();i++)
		   {
			   for(int j=2, k=0;j<=columns.size();j++,k++)
			   {
				 String rowStr="//div[@role='cell']";
				 WebElement Ele=driver.findElement(By.xpath(rowStr));
				 String rowText=Ele.getText();
				 
				 
				 
				 if(rowText!=null)
					 exceltest2.PutCellData(".\\Excel Files\\Fetch_Employees_List.xlsx","Sheet6",i,k,rowText);
				 else
					 exceltest2.PutCellData(".\\Excel Files\\Fetch_Employees_List.xlsx","Sheet6",i,k,"Blank Data");
				 
			   }
		   }
		   
		   
		   
		   
		   
	}   

}
