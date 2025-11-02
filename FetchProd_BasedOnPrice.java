

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import pageObjects.AddProducts;
import pageObjects.LoginPage;
import pageObjects.ProductsList;
import pageObjects.SearchCustomerPage;
import testBase.BaseClass;
import utilities.XLUtility;

public class FetchProd_BasedOnPrice extends BaseClass{
	
	
//	public WebDriver driver;

	@Test
	public void FetchProducts() throws Exception 
	{
		logger.info("********* starting UploadTest*************");
		
		driver.get(configPropObj.getProperty("baseURL"));
		LoginPage lp=new LoginPage(driver);
		lp.setUserName(configPropObj.getProperty("useremail"));
		lp.setPassword(configPropObj.getProperty("password"));
		lp.clickLogin();
		//driver.manage().window().maximize();
		Thread.sleep(3000);
		
		logger.info("*********Uploading Product image *************");
		
		AddProducts ap=new AddProducts(driver);
		Thread.sleep(3000);
		ap.OpenCatalogTab();
		ap.OpenProducts();
		Thread.sleep(3000);
		
		ProductsList pl=new ProductsList(driver);
		
		
		
		try
		{
			
		
		//WebElement table=driver.findElement(By.xpath("//*[@id='customers-grid']"));
			for (int i = 1; i <= pl.getNoOfRows(); i++)
			{
				for (int j=3, k=0; j<=pl.getNoOfColumns(); j++, k++)
				{
					

					String path=".//testData//Fetch_Employees_List.xlsx";
					String rowText = null;
					XLUtility xlutil=new XLUtility(path);
					
					 String rowStr="//*[@id=\"products-grid\"]//tbody/tr[" + i + "]" +  "/td[5] ";
					 List<WebElement> Eles=driver.findElements(By.xpath(rowStr));
					 for(WebElement allEle:Eles)
					 {
						 rowText= allEle.getText();
						 
						// System.out.println(rowText);
						 String prodname="//*[@id=\"products-grid\"]//tbody/tr[" + i + "]" +  "/td["+ j +"] ";
						 List<WebElement> prodEles=driver.findElements(By.xpath(rowStr));
						 for(WebElement products:prodEles)
						 {
							String ProdName= products.getText();
						 
							// System.out.println(ProdName);
						 
						 if(rowText.equals("1200"))
							 xlutil.setCellData("Sheet1", i, k, ProdName);
						 else 
							 xlutil.setCellData("Sheet1", i, k, "Blank data");
						//System.out.println(rowText);
						 }
					 }
					 
					
					 
				}
			}
		}
		catch(Exception e)
		{
			System.out.println("Exception is handled.....");
			
		}
		
		
		
	}

}
