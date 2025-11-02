package WebElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Drag_And_Drop {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "D://Downloads//Software Downloads//ChromeDriver 103//chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		
		 driver.navigate().to("https://jqueryui.com/droppable/");
		 driver.switchTo().frame(0);
		WebElement src= driver.findElement(By.xpath("//*[@id=\"draggable\"]"));
		WebElement dest= driver.findElement(By.xpath("//*[@id=\"droppable\"]"));
		
		
		 Actions act=new Actions(driver);
		act.clickAndHold(src)
		.pause(1000)
		.moveToElement(dest)
		.pause(1000)
		.release().perform();
		
	}

}
