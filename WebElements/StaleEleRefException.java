package WebElements;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import PageObjects.EleFind2;


public class StaleEleRefException {
static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		//System.setProperty("webdriver.chrome.driver", "D://Downloads//Software Downloads//ChromeDriver 103//chromedriver.exe");
		driver=new ChromeDriver();
		driver.get("https://login.yahoo.com/");
		
		WebElement usernamebtn=driver.findElement(By.id("login-username"));
		usernamebtn.sendKeys("abc");
		Thread.sleep(2000);
		driver.navigate().refresh();
		usernamebtn.sendKeys("abc");
		
	/*	try
		{
			WebElement usernamebtn1=driver.findElement(By.id("login-username"));
			usernamebtn1.sendKeys("abc");
		}
		catch(StaleElementReferenceException e)
		{
			e.getMessage();
		}
		*/
		
		/*EleFind ele=new EleFind(driver);
		
		
		ele.EnterUsername();
		ele.EnterPWD();
		ele.LoginToAPP();
	*/
	/*	EleFind2 ele=new EleFind2(driver);

		ele.EnterUsername();
		ele.EnterPWD();
		ele.LoginToAPP();
		
		Thread.sleep(2000);
		
		driver.navigate().back();
		
		Thread.sleep(2000);
		
		ele.EnterUsername(); 
		ele.EnterPWD();
		//ele.LoginToAPP();
		
*/
	}

}
