package WebDriver;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class HandleLinks {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver  = new ChromeDriver();
		
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		
		//driver.findElement(By.linkText("Today's Deals")).click();
		// driver.findElement(By.partialLinkText("Deals")).click();
		
		// capturing all the links 
		
	List<WebElement>  l= driver.findElements(By.tagName("a"));
	//System.out.println(l.size());
	
//	Normal for loop //
	
/*	for(int i=0; i<l.size();i++)
	{
		System.out.println(l.get(i).getText());
		System.out.println(l.get(i).getAttribute("href"));
		
	}
*/	
	for(WebElement x:l)
	{
		System.out.println(x.getText());
		System.out.println(x.getAttribute("href"));
	}
		
		
	}
	


}
