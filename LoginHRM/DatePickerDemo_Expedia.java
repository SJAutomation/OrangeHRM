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

public class DatePickerDemo_Expedia {

	WebDriver driver;
	String TestURL="https://www.expedia.ca/";
	String exp_monthtear="August 2022";
	String exp_date="15";
	
	
	public DatePickerDemo_Expedia()
	{
		this.driver=driver;
	}
	
	@Test
	public void hello() throws Exception
	{
		DatePickerDemo_Expedia dp=new DatePickerDemo_Expedia();

	    dp.openBrowser(TestURL);
	    dp.handle_datepicker();
		
	    
	    
	}
	
	
	public void handle_datepicker() throws Exception  {
		
		driver.findElement(By.xpath("//*[@id=\"d1-btn\"]")).click();
		Thread.sleep(2000);
		
		
		while(true)
		{
			
		String monthyear=driver.findElement(By.xpath("//*[@id=\"wizard-hotel-pwa-v2-1\"]/div[2]/div[2]/div/div/div[1]/div/div[2]/div/div[2]/div[1]")).getText();
		if(monthyear.equalsIgnoreCase(exp_monthtear))
			{
			break;
			}
		else
			{
			driver.findElement(By.cssSelector("#wizard-hotel-pwa-v2-1 > div.uitk-layout-grid.uitk-layout-grid-gap-three.uitk-layout-grid-columns-small-2.uitk-layout-grid-columns-large-12.all-t-margin-three > div.uitk-layout-grid-item.uitk-layout-grid-item-columnspan.uitk-layout-grid-item-columnspan-small-2.uitk-layout-grid-item-columnspan-large-5 > div > div > div:nth-child(1) > div > div.uitk-date-picker-menu-container.uitk-date-picker-menu-container-double.uitk-menu-container.uitk-menu-open.uitk-menu-pos-left.uitk-menu-container-autoposition.uitk-menu-container-text-nowrap > div > div.uitk-calendar > div.uitk-layout-flex.uitk-layout-flex-justify-content-space-between.uitk-date-picker-menu-pagination-container > button:nth-child(2)")).click();
			}
	    	driver.findElement(By.xpath("//*[@id=\"wizard-hotel-pwa-v2-1\"]/div[2]/div[2]/div/div/div[1]/div/div[2]/div/div[2]/div[2]/div[2]/table/tbody/tr[3]/td[text()='"+exp_date+"']/button")).click();
		}
		
	/*	List<WebElement> alldates=driver.findElements(By.xpath("/html/body/div[1]/div[1]/div/div[2]/div[2]/div[1]/div[4]/div[1]/div/div/div/div/div/div/div[1]/div/form/div[2]/div[2]/div/div/div[1]/div/div[2]/div/div[2]/div[2]/div[1]/table/tbody/tr/td/button"));
		
		for(WebElement ele:alldates)
		{
			String dateText=ele.getText();
			
			if(dateText.equals(exp_date))
			{
				ele.click();
				break;
				
			}
			//System.out.println(dateText);
		}
		driver.findElement(By.xpath("//button[@class='uitk-button uitk-button-medium uitk-button-has-text uitk-button-primary uitk-layout-flex-item uitk-layout-flex-item-flex-shrink-0 dialog-done']")).click();
	*/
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

