package TestNG_CrossBrowserTest;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
//import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import Utility.BrowserFactory;
import io.github.bonigarcia.wdm.WebDriverManager;

public class CrossBrowserTest {
		
	WebDriver driver;
	
	BrowserFactory bf=new BrowserFactory();
	
	CrossBrowserTest(WebDriver ldriver)
	{
		this.driver=ldriver;
	}

	@Test()
	public void login() throws Exception
	{
		
		  bf.launchURL("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		 
		// driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		  
		  bf.maximizeBrowser();
		  
		  driver.findElement(By.name("username")).sendKeys("Admin");
		  driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");
		  driver.findElement(By.xpath("//button[@type='submit']")).click();
		  
		  if(driver.getCurrentUrl().equals("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"))
		  {
			  System.out.println("Login is failed...");
		  }
		  else
		  {
			  System.out.println("Login is successfull...");
		  }
		  
		 // driver.findElement(By.xpath("//p[text()='Invalid credentials']"));
		/*  boolean status=driver.getPageSource().equalsIgnoreCase("Invalid credentials");
		  
		  if(status==true)
		  {
			  System.out.println("Login is failed....");
		  }
		  else
		  {
			  System.out.println("Login is successfull....");
		  }
		  */
	}
	

	@AfterTest()
	public void afterTest() {

		//driver.quit();
	}
		
	
	@BeforeTest
	@Parameters("browser")
	public void cross_browser_testing(String browser) throws Exception
	{
		if(browser.equalsIgnoreCase("firefox")){
			//create firefox instance
			System.setProperty("webdriver.firefox.marionette", "D://Downloads//Software Downloads//Drivers//Geckodriver//geckodriver.exe");
		//WebDriverManager.firefoxdriver().setup();
	    	driver = new FirefoxDriver();
			
			//create firefox instance
				//System.setProperty("webdriver.gecko.driver", "D://Downloads//Software Downloads//Drivers//Geckodriver//geckodriver.exe");
				//driver = new FirefoxDriver();
			}
			//Check if parameter passed as 'chrome'
			else if(browser.equalsIgnoreCase("chrome")){
				
				//set path to chromedriver.exe
				  WebDriverManager.chromedriver().setup();
				  //System.setProperty("webdriver.chrome.driver","D://Downloads//Software Downloads//Drivers//ChromeDriver 103//chromedriver.exe");
					//create chrome instance
					driver = new ChromeDriver();
			}
			 else if(browser.equalsIgnoreCase("Edge")){
					//create firefox instance
						//System.setProperty("webdriver.edge.driver", "D:\\Downloads\\Software Downloads\\Drivers\\Edge 106\\106\\msedgedriver.exe");
				  WebDriverManager.edgedriver().setup();	
				  driver = new EdgeDriver();
			  }
			 
			
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
	}

}
