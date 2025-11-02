package WebElements;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleSearch_DynamicOptions {

	public static void main(String[] args) throws InterruptedException {

		System.setProperty("webdriver.chrome.driver", "D://Downloads//Software Downloads//ChromeDriver 103//chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		// -----------------opening link in a new Tab--------------
		  driver.get("https://www.google.com/");
		  driver.findElement(By.xpath("//input[@name='q']")).sendKeys("Java");
		  Thread.sleep(3000);
		  
		  List<WebElement> options= driver.findElements(By.xpath("//ul[@class='G43f7e']/li"));
		  int optsize=options.size();
		  System.out.println("No of options:"+ optsize);
		  
		  
		  try
		  {
		  for(WebElement opt:options)
		  {
			  String optionsText=opt.getText();
			  System.out.println(optionsText);
			  
			 try
			 {
				 if(optionsText.equals("java online compiler"))
					  opt.click();
				 		break;
			 }
			 
		     catch(Exception e)
			 {
				  	 
			    
			 }
		  }
			 
		  
			  	
			  
		  }
		  catch(Exception e)
		  {
		  }
	
		//  driver.close();

		  
	}

}
