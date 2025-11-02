package LoginHRM;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Pagination {
	
	@Test
	public void pagiantion_with_for() throws IOException
	{
		System.setProperty("webdriver.chrome.driver", "D://Downloads//Software Downloads//ChromeDriver 101//chromedriver.exe");
		WebDriver driver=new ChromeDriver();
			driver.get("https://opensource-demo.orangehrmlive.com/");
		   driver.findElement(By.id("txtUsername")).sendKeys("Admin");
		   driver.findElement(By.xpath("//input[@id='txtPassword']")).sendKeys("admin123");
		   driver.findElement(By.name("Submit")).click();
		
		   //PIM ---> Employees List
		   driver.findElement(By.xpath("//*[@id=\"menu_pim_viewPimModule\"]/b")).click();
		   driver.findElement(By.xpath("//*[@id=\"menu_pim_viewEmployeeList\"]")).click();
		  
		   //Last Button
		   //driver.findElement(By.xpath("//*[@id=\"frmList_ohrmListComponent\"]/div[5]/ul/li[7]/a")).click();
		   
		 //Total no of pages in table
		String NoofpageText=driver.findElement(By.xpath("//*[@id=\"frmList_ohrmListComponent\"]/div[5]/ul/li[1]")).getText();
		System.out.println(NoofpageText);
		String[] splitstr=NoofpageText.split(" ");
		
		String gettotalpagesfromsplitstr = splitstr[2];
		System.out.println(gettotalpagesfromsplitstr);
		
		int totalpages=Integer.valueOf(gettotalpagesfromsplitstr);  
		
		for(int p=1;p<=totalpages;p++)
		{
			List<WebElement> noofpages=driver.findElements(By.xpath("//*[@id=\"frmList_ohrmListComponent\"]/div[1]/ul/li[4]/a"));
			
			List<String> allrecordsintable=new ArrayList<String> ();
			
 			
			String cols="//*[@id=\"resultTable\"]/thead/tr/th";
			   List<WebElement> columns= driver.findElements(By.xpath(cols));
			   //System.out.println(columns);
			   
			   //No of Rows
			     String Emprows="//*[@id=\"resultTable\"]/tbody/tr/td";
			   List<WebElement> rows= driver.findElements(By.xpath(Emprows));
			  // System.out.println(rows);
			//Read all rows from each page
			
			String path=".//Excel Files//Fetch_Employees_List.xlsx";
			
			TC3_ExcelTest exceltest2=new TC3_ExcelTest();
			
			//*[@id=\"resultTable\"]/tbody/tr[2]/td[1]"
			   
			   String firstPart="//*[@id=\"resultTable\"]/tbody/tr[";
			   String secondPart="]/td[";
			   String thirdpart="]";
			
			 for(int i=1;i<=rows.size();i++)
			   {
				   for(int j=2, k=0;j<=columns.size();j++,k++)
				   {
					   
					   String Finalpart=firstPart + i+  secondPart+ j +thirdpart;
					 
					// String rowStr="//*[@id=\"resultTable\"]/tbody/tr[" + i + "]" +  "/td" + "[" +j +"] ";
					 WebElement Ele=driver.findElement(By.xpath(Finalpart));
					 String rowText=Ele.getText();
					 
					// System.out.println(rowText+ " | ");
					 
					 if(rowText!=null)
						 exceltest2.PutCellData(".//Excel Files//Fetch_Employees_List.xlsx", "Sheet7", i, k, rowText);
					 else 
						 exceltest2.PutCellData(".//Excel Files//Fetch_Employees_List.xlsx", "Sheet7", i, k, "Blank data");
				   }
				 //  System.out.println();
				   
						 
			   }
			 String pageno=Integer.toString(p+1);
				driver.findElement(By.xpath("//*[@id=\"frmList_ohrmListComponent\"]/div[1]/ul/li/a[text()='" + pageno +"']")).click();
				
			    
			  
			
				
		}
	}  


}