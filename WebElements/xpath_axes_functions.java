package WebElements;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class xpath_axes_functions {

	public static void main(String[] args) {

		System.setProperty("webdriver.chrome.driver", "D://Downloads//Software Downloads//ChromeDriver 103//chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		// -----------------opening link in a new Tab--------------
		  driver.get("https://money.rediff.com/gainers/bse/daily/groupa");
		  
		//Self node
		  String selfnode=driver.findElement(By.xpath("//a[contains(text(),'Bajaj Electricals')]/self::a")).getText();  
		  System.out.println("Self node :"+selfnode);

		//parent node
		  String parentnode=driver.findElement(By.xpath("//a[contains(text(),'Bajaj Electricals')]/parent::td")).getText();  
		  System.out.println("Parent :"+parentnode);
		  
		  //Ancestor node
		  String ancestornode =driver.findElement(By.xpath("//a[contains(text(),'Bajaj Electricals')]/ancestor::tr/child::td")).getText();  //ancestor node
		  System.out.println("Ancestor node :"+ancestornode);
		  
		  //Child nodes
		  List<WebElement> child_eles=driver.findElements(By.xpath("//a[contains(text(),'Bajaj Electricals')]/ancestor::tr/child::td"));
		  int child_eles_size= child_eles.size();
		  System.out.println(child_eles_size);
		  
		  for(WebElement child_ele:child_eles)
		  {
			  String text=child_ele.getText();
			  System.out.println(text);
		  }
		  
		  
		  //Descendant node
		  List<WebElement> descendant_eles=driver.findElements(By.xpath("//a[contains(text(),'Bajaj Electricals')]/ancestor::tr/descendant::*"));
		  int descendant_eles_size= child_eles.size();
		  System.out.println(descendant_eles_size);
		  
		  for(WebElement descendant_ele:descendant_eles)
		  {
			  String text=descendant_ele.getText();
			  System.out.println(text);
		  }
		  
		  
		  //Following 
		  List<WebElement> following_eles=driver.findElements(By.xpath("//a[contains(text(),'Bajaj Electricals')]/ancestor::tr/following::tr"));
		  int following= following_eles.size();
		  System.out.println("Following nodes count:"+following);
		  
		  //Following-sibling
		  List<WebElement> following_siblings=driver.findElements(By.xpath("//a[contains(text(),'Bajaj Electricals')]/ancestor::tr/following-sibling::tr"));
		  int following_sibling= following_siblings.size();
		  System.out.println("Following nodes count:"+following_sibling);
		  
		  //Preceding
		  List<WebElement> preceding_nodes=driver.findElements(By.xpath("//a[contains(text(),'Bajaj Electricals')]/ancestor::tr/preceding::tr"));
		  int preceding= preceding_nodes.size();
		  System.out.println("Following nodes count:"+preceding);
		  
		  
		   //Preceding-sibling nodes
		   List<WebElement> preceding_siblings=driver.findElements(By.xpath("//a[contains(text(),'Bajaj Electricals')]/ancestor::tr/preceding-sibling::tr"));
		  int preceding_sibling= preceding_siblings.size();
		  System.out.println("Following nodes count:"+preceding_sibling);
		  
		  
		  
		  
		  
	}

}
