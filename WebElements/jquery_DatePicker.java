package WebElements;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class jquery_DatePicker {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "D://Downloads//Software Downloads//ChromeDriver 103//chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.navigate().to("https://jqueryui.com/datepicker/");
		 driver.switchTo().frame(0);
		
		 driver.findElement(By.xpath("//*[@id=\"datepicker\"]")).click();   //DatePicker inbox
		String exp_monthyear="August 2022";
		String exp_date="12";
		
		
		while(true)
		{
			
			String monthyear=driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/div")).getText();
			
		if(monthyear.equalsIgnoreCase(exp_monthyear))
			{
			break;
			}
		else
			{
			driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/a[2]")).click();
	    	
	    	 List<WebElement> alldates= driver.findElements(By.xpath("//*[@id=\"ui-datepicker-div\"]/table/tbody/tr/td/a"));
			    
			    for(WebElement ele:alldates)
			    {
			    	String dt=ele.getText();
			    	if(dt.equals(exp_date))
			    	{
			    		ele.click();
			    		break;
			    	}
			    	
			    }
	    	
		}
		}

		

			
				
		

	}

}
