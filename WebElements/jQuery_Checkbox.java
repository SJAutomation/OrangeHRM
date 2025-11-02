package WebElements;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class jQuery_Checkbox {
	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "D://Downloads//Software Downloads//ChromeDriver 103//chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.navigate().to("http://jqueryui.com/selectmenu/");
		String exp_opt="Fast";
		 driver.switchTo().frame(0);
		
		 driver.findElement(By.xpath("//*[@id=\"speed-button\"]/span[1]")).click(); 
		 
		 List<WebElement> allopt= driver.findElements(By.xpath("//li[@class='ui-menu-item']"));
		    
		    for(WebElement ele:allopt)
		    {
		    	String opt=ele.getText();
		    	if(opt.equals(exp_opt))
		    	{
		    		ele.click();
		    		break;
		    	}
		    	
		    }


	}
	
}
