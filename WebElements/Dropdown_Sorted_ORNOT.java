package WebElements;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown_Sorted_ORNOT {
	
	static WebDriver driver;

	public static void main(String[] args) {
		
		
		System.setProperty("webdriver.chrome.driver", "D://Downloads//Software Downloads//ChromeDriver 103//chromedriver.exe");
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/reg");
		
		WebElement monthele=driver.findElement(By.xpath("//select[@id='month']"));
		Select monthdd=new Select(monthele);
		List<WebElement> allmothoptions=monthdd.getOptions();
		
		for(WebElement opt:allmothoptions)
		{
			System.out.println(opt);
			
		}
		
		ArrayList<String> originalist=new ArrayList<String>();
		ArrayList<String> templist=new ArrayList<String>();
		
		for(WebElement opt:allmothoptions)
		{
			originalist.add(opt.getText());
			templist.add(opt.getText());
			
		}
		
		System.out.println("Before sorting OriginalList:"+originalist);
		System.out.println("Before sorting templist:"+templist);
		
		Collections.sort(templist);
		
		System.out.println("After sorting OriginalList:"+originalist);
		System.out.println("After sorting templist:"+templist);
		
		
		if(originalist==templist)
		{
			System.out.println("Dropdown is sorted already....");
		}
		else
		{

			System.out.println("Dropdown is not sorted...");
		}
		
		
		
	}

}
