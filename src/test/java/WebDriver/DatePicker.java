package WebDriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DatePicker {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Shakthi\\OneDrive - PQube Business Solutions Pvt. Ltd\\Desktop\\Automation\\driv\\chromedriver.exe");
	//	WebDriverManager.chromedriver().setup();
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.redbus.in/");
		
		driver.manage().window().maximize();
		
		String year="2023";
		String month ="October";
		String date="10";
		
		driver.findElement(By.xpath("//input[@id='onward_cal']")).click();
		
		while(true) {
			
			String monthyear = driver.findElement(By.xpath("//td[@class='monthTitle']")).getText();
			
			String arr[] = monthyear.split(" ");
			String mon = arr[0];
			String year1= arr[1];
			
			if(mon.equalsIgnoreCase(month) && year1.equals(year))
				break;
			else
				driver.findElement(By.xpath("//button[normalize-space()='>']")).click();
			
		}
		
		
	

	}

}
