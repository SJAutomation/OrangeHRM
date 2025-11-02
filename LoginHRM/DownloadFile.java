package LoginHRM;

import java.awt.AWTException;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class DownloadFile {
	
	public WebDriver driver;
	String TestURL="https://opensource-demo.orangehrmlive.com";
	String Username="Admin",  Password="admin123";
	
	
	
	public DownloadFile()
	{
		this.driver=driver;
	}
	
	@Test
	public void hello() throws Exception
	{
		
		
		 
		/* TC2_ExcelTest exceltest=new TC2_ExcelTest();
		 Firstname=exceltest.getCellData("C:\\Users\\ABC\\eclipse\\OrangeHRMApp\\Excel Files\\User_Login_Input.xlsx","Sheet3",0,0);
		 LastName=exceltest.getCellData("C:\\Users\\ABC\\eclipse\\OrangeHRMApp\\Excel Files\\User_Login_Input.xlsx","Sheet3",0,1);
		// EmpId=exceltest.getCellData("C:\\Users\\ABC\\eclipse\\OrangeHRMApp\\Excel Files\\User_Login_Input.xlsx","Sheet3",0,2);
		 PhotoPath=exceltest.getCellData("C:\\Users\\ABC\\eclipse\\OrangeHRMApp\\Excel Files\\User_Login_Input.xlsx","Sheet3",0,3); */
		 
		//System.setProperty("webdriver.chrome.driver", "D://Downloads//Software Downloads//ChromeDriver 101//chromedriver.exe");
			//WebDriver driver=new ChromeDriver();
			
		   DownloadFile df=new DownloadFile();
		
			
		    df.openBrowser(TestURL);
			df.login_to_app(Username,Password);
			df.search_emp();
		    df.make_changes();
		           
	        //---------------DOWNLOAING ATTACHMENT----------
	       //String cellAttachment=  driver.findElement(By.xpath("//*[@id=\"tblAttachments\"]/tbody/tr/td[2]")).getText();
		   //driver.findElement(By.linkText(cellAttachment)).click();
		   
		  	}
	

	public void make_changes() throws InterruptedException, AWTException {
		//emp name
		   Actions act11=new Actions(driver);
		/*   driver.findElement(By.xpath("//*[@id=\"empsearch_employee_name_empName\"]")).sendKeys("AAT");
		   act11.sendKeys(Keys.ENTER);  
		   
		 
		 //Search Button 
		   WebElement searchbtn=driver.findElement(By.id("searchBtn"));
		   act11.moveToElement(searchbtn);
		   act11.click().perform();*/
		    
		   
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
			  
			 // Actions act=new Actions(driver);
			    WebElement Savebtn=  driver.findElement(By.xpath("//*[@id=\"btnSave\"]"));
			    //Savebtn.getAttribute(value);
				   
				   act1.moveToElement(Savebtn);
				   act1.click().perform();     
				   
				   
				   //ADDING ATTACHMENT
				   //Add Button
				   driver.findElement(By.xpath("//*[@id=\"btnAddAttachment\"]")).click();
				   
				   //Upload Button
				   Actions act111=new Actions(driver);
				   WebElement choosebtn=  driver.findElement(By.xpath("//*[@id=\"ufile\"]"));
				   act111.moveToElement(choosebtn);
				   act111.click().perform();
				 //  driver.findElement(By.xpath("//*[@id=\"ufile\"]")).click();
				   
				    Thread.sleep(2000);
				    PhotoUpload photo=new PhotoUpload();
				    Thread.sleep(2000);
					photo.PhotoUpload("C:\\Users\\ABC\\Pictures\\Saved Pictures\\orange.jpg");
				
				   
				   Actions act1111=new Actions(driver);
				   WebElement Uploadbtn=driver.findElement(By.xpath("//*[@id=\"btnSaveAttachment\"]"));
				   act1111.moveToElement(Uploadbtn);
				   act1111.click().perform();
				   
				   System.out.println("Image Uploaded Sucessfully...");
				   
				   //---------------DOWNLOAING ATTACHMENT----------
			      
				   String cellAttachment=  driver.findElement(By.xpath("//*[@id=\"tblAttachments\"]/tbody/tr/td[2]")).getText();
				   driver.findElement(By.linkText(cellAttachment)).click();
				   
				   
	
	}

	public void search_emp() throws Exception  {
		//PIM ---> Employees List
		   driver.findElement(By.xpath("//*[@id=\"menu_pim_viewPimModule\"]/b")).click();
		   driver.findElement(By.xpath("//*[@id=\"menu_pim_viewEmployeeList\"]")).click();
		   
		 //  driver.navigate().forward();
	        driver.findElement(By.linkText("AAT")).click();  //Selected AAT User
	
		
	}

	public void openBrowser(String TestURL1) throws Exception
    {
	System.setProperty("webdriver.chrome.driver", "D://Downloads//Software Downloads//ChromeDriver 101//chromedriver.exe");
    driver=new ChromeDriver();
	driver.get(TestURL1);
		
	}

	
	

   public void login_to_app(String Username1,String Password1) throws Exception
   {
	
	
	   driver.findElement(By.id("txtUsername")).sendKeys(Username1);
	   driver.findElement(By.id("txtPassword")).sendKeys(Password1);
	   driver.findElement(By.name("Submit")).click();
	 
   }
		
 
  
public void closeBrowser()
{
		
	driver.close();
		
}
	

}

