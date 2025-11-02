package LoginHRM;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Pagination_of_names {

	
	public static void main(String args[]) throws IOException
	{
	System.setProperty("webdriver.chrome.driver", "D://Downloads//Software Downloads//ChromeDriver 101//chromedriver.exe");
	WebDriver driver=new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com");
	   driver.findElement(By.id("txtUsername")).sendKeys("Admin");
	   driver.findElement(By.xpath("//input[@id='txtPassword']")).sendKeys("admin123");
	   driver.findElement(By.id("btnLogin")).click();
	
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
	
	WebElement activepage=driver.findElement(By.xpath("//a[@class='current']"));  //Active page
		System.out.println("Active Page:"+activepage.getText());
		activepage.click();
		
		String cols="//*[@id=\"resultTable\"]/thead/tr/th";
		   List<WebElement> columns= driver.findElements(By.xpath(cols));
		   //System.out.println(columns.toString());
		   
		   //No of Rows
		     String Emprows="//*[@id=\"resultTable\"]/tbody/tr/td";
		   List<WebElement> rows= driver.findElements(By.xpath(Emprows));
		 //  System.out.println(rows.toString());
		   
		//Read all rows from each page
		
		
		String path=".//Excel Files//Fetch_Employees_List.xlsx";
		
		TC3_ExcelTest exceltest2=new TC3_ExcelTest();
		
		 
			   
				 String nameEle="//*[@id=\"resultTable\"]/tbody/tr/td[3]";
				//*[@id="resultTable"]/tbody/tr[1]/td[3]/a
				 List<WebElement> namEles=driver.findElements(By.xpath(nameEle));
				 
				 List<String> name=new ArrayList<String> ();
				 
				 for(WebElement namesEle:namEles)
				 {
				 
					String rowText=namesEle.getText();
					
					 for(int i1=1;i1<=rows.size();i1++)
					   {
						   for(int j=2, k=0;j<=columns.size();j++,k++)
						   {
					 if(rowText!=null)
						 exceltest2.PutCellData(path, "Sheet6", i1, k, rowText);
					 else 
						 exceltest2.PutCellData(path, "Sheet6", i1, k, "Blank data"); 
					 
						   }
					   }
				 
				 
				 }
		     
				 
				 String nextbtnclass=driver.findElement(By.xpath("//*[@id=\"frmList_ohrmListComponent\"]/div[1]/ul/li[7]/a")).getAttribute("href");
				
				 while(!nextbtnclass.contains("submitPage(3)"))
				 {
					 driver.findElement(By.xpath("//*[@id=\"frmList_ohrmListComponent\"]/div[1]/ul/li[7]/a")).click();

					 String nameEle1="//*[@id=\"resultTable\"]/tbody/tr/td[3] ";
						//*[@id="resultTable"]/tbody/tr[1]/td[3]/a
						 List<WebElement> namEles1=driver.findElements(By.xpath(nameEle1));
						 
						 List<String> name1=new ArrayList<String> ();
						 
						 for(WebElement namesEle:namEles1)
						 {
						 
							String rowText=namesEle.getText();
							
							 for(int i1=1;i1<=rows.size();i1++)
							   {
								   for(int j=2, k=0;j<=columns.size();j++,k++)
								   {
							 if(rowText!=null)
								 exceltest2.PutCellData(path, "Sheet7", i1, k, rowText);
							 else 
								 exceltest2.PutCellData(path, "Sheet7", i1, k, "Blank data"); 
							 
								 
								 
							   }
							   nextbtnclass=driver.findElement(By.xpath("//*[@id=\"frmList_ohrmListComponent\"]/div[1]/ul/li[7]/a")).getAttribute("href");	   
						   }
				 //int pageno=p+1;
				/*	String pageno=Integer.toString(p+1);
					driver.findElement(By.xpath("//*[@id=\"frmList_ohrmListComponent\"]/div[1]/ul/li/a[text()='" + pageno +"']")).click();
						
				 */
				 
			
			
				 }
		   }
	}
}

		
		
		 	
 
