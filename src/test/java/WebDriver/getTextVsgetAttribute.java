package WebDriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class getTextVsgetAttribute {

	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
	
		driver.get("https://admin-demo.nopcommerce.com/login?ReturnUrl=%2Fadmin%2F");
		
		WebElement Ema=driver.findElement(By.id("Email"));
		
		//Ema.clear();
		
		// Ema.sendKeys("shakthi@gmail.com");
		
		// capturing text from inputbox
		
		System.out.println(Ema.getAttribute("value"));	
		System.out.println("Result from get text:"+Ema.getText());	
		
		 WebElement Att=driver.findElement(By.xpath("//button[contains(text(),'Log in')]"));
		 
		 System.out.println(Att.getAttribute("class"));
		 System.out.println(Att.getAttribute("type"));
		 
		 System.out.println(Att.getText());
		
}
}
