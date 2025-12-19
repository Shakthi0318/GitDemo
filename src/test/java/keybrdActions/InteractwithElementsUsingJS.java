package keybrdActions;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class InteractwithElementsUsingJS {

	public static void main(String[] args) {


		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		driver.switchTo().frame(0);
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		
	
		
	WebElement inputbox =	driver.findElement(By.id("name"));
		
		js.executeScript("arguments[0].setAttribute(value,'shakthi')",inputbox);
		
		WebElement radio =driver.findElement(By.xpath("//input[@id='male']"));
		js.executeScript("arguments[0].click();", radio);
	
		
		
		
		
	}

}
