package WebElements;

import java.time.Duration;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Scroll_JavaScript {

	
	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
	

		
		System.setProperty("webdriver.chrome.driver", "D://Downloads//Software Downloads//ChromeDriver 103//chromedriver.exe");
		driver=new ChromeDriver();
		
		//-----------------Implicit Wait---------------
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://amazon.in");
		
		
		WebElement compicon=driver.findElement(By.xpath("//a[text()='Facebook']"));
		
		//-----------------Explicit Wait---------------
		WebDriverWait w=new WebDriverWait(driver, 25);
		w.until(ExpectedConditions.visibilityOf(compicon));
		
		//-----------------Fluent Wait---------------
		/*FluentWait f=new FluentWait(f)
				.withTimeout(Duration.ofSeconds(20))
				.pollingEvery(Duration.ofSeconds(2))
				.ignoring(NoSuchElementException.class);
		
		//Thread.sleep(2000);
		
		
	
		
		JavascriptExecutor js1=(JavascriptExecutor) driver ;
		js1.executeScript("arguments[0].scrollIntoView()", compicon); 
		js1.executeScript("arguments[0].click()", compicon); //till webEle
		*/
		JavascriptExecutor js2=(JavascriptExecutor) driver ;
		js2.executeScript("window.scrollTo(0,document.body.scrollHeight)");  //by pixel
		Thread.sleep(2000);
		//JavascriptExecutor js=(JavascriptExecutor) driver ;
		//js.executeScript("scroll(0,-500)");  //by pixel
	
		//driver.quit();
	}

}
