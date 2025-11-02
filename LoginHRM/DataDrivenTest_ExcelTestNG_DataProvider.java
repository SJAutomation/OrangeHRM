package LoginHRM;

import java.io.IOException;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Utility.XLUtility;

public class DataDrivenTest_ExcelTestNG_DataProvider {
	
	
	
	 public  WebDriver driver;


	
	
	@BeforeTest
	public void setup() throws Exception
	{

		 ChromeOptions opt=new ChromeOptions();
		opt.addArguments("--remote-allow-origins=*");

		//System.setProperty("webdriver.chrome.driver", "D:\\Downloads\\Software Downloads\\Drivers\\ChromeDriver 114\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.manage().timeouts().getPageLoadTimeout();
		Duration.ofSeconds(5);
		driver.manage().window().maximize();
		
	}
	
	
	
	
	@Test(dataProvider="LoginData2",dataProviderClass = DataDrivenTest_ExcelTestNG_DataProvider.class)
	public void loginTest(String user,String pwd,String exp) throws IOException, Exception
	{
		// WebDriverWait wait = new WebDriverWait (driver, 40);

		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(3000);
		
		  String exp_title="OrangeHRM";
		  String act_title= driver.getTitle();
		  
		  //Positive Testing
		  if(exp.equalsIgnoreCase("Valid"))
		  {
			  if(exp_title.equalsIgnoreCase(act_title))
			  {
				 /* Actions act=new Actions(driver);
				 				  act.moveToElement(Welcome).click();*/
				 // wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.partialLinkText("Welcome")))).click();
				  //WebElement Welcome= driver.findElement(By.xpath("//*[@id=\"welcome\"]"));

				 // JavascriptExecutor js=(JavascriptExecutor) driver;
				  //js.executeScript("arguments[0].click();",Welcome);
				  //WebElement Welcome= driver.findElement(By.xpath("//*[@id=\"welcome\"]"));
				  //wait.until(ExpectedConditions.elementToBeClickable(Welcome)).click();
				  Assert.assertTrue(true);
				  
			  }
			  else
			  
				  Assert.assertTrue(false);
			  
				
		  }
		  // //Negative Testing
		  else if(exp.equalsIgnoreCase("Invalid"))
		  {
			  if(exp_title.equalsIgnoreCase(act_title))
			  	{
				  
				/*  WebElement Welcome= driver.findElement(By.xpath("//*[@id=\"welcome\"]"));

				  JavascriptExecutor js=(JavascriptExecutor) driver;
				  js.executeScript("arguments[0].click();",Welcome);
				  */
				 
				 
				  //WebElement Welcome= driver.findElement(By.xpath("//*[@id=\"welcome\"]"));
				 // wait.until(ExpectedConditions.elementToBeClickable(Welcome)).click();
				Assert.assertTrue(false);
			  	}
			  else
			  {
			  Assert.assertTrue(true);
			  }
			
		  }
	}
	  



	@DataProvider(name="LoginData2")
	public String[][] getData() throws IOException
	{
		/*Object  loginData[][]=
			{
					{"Admin","admin123","Valid"},
					{"admin","adm","Invalid"},
					{"adm","admin123","Invalid"},
					{"admin12","admin1234","Invalid"},
					
			};
		return loginData;*/
		String path=".\\Excel Files\\User_Login_input.xlsx";
		XLUtility xlutil=new XLUtility(path);
	
		int totalrows=xlutil.getRowCount("Sheet4");
		int totalcols=xlutil.getCellCount("Sheet4", 2);
		
		
		String loginData[][]=new String[totalrows][totalcols];
		
		for(int i=1;i<=totalrows;i++)
		{
			for(int j=0;j<totalcols;j++)
			{
				loginData[i-1][j]=xlutil.getCellData("Sheet4", i, j);
				
				
				String path1=".\\Excel Files\\User_Login_input.xlsx";
				XLUtility xlutil1=new XLUtility(path1);
			
				int totalrows1=xlutil1.getRowCount("Sheet4");
				int totalcols1=xlutil1.getCellCount("Sheet4", 2);
			     for(int i1=1;i1<=totalrows1;i1++)
			     {
			    	 String ValidationText=xlutil1.getCellData("Sheet4", i1, j);
			    	 if(ValidationText.equalsIgnoreCase("Admin") && ValidationText.equalsIgnoreCase("admin123"))
			    	 {
			    		 xlutil1.setCellData("Sheet4", i1, 3, "Login Successful!");
			    	 }
			    	 else
			    	 {
			    		 xlutil1.setCellData("Sheet4", i1, 3, "Login failed!");
			    	 }
			    	 
			     }
			}
			
		}
		return loginData;
	}




@AfterTest
public void tearDown()
{
	driver.close();
}
}
	
