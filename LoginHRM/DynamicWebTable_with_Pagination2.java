package LoginHRM;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import Utility.XLUtility;

public class DynamicWebTable_with_Pagination2 {
	

	public static void main(String args[]) throws IOException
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
	

	
	//int total_pages=Integer.valueOf(NoofpageText.substring(NoofpageText.indexOf("of")+1,NoofpageText.indexOf(" ")));	
	//System.out.println(total_pages);
/*	for(int i=0;i<=NoofpageText.length()+1;i++)
	{
		String gettotalpagesfromsplitstr=splitstr[i+2];
		Integer totalpages=Integer.valueOf(gettotalpagesfromsplitstr);
	    System.out.println(totalpages);
	}
	*/
	
	String gettotalpagesfromsplitstr = splitstr[2];
	System.out.println(gettotalpagesfromsplitstr);
	
	int totalpages=Integer.valueOf(gettotalpagesfromsplitstr);
	for(int p=1;p<=2;p++)
	{
		WebElement activepage=driver.findElement(By.xpath("//a[@class='current']"));  //Active page
		System.out.println("Active Page:"+activepage.getText());
		activepage.click();
		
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
		
		ArrayList<String> allrecords=new ArrayList<String> ();
		 for(int i=1;i<=rows.size();i++)
		   {
			   for(int j=2, k=0;j<=columns.size();j++,k++)
			   {
				   String rowStr="//*[@id=\"resultTable\"]/tbody/tr[" + i + "]" +  "/td" + "[" +j +"] ";
					 WebElement Ele=driver.findElement(By.xpath(rowStr));
					 String rowText=Ele.getText();
					 
					// List<String> rowText= new ArrayList<String>();
					 //rowText.add(((WebElement) Ele).getText());
					 
					 

					 if(rowText!=null)
						 exceltest2.PutCellData(path, "Sheet6", i, k, rowText);
					 else 
						 exceltest2.PutCellData(path, "Sheet6", i, k, "Blank data");
					 
					
			 
			   }
			   //Next page  
				 String pageno=Integer.toString(p+1);
					driver.findElement(By.xpath("//*[@id=\"frmList_ohrmListComponent\"]/div[1]/ul/li/a[text()='" + pageno +"']")).click();
					
					

		   }

				
			
		
		 
		
		
		/*int rows=driver.findElements(By.xpath("//*[@id=\"resultTable\"]/tbody/tr")).size(); //Get all rows from active page
		System.out.println("No of rows are:"+rows);
		

		int cols=driver.findElements(By.xpath("//*[@id=\"resultTable\"]/tbody/tr/td")).size(); //Get all rows from active page
		System.out.println("No of rows are:"+cols);
		
		//Read all rows from each page
		
		for(int r=1;r<=rows;r++)
		{
			for(int j=1;j<=cols;j++)
			{
			String JobTitle=driver.findElement(By.xpath("//*[@id=\"resultTable\"]/tbody/tr["+ r +"]/td["+j+"]")).getText();
			System.out.println("JobTitle:"+JobTitle);
		}  */
		
		//int pageno=p+1;
		
		
		 
	}  
	 
	
	}
	}

