package IntPract;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class launchDriver {

	public static void main(String[] args) {
		
	//	WebDriverManager.chromedriver().setup();
		
		//ChromeOptions option = new ChromeOptions();
		
	//	option.addArguments("--remote-allow-origins=*");
		
	
	System.setProperty("webdriver.chrome.driver", "C:\\Users\\Shakthi\\OneDrive - PQube Business Solutions Pvt. Ltd\\Desktop\\Automation\\Drivers\\chromedriver.exe");	
	WebDriver driver = new ChromeDriver();	
	driver.get("https://qa.greenheckparts.com/");
	WebElement s =	driver.findElement(By.xpath("//input[@id='EmailAddress']"));
	s.sendKeys("qarepuser3@outlook.com");
	driver.findElement(By.xpath("//button[@value='next']")).click();
	WebElement p = driver.findElement(By.xpath("//input[@id='Password']"));
	p.sendKeys("Repuser333");
	driver.findElement(By.xpath("//button[contains(text(),'Login')]")).click();
	System.out.println(driver.getTitle());

	
	
	}

	

}
