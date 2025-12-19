package WebDriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Webdriver {
	
	public WebDriver driver;
	
	public void setup()
	{
		WebDriverManager.chromedriver().setup();
	
		driver = new ChromeDriver();
		driver.get("http://localhost/opencart/upload/");
		
	}
	
	public void xpath()
	{
	WebElement s =	driver.findElement(By.xpath("//input[@placeholder='Search']"));
			s.sendKeys("mac");
			
	WebElement c= driver.findElement(By.xpath("//i[@class='fa fa-search']"));
			c.click();
	}
	
	public static void main(String[] args) {
		
		Webdriver d = new Webdriver();
		d.setup();
		d.xpath();
	}

	
}