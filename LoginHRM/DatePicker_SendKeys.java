package LoginHRM;

import java.awt.AWTException;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class DatePicker_SendKeys {
	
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
		   
		   //Edit Button
	       Actions act=new Actions(driver);
		   WebElement Editbtn=  driver.findElement(By.xpath("//*[@id=\"btnSave\"]"));
		   act.moveToElement(Editbtn);
		   act.click().perform(); 
		   
		   
		   //Smoker Checkbox
		    driver.findElement(By.xpath(" //*[@id=\"personal_chkSmokeFlag\"]")).click();
		   
		    
			   
			  //Select DOB
		   Actions act1=new Actions(driver);
		   WebElement dob=driver.findElement(By.xpath("//*[@id=\"personal_DOB\"]"));
			
			 // dob.click();
	
		   dob.clear();
		   
			  act1.doubleClick(dob);
			  act1.sendKeys("2015-05-16").perform();
			  act1.sendKeys(Keys.ENTER).perform();
			  
			  //driver.findElements(Keys.ENTER);
			  
			  
			  //Saving Record............
			 // Actions act=new Actions(driver);
			    WebElement Savebtn=  driver.findElement(By.xpath("//*[@id=\"btnSave\"]"));
			    //Savebtn.getAttribute(value);
				   
				   act1.moveToElement(Savebtn);
				   act1.click().perform();     
				   
				   
				   //ADDING ATTACHMENT
				   //Add Button
				   driver.findElement(By.xpath("//*[@id=\"btnAddAttachment\"]")).click();
				   
				   //Upload Button
				   Actions act11=new Actions(driver);
				   WebElement choosebtn=  driver.findElement(By.xpath("//*[@id=\"ufile\"]"));
				   act11.moveToElement(choosebtn);
				   act11.click().perform();
				 //  driver.findElement(By.xpath("//*[@id=\"ufile\"]")).click();
				   
				    PhotoUpload photo=new PhotoUpload();
				    
				     Thread.sleep(2000);
					photo.PhotoUpload("C:\\Users\\ABC\\Pictures\\Saved Pictures\\Girl.jpg");
					 Thread.sleep(2000);
				   
				   Actions act111=new Actions(driver);
				   WebElement Uploadbtn=driver.findElement(By.xpath("//*[@id=\"btnSaveAttachment\"]"));
				   act111.moveToElement(Uploadbtn);
				   act111.click().perform();
				   
				   System.out.println("Image Uploaded Sucessfully...");
				   
				   
	}

}
