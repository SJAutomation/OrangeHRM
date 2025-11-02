package LoginHRM;

import java.awt.AWTException;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class DatePickerDemo {

	WebDriver driver;
	String TestURL="https://opensource-demo.orangehrmlive.com";
	String Username="Admin",  Password="admin123";
	
	
	public DatePickerDemo()
	{
		this.driver=driver;
	}
	
	@Test
	public void hello() throws Exception
	{
		DatePickerDemo dp=new DatePickerDemo();

	    dp.openBrowser(TestURL);
		dp.login_to_app(Username,Password);
		dp.search_emp();
	    dp.make_changes();
	           
	    
	    
	}
	
	public void make_changes() throws InterruptedException, AWTException {
		//emp name
		   //Actions act11=new Actions(driver);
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
			
			  dob.click();
	
		/*   dob.clear();
		   
			  act1.doubleClick(dob);
			  act1.sendKeys("2015-05-16").perform();
			  act1.sendKeys(Keys.ENTER).perform();  */
		    
		    
		    
		    //String exp_year="2022";
		    //String exp_month="June";
		     String exp_date="7";
		    
		     //Month & year Selection
		    Select monthdd=new Select(driver.findElement(By.xpath("//select[@class='ui-datepicker-month']")));
		    monthdd.selectByVisibleText("May");
		    
		    Select yeardd=new Select(driver.findElement(By.xpath("//select[@class='ui-datepicker-year']")));
		    yeardd.selectByVisibleText("2022");
		    
		    
		    //Date Selection
		    List<WebElement> alldates= driver.findElements(By.xpath("//*[@id=\"ui-datepicker-div\"]//td"));
		    
		    for(WebElement ele:alldates)
		    {
		    	String dt=ele.getText();
		    	if(dt.equals(exp_date))
		    	{
		    		ele.click();
		    		break;
		    	}
		    	
		    }
			  
			   Actions act11=new Actions(driver);
			    WebElement Savebtn=  driver.findElement(By.xpath("//*[@id=\"btnSave\"]"));
			    //Savebtn.getAttribute(value);
				   
				   act11.moveToElement(Savebtn);
				   act11.click().perform();     
				   
				   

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

