package WebElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowHandlesOrangeHRM {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "D://Downloads//Software Downloads//ChromeDriver 103//chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://opensource-demo.orangehrmlive.com/");
		   driver.findElement(By.id("txtUsername")).sendKeys("Admin");
		   driver.findElement(By.xpath("//input[@id='txtPassword']")).sendKeys("admin123");
		   driver.findElement(By.name("Submit")).click();
		 WebElement secondwin= driver.findElement(By.xpath("//*[@id=\"footer\"]/a"));
		 secondwin.click();
		 
		 
		String parent_id=driver.getWindowHandle();

		String child_id=driver.getWindowHandle();
		
		System.out.println(parent_id);
		System.out.println(child_id);
		
		Thread.sleep(3000);
		
		String parentTitle=driver.switchTo().window(parent_id).getTitle();
		System.out.println("Parent win Title is:"+parentTitle);
		
	    String childTitle=driver.switchTo().window(child_id).getTitle();
		System.out.println("child win Title is:"+childTitle);
		
		
		
		
		

	}

}
