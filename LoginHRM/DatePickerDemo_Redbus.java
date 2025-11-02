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

public class DatePickerDemo_Redbus {

	WebDriver driver;
	String TestURL="https://redbus.in";
	String exp_monthtear="Aug 2022";
	String exp_date="15";
	
	
	public DatePickerDemo_Redbus()
	{
		this.driver=driver;
	}
	
	@Test
	public void hello() throws Exception
	{
		DatePickerDemo_Redbus dp=new DatePickerDemo_Redbus();

	    dp.openBrowser(TestURL);
	    dp.handle_datepicker();
		dp.closeBrowser();
	  
	    
	}
	
	
	public void handle_datepicker() throws Exception  {
		
		driver.findElement(By.xpath("//*[@id=\"onward_cal\"]")).click();
		Thread.sleep(2000);
		
		
		while(true)
		{
			
		String monthyear=driver.findElement(By.xpath("//*[@id=\"rb-calendar_onward_cal\"]/table/tbody/tr[1]/td[2]")).getText();
		if(monthyear.equalsIgnoreCase(exp_monthtear))
			{
			break;
			}
		else
			{
			driver.findElement(By.xpath("//*[@id=\"rb-calendar_onward_cal\"]/table/tbody/tr[1]/td[3]/button")).click();
			}
		}
		driver.findElement(By.xpath("//*[@id=\"rb-calendar_onward_cal\"]/table/tbody/tr/td[text()='"+ exp_date+"']")).click();
	}


	
	public void openBrowser(String TestURL1) throws Exception
    {
	System.setProperty("webdriver.chrome.driver", "D://Downloads//Software Downloads//ChromeDriver 103//chromedriver.exe");
    driver=new ChromeDriver();
	driver.get(TestURL1);
		
	}

	
 
  
public void closeBrowser()
{
		
	driver.close();
		
}
	

}

