package WebElements;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaticTable {

	static WebDriver driver;
	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "D://Downloads//Software Downloads//ChromeDriver 103//chromedriver.exe");
		driver=new ChromeDriver();
		driver.get("http://seleniumpractise.blogspot.com/");
	
		

		String colsxpath="//*[@id=\"customers\"]/tbody/tr/th";
		   List<WebElement> columns_ele= driver.findElements(By.xpath(colsxpath));
		   int colsize=columns_ele.size();
		

		   String rowsxpath="//*[@id=\"customers\"]/tbody/tr/td";
		   List<WebElement> row_ele= driver.findElements(By.xpath(rowsxpath));
		   int rowssize=row_ele.size();
		   
		   
		   for(int i=2;i<=rowssize;i++)
		   { 
			   String rowText = null;
		   
			   for(int j=2;j<=colsize;j++)
				  
		   
			   	{
				   String rowStr="//*[@id=\"customers\"]/tbody/tr["+i+"]/td["+j+"]";
				  List <WebElement> Ele=driver.findElements(By.xpath(rowStr));
					
				  for(WebElement eles:Ele)
				  {
					  
					  System.out.println(eles.getText());
					  break;
					
				  }
					
				 
			   	}
			   System.out.println(rowText);

		   }	

}
}
