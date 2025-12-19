package practicePrograms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class amzn {
	
	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.amazon.in.");
		driver.manage().window().maximize();
		
		WebElement s = driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
		s.sendKeys("iPhone XR (64GB) - Yellow.");
		
		WebElement c = driver.findElement(By.xpath("//input[@id='nav-search-submit-button']"));
				c.click();
		
	}

}
