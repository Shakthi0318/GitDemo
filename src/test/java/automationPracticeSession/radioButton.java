package automationPracticeSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

import io.github.bonigarcia.wdm.WebDriverManager;

public class radioButton {
	
	
	

	@Test
	public void lauchBrowser()
	{
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://demo.nopcommerce.com/register?returnUrl=%2Fregisterresult%2F1");
		driver.manage().window().maximize();
		
		WebElement r = driver.findElement(By.xpath("//input[@id='gender-male']"));
		System.out.println(r.isSelected());
		r.click();
		
		
	}


	
	
	
}
