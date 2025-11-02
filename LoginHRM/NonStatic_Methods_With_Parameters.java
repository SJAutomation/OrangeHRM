package LoginHRM;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class NonStatic_Methods_With_Parameters {
	
	public WebDriver driver;
	
	
	String TestURL="https://opensource-demo.orangehrmlive.com";
	String Username="Admin",  Password="admin123";
	String Natinality_Text="IndianbySH";
	
	


	public NonStatic_Methods_With_Parameters() {
		this.driver=driver;
	}



	@Test
	public void login_Test() throws Exception
	{
		
		/*NonStatic_Methods_With_Parameters ns=new NonStatic_Methods_With_Parameters();
		ns.openBrowser(TestURL);
		ns.login_to_app(Username,Password);
		ns.addNationality(Natinality_Text);
		//OR//
*/
		openBrowser(TestURL);
		login_to_app(Username,Password);
		//addNationality(Natinality_Text);
		//ns.closeBrowser();
	}
	
	
	
  public void addNationality(String natinality_Text2) throws InterruptedException {
		
	  driver.findElement(By.xpath("//*[@id=\"menu_admin_viewAdminModule\"]/b")).click();
	  driver.findElement(By.xpath("//a[text()='Nationalities']")).click();
	  driver.findElement(By.id("btnAdd")).click();
	  driver.findElement(By.xpath("//*[@id=\"nationality_name\"]")).sendKeys(natinality_Text2);
	  Thread.sleep(2000);
	  driver.findElement(By.id("btnSave")).click();
		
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
	   driver.findElement(By.xpath("//input[@id='txtPassword']")).sendKeys(Password1);
	   driver.findElement(By.name("Submit")).click();
	 
   }
		
 
  
public void closeBrowser()
{
		
	driver.close();
		
}








}
