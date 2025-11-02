package WebElements;


import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class OpenLink_In_NewTab {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", "D://Downloads//Software Downloads//ChromeDriver 103//chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		// -----------------opening link in a new Tab--------------
		  driver.get("https://www.nopcommerce.com/en/demo");
		  String newTab=Keys.chord(Keys.SHIFT,Keys.ENTER);
		  Actions act=new Actions(driver);
		 
		  WebElement loginsign=driver.findElement(By.xpath("//*[@id=\"demo-page\"]/body/div[7]/header/nav/ul/li[3]/span"));
		  loginsign.click();
		  
		 // act.moveToElement(loginsign);
		  WebElement Reglink=driver.findElement(By.xpath("//span[text()='Register']"));
		  
		  act.moveToElement(Reglink);
		  Reglink.sendKeys(newTab);
		  
	}

}
