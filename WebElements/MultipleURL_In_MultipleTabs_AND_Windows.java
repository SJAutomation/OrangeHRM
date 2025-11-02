package WebElements;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleURL_In_MultipleTabs_AND_Windows {

	public static void main(String[] args) {
		  
		
		System.setProperty("webdriver.chrome.driver", "D://Downloads//Software Downloads//ChromeDriver 101//chromedriver.exe");
		WebDriver driver=new ChromeDriver();
				// -----------------opening Different URL in diff Tab--------------
				  
				  driver.get("https://opensource-demo.orangehrmlive.com/");
				  driver.switchTo().newWindow(WindowType.TAB);  //In a new Tab
				  driver.get("https://facebook.com/");
				  
			/*	  driver.get("https://opensource-demo.orangehrmlive.com/");
				  driver.switchTo().newWindow(WindowType.WINDOW);  //In a new Tab
				  driver.get("https://facebook.com/");
				 
	*/			 
	}

}
