

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import pageObjects.AddcustomerPage;
import pageObjects.LoginPage;
import pageObjects.SearchCustomerPage;
import testBase.BaseClass;
import utilities.XLUtility;

public class TC_FetchCustomersList extends BaseClass {
	
	@Test
	public void FetchAllCustomers() throws InterruptedException, IOException
	{
		
	logger.info("********* starting TC_FetchCustomersTest *************");
	
	driver.get(configPropObj.getProperty("baseURL"));
	
	LoginPage lp=new LoginPage(driver);
	lp.setUserName(configPropObj.getProperty("useremail"));
	lp.setPassword(configPropObj.getProperty("password"));
	lp.clickLogin();
	Thread.sleep(3000);
	
	
	logger.info("*********Clicking on customer Menu*************");
	
	AddcustomerPage addcust=new AddcustomerPage(driver);
	
	addcust.clickOnCustomersMenu();
	addcust.clickOnCustomersMenuItem();
	
	logger.info("*********Fetching all customers *************");
	
	SearchCustomerPage searchCust=new SearchCustomerPage(driver);
	searchCust.fetchallCustomers();
	
	
	try
	{
		
	
	//WebElement table=driver.findElement(By.xpath("//*[@id='customers-grid']"));
		for (int i = 1; i <= searchCust.getNoOfRows(); i++)
		{
			for (int j=2, k=0; j<=searchCust.getNoOfColumns(); j++, k++)
			{
				

				String path=".//testData//Fetch_Employees_List.xlsx";
				String rowText = null;
				XLUtility xlutil=new XLUtility(path);
				
				 String rowStr="//*[@id=\"customers-grid\"]/tbody/tr[" + i + "]" +  "/td" + "[" +j +"] ";
				
				 List<WebElement> Eles=driver.findElements(By.xpath(rowStr));
				 for(WebElement allEle:Eles)
				 {
					rowText= allEle.getText();
				 }
				 
				 System.out.println(rowText+'\n');
				 if(rowText!=null)
					 xlutil.PutCellData(path, "Sheet1", i, k, rowText);
				 else 
					 xlutil.PutCellData(path, "Sheet1", i, k, "Blank data");
				 
			}
		}
	}
	catch(Exception e)
	{
		System.out.println("Exception is handled.....");
		
	}
	
	logger.info("********* Finished TC_FetchCustomersTest *************");

	}
	
	
}



