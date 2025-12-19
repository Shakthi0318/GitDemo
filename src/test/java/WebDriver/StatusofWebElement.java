package WebDriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class StatusofWebElement {
	
	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://demo.nopcommerce.com/register?returnUrl=%2Fregisterresult%2F1");
		
		////input[@id='small-searchterms']
		
		//isDisplayed()  isEnabled()
		
		WebElement searchStore =driver.findElement(By.xpath("//input[@id='small-searchterms']"));
		
		//searchStore.isDisplayed();
		//searchStore.isEnabled();
		
System.out.println("Display Status:"+searchStore.isDisplayed());
		
	System.out.println("Display Status:"+searchStore.isEnabled());
	
	//////input[@id='gender-male']
	
	//////input[@id='gender-female']
	
	WebElement male = driver.findElement(By.xpath("//input[@id='gender-male']"));
	
	WebElement Female = driver.findElement(By.xpath("//input[@id='gender-female']"));
	
	//isSelected used for Dropdown, radiobuttons, checkboxes
	 
	System.out.println(male.isSelected()); // false
	
	System.out.println(Female.isSelected()); // false
	 
	  male.click(); //select the male radio button
	  
	  System.out.println(male.isSelected()); // True
		
		System.out.println(Female.isSelected()); // False
		
		Female.click();
		
		  System.out.println(male.isSelected()); // False
			
			System.out.println(Female.isSelected()); // True
	  
	  
	driver.quit();
		
	}

}
