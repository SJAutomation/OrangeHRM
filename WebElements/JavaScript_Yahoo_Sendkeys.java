package WebElements;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class JavaScript_Yahoo_Sendkeys {
	
	static WebDriver driver;

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "D://Downloads//Software Downloads//ChromeDriver 103//chromedriver.exe");
		driver=new ChromeDriver();
		driver.get("https://login.yahoo.com/");
		WebElement usernamebtn=driver.findElement(By.id("login-username"));
		//driver.findElement(By.id("persistent")).click();  //ElemnentNotnteractable exception
		WebElement signbtn=driver.findElement(By.xpath("//*[@id=\"login-username-form\"]/div[3]/div[1]/span/label"));
		
		//signbtn.click();
		
		JavascriptExecutor js=(JavascriptExecutor) driver ;
		//js.executeScript("arguments[0].value='Admin'",usernamebtn );
		js.executeScript("arguments[0].value=arguments[1]",usernamebtn,"Admin" );
		
		
		
		//ElemnentNotnteractable exception
		
		/*Actions act=new Actions(driver);
		Action  findclickele=act.moveToElement(signbtn).click().build();
		findclickele.perform();  */
		
		//JavascriptExecutor js1=(JavascriptExecutor) driver ;
		js.executeScript("arguments[0].click()", signbtn);
		//driver.close();  
		
		
		
	}

}
