

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.datatransfer.Transferable;
import java.awt.event.KeyEvent;
import java.io.IOException;

//import org.openqa.selenium.WebDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import pageObjects.AddProducts;
import pageObjects.LoginPage;
import testBase.BaseClass;

public class UploadProductPicture extends BaseClass {
	

	
	@DataProvider(name="Test_data")
	public static Object[][]  Authentication() 
	{
		 
		return new  Object[][]
				{
			{"Orange","C:\\Users\\ABC\\Pictures\\Saved Pictures\\orange.jpg"},
		
				};
	}
	
	@Test(dataProvider="Test_data")
	public void UploadProduct(String Prodname,String PhotoPath) throws Exception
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
			Thread.sleep(2000);
			ap.OpenCategories();
			Thread.sleep(2000);
			ap.AddNewProduct();
			Thread.sleep(2000);
			ap.GiveProductName("Fruits");
			Thread.sleep(2000);
			ap.UploadProdImage();
			
			 Thread.sleep(2000);
			   PhotoUpload(PhotoPath);
			   Thread.sleep(2000);
			   ap.SaveProduct();
			   
		}
	
	 public void PhotoUpload(String PhotoPath) throws AWTException, InterruptedException {
			
			
			StringSelection str=new StringSelection(PhotoPath);
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(str, null);
			
			Robot robot=new Robot();
			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_V);
			
			 Thread.sleep(2000);
			
			robot.keyRelease(KeyEvent.VK_CONTROL);
			robot.keyRelease(KeyEvent.VK_V);
			
			 Thread.sleep(2000);
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);
			
			Thread.sleep(3000);
			
		}
	
		
		
  

}
