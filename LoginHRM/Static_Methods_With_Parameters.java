package LoginHRM;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Static_Methods_With_Parameters {
	
	static WebDriver driver;
	
	
	static String TestURL="https://opensource-demo.orangehrmlive.com";
	static String Username="Admin";


	static String Password="admin123";
	
	
	


	public Static_Methods_With_Parameters() {
		this.driver=driver;
	}



	@Test
	static void login_Test() throws Exception
	{
		
		//Static_Methods_With_Parameters ns=new Static_Methods_With_Parameters();
		openBrowser(TestURL);
		login_to_app(Username,Password);
		//closeBrowser();
	}
	
	
	
  static void openBrowser(String TestURL1) throws Exception
    {
	System.setProperty("webdriver.chrome.driver", ".//Drivers//chromedriver.exe");
    driver=new ChromeDriver();
	driver.get(TestURL1);
		
	}

	
	

   static void login_to_app(String Username1,String Password1) throws Exception
   {
	
	
	   driver.findElement(By.id("txtUsername")).sendKeys(Username1);
	   driver.findElement(By.xpath("//input[@id='txtPassword']")).sendKeys(Password1);
	   driver.findElement(By.name("Submit")).click();
	 
   }
		
 
  
static void closeBrowser()
{
		
	driver.close();
		
}
	

}
