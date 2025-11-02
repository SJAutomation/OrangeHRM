package LoginHRM;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Delete_nationality {

public WebDriver driver;
	
	
	String TestURL="https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
	String Username="Admin",  Password="admin123";
	//String Natinality_Text="IndianbySH";
	String Nationality_Text_To_Search="IndianBySH";
	


	public Delete_nationality() {
		this.driver=driver;
	}



	@Test
	public void login_Test() throws Exception
	{


		
		Static_Methods_With_Parameters.login_Test();
		search_Existing_Nationality(Nationality_Text_To_Search);
		delete_Existing_Nationality();
		//ns.closeBrowser();
	}
	
	
	
 public void addNationality(String natinality_Text2) throws InterruptedException {
		
	  driver.findElement(By.xpath("//*[@id=\"menu_admin_viewAdminModule\"]/b")).click();
	  driver.findElement(By.xpath("//a[text()='Nationalities']")).click();
	  driver.findElement(By.id("btnAdd")).click();
	  driver.findElement(By.xpath("//*[@id=\"nationality_name\"]")).sendKeys(natinality_Text2);
	  Thread.sleep(2000);
	  driver.findElement(By.id("btnSave")).click();
		
	}



public void openBrowser(String TestURL1) throws Exception
    {
	System.setProperty("webdriver.chrome.driver", ".\\Drivers\\chromedriver.exe");
    driver=new ChromeDriver();
	driver.get(TestURL1);
		
	}

	
	

   public void login_to_app(String Username1,String Password1) throws Exception
   {
	

		//driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	  driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
	  driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");
	  driver.findElement(By.xpath("//button[@type='submit']")).click();
		  
   }
	
		
  
   public void search_Existing_Nationality(String Nationality_Text_To_Search) {
	    driver.findElement(By.xpath("//span[text()='Admin']")).click();
		  driver.findElement(By.xpath("//a[text()='Nationalities']")).click();
	   
	   
	   String EmpColumns="//*[@id=\"resultTable\"]/thead/tr/th";
	   List<WebElement> columns= driver.findElements(By.xpath(EmpColumns));
	   //System.out.println(columns);
	   
	   //No of Rows
	     String EmpRows="//*[@id=\"resultTable\"]/tbody/tr/td[2]";
	   List<WebElement> rows= driver.findElements(By.xpath(EmpRows));
	  // System.out.println(rows);
	   
	   for(int i=1;i<=rows.size();i++)
	   {
		   for(int j=2;j<=columns.size();j++)
		   {
			 String rowStr="//*[@id=\"resultTable\"]/tbody/tr[" + i + "]" +  "/td" + "[" +j +"] ";
			 WebElement Ele=driver.findElement(By.xpath(rowStr));
			 String rowText=Ele.getText();
			 
			 if(rowText.equalsIgnoreCase(Nationality_Text_To_Search))
			 {
				driver.findElement(By.xpath("//*[@id=\"ohrmList_chkSelectRecord_199\"]")).click();
			 }
			 
		   }
		
       }
   }
 
   
   public void delete_Existing_Nationality() {
	   
	   search_Existing_Nationality(Nationality_Text_To_Search);
	   
	    driver.findElement(By.xpath("//*[@id=\"btnDelete\"]")).click();
		
		driver.findElement(By.xpath("//*[@id=\"dialogDeleteBtn\"]")).click();
		
		System.out.println("Record has been deleted successfully....");
	}
		

  
public void closeBrowser()
{
		
	driver.close();
		
}
	


}
