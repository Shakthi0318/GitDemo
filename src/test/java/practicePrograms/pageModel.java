package practicePrograms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class pageModel {
	

	public WebDriver driver;
/*	public void page(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}*/

	@Test
	public void setup()
	{
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		WebElement m = driver.findElement(By.xpath("//input[@id='male']"));
		m.click();
		System.out.println(m.isSelected());
		
	}
	
	
}
