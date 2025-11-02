package WebElements;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Popups {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "D://Downloads//Software Downloads//ChromeDriver 103//chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		
		driver.navigate().to("https://demoqa.com/alerts");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		WebElement promtbtn=driver.findElement(By.xpath("//*[@id=\"promtButton\"]"));
		Thread.sleep(3000);
		JavascriptExecutor js=( JavascriptExecutor) driver;
		js.executeScript("arguments[0].click()", promtbtn);
		Alert ale=driver.switchTo().alert();
		
		String textalert=ale.getText();
		
		System.out.println(textalert);
		//Thread.sleep(3000);
		ale.sendKeys("Welcome to Selenium");
		Thread.sleep(1000);
		ale.accept();
		String enterdtxt=driver.findElement(By.xpath("//span[@id='promptResult']")).getText();
		System.out.println("--"+ enterdtxt);
		//driver.close();

	}

}
