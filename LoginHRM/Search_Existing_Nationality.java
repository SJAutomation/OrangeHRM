package LoginHRM;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Search_Existing_Nationality {
	
public WebDriver driver;
	
	
	String TestURL="https://opensource-demo.orangehrmlive.com";
	String Username="Admin",  Password="admin123";
	//String Natinality_Text="IndianbySH";
	String Nationality_Text_To_Search="IndianBySH";
	


	public Search_Existing_Nationality() {
		this.driver=driver;
	}



	@Test
	public void login_Test() throws Exception
	{


		//Search_Existing_Nationality sn=new Search_Existing_Nationality();
		openBrowser(TestURL);
		login_to_app(Username,Password);
		//ns.addNationality(Natinality_Text);
		search_Existing_Nationality();
		//ns.closeBrowser();
	}
	
	
	
 /* private void addNationality(String natinality_Text2) throws InterruptedException {
		
	  driver.findElement(By.xpath("//*[@id=\"menu_admin_viewAdminModule\"]/b")).click();
	  driver.findElement(By.xpath("//a[text()='Nationalities']")).click();
	  driver.findElement(By.id("btnAdd")).click();
	  driver.findElement(By.xpath("//*[@id=\"nationality_name\"]")).sendKeys(natinality_Text2);
	  Thread.sleep(2000);
	  driver.findElement(By.id("btnSave")).click();
		
	}
*/


public void openBrowser(String TestURL1) throws Exception
    {
	System.setProperty("webdriver.chrome.driver", "D://Downloads//Software Downloads//ChromeDriver 101//chromedriver.exe");
    driver=new ChromeDriver();
	driver.get(TestURL1);
		
	}

	
	

   public void login_to_app(String Username1,String Password1) throws Exception
   {
	
	
	   driver.findElement(By.id("txtUsername")).sendKeys(Username1);
	   driver.findElement(By.xpath("//input[@id='txtPassword']")).sendKeys(Password1);
	   driver.findElement(By.name("Submit")).click();
	 
   }
		
   
   public void search_Existing_Nationality() throws InterruptedException {
	    driver.findElement(By.xpath("//*[@id=\"menu_admin_viewAdminModule\"]/b")).click();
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
		   
			 String rowStr="//*[@id=\"resultTable\"]/tbody/tr[" + i + "]" +  "/td[2]" ;
			 WebElement Ele=driver.findElement(By.xpath(rowStr));
			 String rowText=Ele.getText();
			 
			 driver.findElement(By.linkText("IndianbySH"));
			 
			 
		/*	 if(rowText.equalsIgnoreCase(Nationality_Text_To_Search))
			 {
				driver.findElement(By.xpath("//*[@id=\"ohrmList_chkSelectRecord_196\"]")).click();
			 } */
			 
		   
		  
		
      }
	   driver.findElement(By.xpath("//*[@id=\"ohrmList_chkSelectRecord_199\"]")).click();
	   Thread.sleep(3000);	   
  }
			 
		   
		
      
   
 
  
public void closeBrowser()
{
		
	driver.close();
		
}





}
