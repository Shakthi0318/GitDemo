package WebDriver;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class findElementVsfindElements {
	
	public static void main(String[] args) {
		
		 WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://demo.nopcommerce.com/registerresult/1");
		
		//findelemet() ---> single webelement
		// Scenario 1
	//WebElement	searchbox = driver.findElement(By.xpath("//input[@id='small-searchterms']"));
	//searchbox.sendKeys("shakthi");
	
	//Scenario 2
	
//	WebElement searchbox1 = driver.findElement(By.xpath("//body/div[6]/div[4]//a"));
	//System.out.println(searchbox1.getText());
	
	//Scenario 3
	//WebElement x= driver.findElement(By.xpath("//button[contains(text(),'login')]"));
	
	//findElements ----> Returns multiple webelements 
	 
	List<WebElement> y=driver.findElements(By.xpath("//body/div[6]/div[4]/div[1]//a"));
	System.out.println(y.size());
	
	for(WebElement a:y)
	{
		System.out.println(a.getText());
	}
	


}
}

