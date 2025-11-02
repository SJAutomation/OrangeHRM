package LoginHRM;

import java.awt.AWTException;
import java.io.IOException;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class DeleteAttachment {

	
	@Test
	public void hello() throws IOException, AWTException, InterruptedException
	{
		 
		/* TC2_ExcelTest exceltest=new TC2_ExcelTest();
		 Firstname=exceltest.getCellData("C:\\Users\\ABC\\eclipse\\OrangeHRMApp\\Excel Files\\User_Login_Input.xlsx","Sheet3",0,0);
		 LastName=exceltest.getCellData("C:\\Users\\ABC\\eclipse\\OrangeHRMApp\\Excel Files\\User_Login_Input.xlsx","Sheet3",0,1);
		// EmpId=exceltest.getCellData("C:\\Users\\ABC\\eclipse\\OrangeHRMApp\\Excel Files\\User_Login_Input.xlsx","Sheet3",0,2);
		 PhotoPath=exceltest.getCellData("C:\\Users\\ABC\\eclipse\\OrangeHRMApp\\Excel Files\\User_Login_Input.xlsx","Sheet3",0,3); */
		 
		System.setProperty("webdriver.chrome.driver", "D://Downloads//Software Downloads//ChromeDriver 101//chromedriver.exe");
			WebDriver driver=new ChromeDriver();
			driver.get("https://opensource-demo.orangehrmlive.com/");
		   driver.findElement(By.id("txtUsername")).sendKeys("Admin");
		   driver.findElement(By.xpath("//input[@id='txtPassword']")).sendKeys("admin123");
		   driver.findElement(By.name("Submit")).click();
		   
		   
		 //My Info Module
		   driver.findElement(By.xpath("//*[@id=\"menu_pim_viewMyDetails\"]/b")).click();
		  
		   
	/*	 //PIM ---> Employees List
		   driver.findElement(By.xpath("//*[@id=\"menu_pim_viewPimModule\"]/b")).click();
		   driver.findElement(By.xpath("//*[@id=\"menu_pim_viewEmployeeList\"]")).click();
		   
		  // driver.navigate().forward();
	        driver.findElement(By.linkText("AAT")).click();  //Selected AAT User   */
	        
	        
	          String EmpColumns="//*[@id=\"tblAttachments\"]/thead/tr/th";
			   List<WebElement> columns= driver.findElements(By.xpath(EmpColumns));
			   //System.out.println(columns);
			   
			   //No of Rows
			     String EmpRows="//*[@id=\"tblAttachments\"]/tbody/tr[4]/td[2]";
			   List<WebElement> rows= driver.findElements(By.xpath(EmpRows));
			  // System.out.println(rows);
			   
			  // TC3_ExcelTest exceltest2=new TC3_ExcelTest();
			     
					 String rowStr="//*[@id=\"tblAttachments\"]/tbody/tr[4]/td[2]";
					 WebElement Ele=driver.findElement(By.xpath(rowStr));
					 String rowText=Ele.getText();
					
					 Actions act11=new Actions(driver);
						
					 
					 if(rowText.equalsIgnoreCase("orange.jpg"))
					 {
						
						 WebElement checkboxbtn= driver.findElement(By.xpath("//*[@id=\"tblAttachments\"]/tbody/tr[4]/td[1]/input"));
						 act11.moveToElement(checkboxbtn);
						 act11.click().perform();
					   
					
					 }
				   
					 //Delete Button
					   WebElement deletebtn=  driver.findElement(By.xpath("//*[@id=\"btnDeleteAttachment\"]"));	
					   act11.moveToElement(deletebtn);
						 act11.click().perform();
				   }
			   }
	


