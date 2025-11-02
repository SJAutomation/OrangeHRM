package WebElements;




	import java.util.List;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;

	public class Checkbox_Selection_By_choice {
		static WebDriver driver;

		public static void main(String[] args) {
			
			
			System.setProperty("webdriver.chrome.driver", "D://Downloads//Software Downloads//ChromeDriver 103//chromedriver.exe");
			driver=new ChromeDriver();
			driver.get("http://itera-qa.azurewebsites.net/home/automation");
			
			
			//Specific checkbox
			//driver.findElement(By.xpath("//input[@id='monday']")).click();
			
			
			//select all cheboxes
			
			List<WebElement> allcheckboxes=driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));
			/*
			for(int i=0;i<allcheckboxes.size();i++)
			{
				allcheckboxes.get(i).click();
			}
			/*for(WebElement chbox:allcheckboxes)
			{
				chbox.click();
			}
			*/
			
			//select by choice
			List<WebElement> allcheckboxes1=driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));
			
			for(WebElement chbox:allcheckboxes1)
			{
				String dayName=chbox.getAttribute("id");
				if (dayName.equalsIgnoreCase("Monday") || dayName.equalsIgnoreCase("Tuesday"))
				{
					chbox.click();
				}
			}
			
			
			//select last N checkboxes
			
			int chboxsize=allcheckboxes.size();
			
			for(int i=chboxsize-2;i<chboxsize;i++)
			{
				allcheckboxes.get(i).click();
			}
			
			
			
			
			

			//select first N checkboxes
			
			int chboxsize1=allcheckboxes.size();
			
			for(int i=0;i<chboxsize1;i++)
			{
				if(i<2)
				allcheckboxes.get(i).click();
			}
			
			
		}

	}


