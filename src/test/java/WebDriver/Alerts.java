package WebDriver;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Alerts {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		ChromeOptions o = new ChromeOptions();
		o.addArguments("--reomte-allow-origins=*");
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Shakthi\\OneDrive - PQube Business Solutions Pvt. Ltd\\Desktop\\Automation\\Drivers\\chromedriver.exe");
	//	WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver(o);
		
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		
		// alert window with single ok button
		
	/*	driver.findElement(By.xpath("//button[@onclick='jsAlert()']")).click();
		Thread.sleep(3000);
		driver.switchTo().alert().accept(); */
		
		// alert windoww with ok and cancel button
		
		/* driver.findElement(By.xpath("//button[@onclick='jsConfirm()']")).click();
		Thread.sleep(3000);
		//driver.switchTo().alert().accept(); // accept for ok
		driver.switchTo().alert().dismiss(); // accept for cancel 
		*/
		
		// alert window with input box
		
	WebElement	e= driver.findElement(By.xpath("//button[@onclick='jsPrompt()']"));
	e.click();
		
		Alert alertwindo= driver.switchTo().alert();
		System.out.println("The message displayed on :"+ alertwindo.getText());
		
		alertwindo.sendKeys("welcome");
		alertwindo.accept();
		
	}

}
